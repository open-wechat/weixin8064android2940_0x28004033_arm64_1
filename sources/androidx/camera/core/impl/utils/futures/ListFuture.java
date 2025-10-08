package androidx.camera.core.impl.utils.futures;

import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import f4.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import m3.k;
import m3.m;
import m3.p;
import ma.a;

/* loaded from: classes14.dex */
class ListFuture<V> implements a {
    private final boolean mAllMustSucceed;
    List<? extends a> mFutures;
    private final AtomicInteger mRemaining;
    private final a mResult;
    k mResultNotifier;
    List<V> mValues;

    public ListFuture(List<? extends a> list, boolean z16, Executor executor) {
        list.getClass();
        this.mFutures = list;
        this.mValues = new ArrayList(list.size());
        this.mAllMustSucceed = z16;
        this.mRemaining = new AtomicInteger(list.size());
        this.mResult = p.a(new m() { // from class: androidx.camera.core.impl.utils.futures.ListFuture.1
            @Override // m3.m
            public Object attachCompleter(k kVar) {
                h.e(ListFuture.this.mResultNotifier == null, "The result can only set once!");
                ListFuture.this.mResultNotifier = kVar;
                return "ListFuture[" + this + "]";
            }
        });
        init(executor);
    }

    private void callAllGets() throws InterruptedException {
        List<? extends a> list = this.mFutures;
        if (list == null || isDone()) {
            return;
        }
        for (a aVar : list) {
            while (!aVar.isDone()) {
                try {
                    aVar.get();
                } catch (Error e16) {
                    throw e16;
                } catch (InterruptedException e17) {
                    throw e17;
                } catch (Throwable unused) {
                    if (this.mAllMustSucceed) {
                        return;
                    }
                }
            }
        }
    }

    private void init(Executor executor) {
        addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.ListFuture.2
            @Override // java.lang.Runnable
            public void run() {
                ListFuture listFuture = ListFuture.this;
                listFuture.mValues = null;
                listFuture.mFutures = null;
            }
        }, CameraXExecutors.directExecutor());
        if (this.mFutures.isEmpty()) {
            this.mResultNotifier.a(new ArrayList(this.mValues));
            return;
        }
        for (int i16 = 0; i16 < this.mFutures.size(); i16++) {
            this.mValues.add(null);
        }
        List<? extends a> list = this.mFutures;
        for (final int i17 = 0; i17 < list.size(); i17++) {
            final a aVar = list.get(i17);
            aVar.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.ListFuture.3
                @Override // java.lang.Runnable
                public void run() {
                    ListFuture.this.setOneValue(i17, aVar);
                }
            }, executor);
        }
    }

    @Override // ma.a
    public void addListener(Runnable runnable, Executor executor) {
        this.mResult.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z16) {
        List<? extends a> list = this.mFutures;
        if (list != null) {
            Iterator<? extends a> it = list.iterator();
            while (it.hasNext()) {
                it.next().cancel(z16);
            }
        }
        return this.mResult.cancel(z16);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.mResult.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.mResult.isDone();
    }

    public void setOneValue(int i16, Future<? extends V> future) {
        k kVar;
        ArrayList arrayList;
        int iDecrementAndGet;
        List<V> list = this.mValues;
        if (isDone() || list == null) {
            h.e(this.mAllMustSucceed, "Future was done before all dependencies completed");
            return;
        }
        try {
            try {
                try {
                    h.e(future.isDone(), "Tried to set value from future which is not done");
                    list.set(i16, Futures.getUninterruptibly(future));
                    iDecrementAndGet = this.mRemaining.decrementAndGet();
                    h.e(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                } catch (RuntimeException e16) {
                    if (this.mAllMustSucceed) {
                        this.mResultNotifier.b(e16);
                    }
                    int iDecrementAndGet2 = this.mRemaining.decrementAndGet();
                    h.e(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet2 != 0) {
                        return;
                    }
                    List<V> list2 = this.mValues;
                    if (list2 != null) {
                        kVar = this.mResultNotifier;
                        arrayList = new ArrayList(list2);
                    }
                } catch (ExecutionException e17) {
                    if (this.mAllMustSucceed) {
                        this.mResultNotifier.b(e17.getCause());
                    }
                    int iDecrementAndGet3 = this.mRemaining.decrementAndGet();
                    h.e(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet3 != 0) {
                        return;
                    }
                    List<V> list3 = this.mValues;
                    if (list3 != null) {
                        kVar = this.mResultNotifier;
                        arrayList = new ArrayList(list3);
                    }
                }
            } catch (Error e18) {
                this.mResultNotifier.b(e18);
                int iDecrementAndGet4 = this.mRemaining.decrementAndGet();
                h.e(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet4 != 0) {
                    return;
                }
                List<V> list4 = this.mValues;
                if (list4 != null) {
                    kVar = this.mResultNotifier;
                    arrayList = new ArrayList(list4);
                }
            } catch (CancellationException unused) {
                if (this.mAllMustSucceed) {
                    cancel(false);
                }
                int iDecrementAndGet5 = this.mRemaining.decrementAndGet();
                h.e(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet5 != 0) {
                    return;
                }
                List<V> list5 = this.mValues;
                if (list5 != null) {
                    kVar = this.mResultNotifier;
                    arrayList = new ArrayList(list5);
                }
            }
            if (iDecrementAndGet == 0) {
                List<V> list6 = this.mValues;
                if (list6 != null) {
                    kVar = this.mResultNotifier;
                    arrayList = new ArrayList(list6);
                    kVar.a(arrayList);
                    return;
                }
                h.e(isDone(), null);
            }
        } catch (Throwable th6) {
            int iDecrementAndGet6 = this.mRemaining.decrementAndGet();
            h.e(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet6 == 0) {
                List<V> list7 = this.mValues;
                if (list7 != null) {
                    this.mResultNotifier.a(new ArrayList(list7));
                } else {
                    h.e(isDone(), null);
                }
            }
            throw th6;
        }
    }

    @Override // java.util.concurrent.Future
    public List<V> get() throws InterruptedException {
        callAllGets();
        return (List) this.mResult.get();
    }

    @Override // java.util.concurrent.Future
    public List<V> get(long j16, TimeUnit timeUnit) {
        return (List) this.mResult.get(j16, timeUnit);
    }
}
