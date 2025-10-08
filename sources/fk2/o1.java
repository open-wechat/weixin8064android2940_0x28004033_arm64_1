package fk2;

import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;

/* loaded from: classes2.dex */
public final class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f230524d;

    public o1(int i16) {
        this.f230524d = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentHashMap concurrentHashMap = p1.f230549g;
        int i16 = this.f230524d;
        l1 l1VarE = (l1) concurrentHashMap.get(Integer.valueOf(i16));
        if (l1VarE == null) {
            l1VarE = p1.f230543a.e(i16);
        }
        boolean z16 = false;
        if (l1VarE != null && l1VarE.f230421d > 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLoadingTimeReporter", "reportViewPagerFirsFrameTime: tabType=" + i16 + " viewPagerFirstFrameCost=" + (kc.c() - l1VarE.f230421d) + "ms", null);
            l1VarE.f230440m0 = kc.c() - l1VarE.f230421d;
            z16 = true;
        }
        if (z16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLoadingTimeReporter", "reportViewPagerFirsFrameTime: report failed, tabType=" + i16, null);
    }
}
