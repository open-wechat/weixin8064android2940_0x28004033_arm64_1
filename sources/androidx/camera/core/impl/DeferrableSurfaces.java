package androidx.camera.core.impl;

import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.utils.futures.FutureCallback;
import androidx.camera.core.impl.utils.futures.Futures;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import m3.k;
import m3.m;
import m3.p;
import m3.t;
import ma.a;

/* loaded from: classes14.dex */
public final class DeferrableSurfaces {
    private DeferrableSurfaces() {
    }

    public static void decrementAll(List<DeferrableSurface> list) {
        Iterator<DeferrableSurface> it = list.iterator();
        while (it.hasNext()) {
            it.next().decrementUseCount();
        }
    }

    public static void incrementAll(List<DeferrableSurface> list) throws DeferrableSurface.SurfaceClosedException {
        if (list.isEmpty()) {
            return;
        }
        int i16 = 0;
        do {
            try {
                list.get(i16).incrementUseCount();
                i16++;
            } catch (DeferrableSurface.SurfaceClosedException e16) {
                for (int i17 = i16 - 1; i17 >= 0; i17--) {
                    list.get(i17).decrementUseCount();
                }
                throw e16;
            }
        } while (i16 < list.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$surfaceListWithTimeout$0(a aVar, k kVar, long j16) {
        if (aVar.isDone()) {
            return;
        }
        kVar.b(new TimeoutException("Cannot complete surfaceList within " + j16));
        aVar.cancel(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$surfaceListWithTimeout$1(Executor executor, final a aVar, final k kVar, final long j16) {
        executor.execute(new Runnable() { // from class: androidx.camera.core.impl.DeferrableSurfaces$$a
            @Override // java.lang.Runnable
            public final void run() {
                DeferrableSurfaces.lambda$surfaceListWithTimeout$0(aVar, kVar, j16);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object lambda$surfaceListWithTimeout$3(List list, ScheduledExecutorService scheduledExecutorService, final Executor executor, final long j16, final boolean z16, final k kVar) {
        final a aVarSuccessfulAsList = Futures.successfulAsList(list);
        final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: androidx.camera.core.impl.DeferrableSurfaces$$b
            @Override // java.lang.Runnable
            public final void run() {
                DeferrableSurfaces.lambda$surfaceListWithTimeout$1(executor, aVarSuccessfulAsList, kVar, j16);
            }
        }, j16, TimeUnit.MILLISECONDS);
        Runnable runnable = new Runnable() { // from class: androidx.camera.core.impl.DeferrableSurfaces$$c
            @Override // java.lang.Runnable
            public final void run() {
                aVarSuccessfulAsList.cancel(true);
            }
        };
        t tVar = kVar.f302101c;
        if (tVar != null) {
            tVar.addListener(runnable, executor);
        }
        Futures.addCallback(aVarSuccessfulAsList, new FutureCallback<List<Surface>>() { // from class: androidx.camera.core.impl.DeferrableSurfaces.1
            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onFailure(Throwable th6) {
                kVar.a(Collections.unmodifiableList(Collections.emptyList()));
                scheduledFutureSchedule.cancel(true);
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public void onSuccess(List<Surface> list2) {
                ArrayList arrayList = new ArrayList(list2);
                if (z16) {
                    arrayList.removeAll(Collections.singleton(null));
                }
                kVar.a(arrayList);
                scheduledFutureSchedule.cancel(true);
            }
        }, executor);
        return "surfaceList";
    }

    public static a surfaceListWithTimeout(Collection<DeferrableSurface> collection, final boolean z16, final long j16, final Executor executor, final ScheduledExecutorService scheduledExecutorService) {
        final ArrayList arrayList = new ArrayList();
        Iterator<DeferrableSurface> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(Futures.nonCancellationPropagating(it.next().getSurface()));
        }
        return p.a(new m() { // from class: androidx.camera.core.impl.DeferrableSurfaces$$d
            @Override // m3.m
            public final Object attachCompleter(k kVar) {
                return DeferrableSurfaces.lambda$surfaceListWithTimeout$3(arrayList, scheduledExecutorService, executor, j16, z16, kVar);
            }
        });
    }

    public static boolean tryIncrementAll(List<DeferrableSurface> list) {
        try {
            incrementAll(list);
            return true;
        } catch (DeferrableSurface.SurfaceClosedException unused) {
            return false;
        }
    }
}
