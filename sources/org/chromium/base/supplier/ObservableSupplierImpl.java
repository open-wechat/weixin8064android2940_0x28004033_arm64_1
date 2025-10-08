package org.chromium.base.supplier;

import android.os.Handler;
import java.util.Iterator;
import org.chromium.base.Callback;
import org.chromium.base.ObserverList;
import org.chromium.base.ResettersForTesting;

/* loaded from: classes11.dex */
public class ObservableSupplierImpl<E> implements ObservableSupplier<E> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static boolean sIgnoreThreadChecksForTesting;
    private E mObject;
    private final Thread mThread = Thread.currentThread();
    private final Handler mHandler = new Handler();
    private final ObserverList<Callback<E>> mObservers = new ObserverList<>();

    public ObservableSupplierImpl() {
    }

    private void checkThread() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addObserver$0(Object obj, Callback callback) {
        if (this.mObject == obj && this.mObservers.hasObserver(callback)) {
            callback.lambda$bind$0(this.mObject);
        }
    }

    public static void setIgnoreThreadChecksForTesting(boolean z16) {
        sIgnoreThreadChecksForTesting = z16;
        ResettersForTesting.register(new ObservableSupplierImpl$$b());
    }

    @Override // org.chromium.base.supplier.ObservableSupplier
    public E addObserver(final Callback<E> callback) {
        checkThread();
        this.mObservers.addObserver(callback);
        final E e16 = this.mObject;
        if (e16 != null) {
            this.mHandler.post(new Runnable() { // from class: org.chromium.base.supplier.ObservableSupplierImpl$$a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f321537d.lambda$addObserver$0(e16, callback);
                }
            });
        }
        return this.mObject;
    }

    @Override // org.chromium.base.supplier.Supplier
    public E get() {
        checkThread();
        return this.mObject;
    }

    @Override // org.chromium.base.supplier.ObservableSupplier
    public void removeObserver(Callback<E> callback) {
        checkThread();
        this.mObservers.removeObserver(callback);
    }

    public void set(E e16) {
        checkThread();
        if (e16 == this.mObject) {
            return;
        }
        this.mObject = e16;
        Iterator<Callback<E>> it = this.mObservers.iterator();
        while (it.hasNext()) {
            it.next().lambda$bind$0(this.mObject);
        }
    }

    public ObservableSupplierImpl(E e16) {
        this.mObject = e16;
    }
}
