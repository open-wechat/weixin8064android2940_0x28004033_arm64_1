package com.tencent.matrix.resource.watcher;

import android.os.Debug;
import com.tencent.matrix.resource.analyzer.model.DestroyedActivityInfo;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f34405d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f34406e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f34407f;

    public g(j jVar, i iVar, int i16) {
        this.f34407f = jVar;
        this.f34405d = iVar;
        this.f34406e = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        h hVar;
        e eVar = (e) this.f34405d;
        if (eVar.f34390a.f34399k.isEmpty()) {
            vi.j.c("Matrix.ActivityRefWatcher", "DestroyedActivityInfo is empty! wait...", new Object[0]);
            synchronized (eVar.f34390a.f34399k) {
                while (eVar.f34390a.f34399k.isEmpty()) {
                    try {
                        eVar.f34390a.f34399k.wait();
                    } catch (Throwable unused) {
                    }
                }
            }
            vi.j.c("Matrix.ActivityRefWatcher", "DestroyedActivityInfo is NOT empty! resume check", new Object[0]);
            hVar = h.RETRY;
        } else if (Debug.isDebuggerConnected()) {
            eVar.f34390a.f34393e.f34413h.getClass();
            vi.j.f("Matrix.ActivityRefWatcher", "debugger is connected, to avoid fake result, detection was delayed.", new Object[0]);
            hVar = h.RETRY;
        } else {
            eVar.f34390a.d();
            Iterator it = eVar.f34390a.f34399k.iterator();
            while (it.hasNext()) {
                DestroyedActivityInfo destroyedActivityInfo = (DestroyedActivityInfo) it.next();
                f fVar = eVar.f34390a;
                di.b bVar = fVar.f34401m;
                if (bVar == di.b.NO_DUMP || bVar == di.b.AUTO_DUMP) {
                    fVar.f34393e.f34413h.getClass();
                    if (eVar.f34390a.a(destroyedActivityInfo.mActivityName)) {
                        vi.j.e("Matrix.ActivityRefWatcher", "activity with key [%s] was already published.", destroyedActivityInfo.mActivityName);
                        it.remove();
                    }
                }
                eVar.f34390a.d();
                if (destroyedActivityInfo.mActivityRef.get() == null) {
                    vi.j.e("Matrix.ActivityRefWatcher", "activity with key [%s] was already recycled.", destroyedActivityInfo.mKey);
                    it.remove();
                } else {
                    int i16 = destroyedActivityInfo.mDetectedCount + 1;
                    destroyedActivityInfo.mDetectedCount = i16;
                    if (i16 < (destroyedActivityInfo.isNotActivity ? eVar.f34390a.f34395g / 2 : eVar.f34390a.f34395g)) {
                        eVar.f34390a.f34393e.f34413h.getClass();
                        vi.j.c("Matrix.ActivityRefWatcher", "activity with key [%s] should be recycled but actually still exists in %s times, wait for next detection to confirm.", destroyedActivityInfo.mKey, Integer.valueOf(destroyedActivityInfo.mDetectedCount));
                        eVar.f34390a.d();
                    } else {
                        vi.j.c("Matrix.ActivityRefWatcher", "activity with key [%s] was suspected to be a leaked instance. mode[%s]", destroyedActivityInfo.mKey, eVar.f34390a.f34401m);
                        ji.c cVar = eVar.f34390a.f34400l;
                        if (cVar == null) {
                            throw new NullPointerException("LeakProcessor not found!!!");
                        }
                        if (cVar.b(destroyedActivityInfo)) {
                            vi.j.c("Matrix.ActivityRefWatcher", "the leaked activity [%s] with key [%s] has been processed. stop polling", destroyedActivityInfo.mActivityName, destroyedActivityInfo.mKey);
                            it.remove();
                        }
                    }
                }
            }
            hVar = h.RETRY;
        }
        if (hVar == h.RETRY) {
            this.f34407f.a(this.f34405d, this.f34406e + 1);
        }
    }
}
