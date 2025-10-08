package io.flutter.plugins.webviewflutter;

import android.os.Handler;
import android.os.Looper;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public class InstanceManager {
    private static final long CLEAR_FINALIZED_WEAK_REFERENCES_INTERVAL = 3000;
    private static final long MIN_HOST_CREATED_IDENTIFIER = 65536;
    private static final String TAG = "InstanceManager";
    private final FinalizationListener finalizationListener;
    private final Handler handler;
    private boolean hasFinalizationListenerStopped;
    private long nextIdentifier;
    private final WeakHashMap<Object, Long> identifiers = new WeakHashMap<>();
    private final HashMap<Long, WeakReference<Object>> weakInstances = new HashMap<>();
    private final HashMap<Long, Object> strongInstances = new HashMap<>();
    private final ReferenceQueue<Object> referenceQueue = new ReferenceQueue<>();
    private final HashMap<WeakReference<Object>, Long> weakReferencesToIdentifiers = new HashMap<>();

    public interface FinalizationListener {
        void onFinalize(long j16);
    }

    private InstanceManager(FinalizationListener finalizationListener) {
        Handler handler = new Handler(Looper.getMainLooper());
        this.handler = handler;
        this.nextIdentifier = 65536L;
        this.hasFinalizationListenerStopped = false;
        this.finalizationListener = finalizationListener;
        handler.postDelayed(new InstanceManager$$a(this), CLEAR_FINALIZED_WEAK_REFERENCES_INTERVAL);
    }

    private void addInstance(Object obj, long j16) {
        if (j16 < 0) {
            throw new IllegalArgumentException(String.format("Identifier must be >= 0: %d", Long.valueOf(j16)));
        }
        if (this.weakInstances.containsKey(Long.valueOf(j16))) {
            throw new IllegalArgumentException(String.format("Identifier has already been added: %d", Long.valueOf(j16)));
        }
        WeakReference<Object> weakReference = new WeakReference<>(obj, this.referenceQueue);
        this.identifiers.put(obj, Long.valueOf(j16));
        this.weakInstances.put(Long.valueOf(j16), weakReference);
        this.weakReferencesToIdentifiers.put(weakReference, Long.valueOf(j16));
        this.strongInstances.put(Long.valueOf(j16), obj);
    }

    public static InstanceManager create(FinalizationListener finalizationListener) {
        return new InstanceManager(finalizationListener);
    }

    private void logWarningIfFinalizationListenerHasStopped() {
        hasFinalizationListenerStopped();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseAllFinalizedInstances() {
        if (hasFinalizationListenerStopped()) {
            return;
        }
        while (true) {
            WeakReference weakReference = (WeakReference) this.referenceQueue.poll();
            if (weakReference == null) {
                this.handler.postDelayed(new InstanceManager$$a(this), CLEAR_FINALIZED_WEAK_REFERENCES_INTERVAL);
                return;
            }
            Long lRemove = this.weakReferencesToIdentifiers.remove(weakReference);
            if (lRemove != null) {
                this.weakInstances.remove(lRemove);
                this.strongInstances.remove(lRemove);
                this.finalizationListener.onFinalize(lRemove.longValue());
            }
        }
    }

    public void addDartCreatedInstance(Object obj, long j16) {
        logWarningIfFinalizationListenerHasStopped();
        addInstance(obj, j16);
    }

    public long addHostCreatedInstance(Object obj) {
        logWarningIfFinalizationListenerHasStopped();
        if (containsInstance(obj)) {
            throw new IllegalArgumentException("Instance of " + obj.getClass() + " has already been added.");
        }
        long j16 = this.nextIdentifier;
        this.nextIdentifier = 1 + j16;
        addInstance(obj, j16);
        return j16;
    }

    public void clear() {
        this.identifiers.clear();
        this.weakInstances.clear();
        this.strongInstances.clear();
        this.weakReferencesToIdentifiers.clear();
    }

    public boolean containsInstance(Object obj) {
        logWarningIfFinalizationListenerHasStopped();
        return this.identifiers.containsKey(obj);
    }

    public Long getIdentifierForStrongReference(Object obj) {
        logWarningIfFinalizationListenerHasStopped();
        Long l16 = this.identifiers.get(obj);
        if (l16 != null) {
            this.strongInstances.put(l16, obj);
        }
        return l16;
    }

    public <T> T getInstance(long j16) {
        logWarningIfFinalizationListenerHasStopped();
        WeakReference<Object> weakReference = this.weakInstances.get(Long.valueOf(j16));
        if (weakReference != null) {
            return (T) weakReference.get();
        }
        return null;
    }

    public boolean hasFinalizationListenerStopped() {
        return this.hasFinalizationListenerStopped;
    }

    public <T> T remove(long j16) {
        logWarningIfFinalizationListenerHasStopped();
        return (T) this.strongInstances.remove(Long.valueOf(j16));
    }

    public void stopFinalizationListener() {
        this.handler.removeCallbacks(new InstanceManager$$a(this));
        this.hasFinalizationListenerStopped = true;
    }
}
