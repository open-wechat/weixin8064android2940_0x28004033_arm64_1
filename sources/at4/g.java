package at4;

import androidx.lifecycle.y;
import com.tencent.mm.sdk.observer.MvvmObserverOwner$LifecycleBoundObserver;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import ph5.b0;

/* loaded from: classes9.dex */
public abstract class g {
    public static final b Companion = new b(null);
    public static final String DefaultThread = "%DefaultThread%";
    public static final String MainThread = "%MainThread%";
    private final ConcurrentHashMap<Integer, MvvmObserverOwner$LifecycleBoundObserver> observerMap = new ConcurrentHashMap<>(1);

    public static /* synthetic */ MvvmObserverOwner$LifecycleBoundObserver createLifecycleBoundObserver$default(g gVar, y yVar, a aVar, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLifecycleBoundObserver");
        }
        if ((i16 & 4) != 0) {
            str = null;
        }
        return gVar.createLifecycleBoundObserver(yVar, aVar, str);
    }

    public MvvmObserverOwner$LifecycleBoundObserver createLifecycleBoundObserver(y owner, a observer, String str) {
        o.g(owner, "owner");
        o.g(observer, "observer");
        return new MvvmObserverOwner$LifecycleBoundObserver(this, owner, observer, str);
    }

    public abstract String getLogTag();

    public boolean hasObserver() {
        boolean z16;
        synchronized (this.observerMap) {
            z16 = !this.observerMap.isEmpty();
        }
        return z16;
    }

    public void notify(Object event) {
        o.g(event, "event");
        notify(b0.c(event));
    }

    public void notifyAny(Object event) {
        o.g(event, "event");
        notify(event);
    }

    public void observe(y lifecycleOwner, a observer) {
        o.g(lifecycleOwner, "lifecycleOwner");
        o.g(observer, "observer");
        synchronized (this.observerMap) {
            MvvmObserverOwner$LifecycleBoundObserver mvvmObserverOwner$LifecycleBoundObserver = this.observerMap.get(Integer.valueOf(observer.hashCode()));
            if (mvvmObserverOwner$LifecycleBoundObserver != null) {
                y yVar = mvvmObserverOwner$LifecycleBoundObserver.f181915d;
                if (!(!o.b(yVar, lifecycleOwner))) {
                    yVar = null;
                }
                if (yVar != null) {
                    m2.e(getLogTag(), "Cannot add the same observer with different lifecycles", null);
                    return;
                } else {
                    MvvmObserverOwner$LifecycleBoundObserver mvvmObserverOwner$LifecycleBoundObserverRemove = this.observerMap.remove(Integer.valueOf(observer.hashCode()));
                    if (mvvmObserverOwner$LifecycleBoundObserverRemove != null) {
                        zs4.b.g(new d(mvvmObserverOwner$LifecycleBoundObserverRemove));
                    }
                }
            }
            MvvmObserverOwner$LifecycleBoundObserver mvvmObserverOwner$LifecycleBoundObserverCreateLifecycleBoundObserver$default = createLifecycleBoundObserver$default(this, lifecycleOwner, observer, null, 4, null);
            zs4.b.g(new c(mvvmObserverOwner$LifecycleBoundObserverCreateLifecycleBoundObserver$default, mvvmObserverOwner$LifecycleBoundObserverCreateLifecycleBoundObserver$default.f181918g));
            this.observerMap.put(Integer.valueOf(observer.hashCode()), mvvmObserverOwner$LifecycleBoundObserverCreateLifecycleBoundObserver$default);
            getLogTag();
            observer.hashCode();
        }
    }

    public void removeObserver(a observer) {
        o.g(observer, "observer");
        synchronized (this.observerMap) {
            MvvmObserverOwner$LifecycleBoundObserver mvvmObserverOwner$LifecycleBoundObserverRemove = this.observerMap.remove(Integer.valueOf(observer.hashCode()));
            if (mvvmObserverOwner$LifecycleBoundObserverRemove != null) {
                zs4.b.g(new d(mvvmObserverOwner$LifecycleBoundObserverRemove));
                getLogTag();
                observer.hashCode();
            }
        }
    }

    public void uiObserve(y lifecycleOwner, a observer) {
        o.g(lifecycleOwner, "lifecycleOwner");
        o.g(observer, "observer");
        observe(lifecycleOwner, MainThread, observer);
    }

    public void notify(List<Object> eventList) {
        o.g(eventList, "eventList");
        try {
            if ((!this.observerMap.isEmpty()) && (!eventList.isEmpty())) {
                ConcurrentHashMap<Integer, MvvmObserverOwner$LifecycleBoundObserver> concurrentHashMap = this.observerMap;
                ArrayList arrayList = new ArrayList(concurrentHashMap.size());
                Iterator<Map.Entry<Integer, MvvmObserverOwner$LifecycleBoundObserver>> it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    ((MvvmObserverOwner$LifecycleBoundObserver) ((Map.Entry) it5.next()).getValue()).a(eventList);
                }
                getLogTag();
                arrayList.size();
            }
        } catch (Exception e16) {
            m2.n(getLogTag(), e16, "doNotify", new Object[0]);
        }
    }

    public void observe(y lifecycleOwner, String threadTag, a observer) {
        o.g(lifecycleOwner, "lifecycleOwner");
        o.g(threadTag, "threadTag");
        o.g(observer, "observer");
        synchronized (this.observerMap) {
            MvvmObserverOwner$LifecycleBoundObserver mvvmObserverOwner$LifecycleBoundObserver = this.observerMap.get(Integer.valueOf(observer.hashCode()));
            if (mvvmObserverOwner$LifecycleBoundObserver != null) {
                y yVar = mvvmObserverOwner$LifecycleBoundObserver.f181915d;
                if (!(!o.b(yVar, lifecycleOwner))) {
                    yVar = null;
                }
                if (yVar != null) {
                    m2.e(getLogTag(), "Cannot add the same observer with different lifecycles", null);
                    return;
                } else {
                    MvvmObserverOwner$LifecycleBoundObserver mvvmObserverOwner$LifecycleBoundObserverRemove = this.observerMap.remove(Integer.valueOf(observer.hashCode()));
                    if (mvvmObserverOwner$LifecycleBoundObserverRemove != null) {
                        zs4.b.g(new d(mvvmObserverOwner$LifecycleBoundObserverRemove));
                    }
                }
            }
            MvvmObserverOwner$LifecycleBoundObserver mvvmObserverOwner$LifecycleBoundObserverCreateLifecycleBoundObserver = createLifecycleBoundObserver(lifecycleOwner, observer, threadTag);
            zs4.b.g(new c(mvvmObserverOwner$LifecycleBoundObserverCreateLifecycleBoundObserver, mvvmObserverOwner$LifecycleBoundObserverCreateLifecycleBoundObserver.f181918g));
            this.observerMap.put(Integer.valueOf(observer.hashCode()), mvvmObserverOwner$LifecycleBoundObserverCreateLifecycleBoundObserver);
            getLogTag();
            observer.hashCode();
        }
    }
}
