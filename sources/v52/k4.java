package v52;

import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k4 extends s65.o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f378547a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378548b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f378549c;

    public k4(boolean z16, FinderLiveViewCallback finderLiveViewCallback, boolean z17) {
        this.f378547a = z16;
        this.f378548b = finderLiveViewCallback;
        this.f378549c = z17;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    @Override // s65.o3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(int r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v52.k4.b(int):void");
    }

    @Override // s65.o3
    public void c(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "onLoadMoreEnd", null);
        ld2.h0 h0Var = ld2.h0.f297651a;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSlideStatusReport", "onLoadMoreEnd beginLoadMoreTimeMs=" + ld2.h0.f297653c, null);
        if (!ld2.h0.f297655e || ld2.h0.f297653c == -1) {
            ld2.h0.f297655e = false;
            ld2.h0.f297653c = -1L;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSlideStatusReport", "onLoadMoreEnd fail, status invalid", null);
            return;
        }
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - ld2.h0.f297653c);
        ld2.h0.f297654d = iCurrentTimeMillis;
        ld2.h0.f297655e = false;
        ld2.h0.f297653c = -1L;
        if (iCurrentTimeMillis > 20000 || iCurrentTimeMillis <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveSlideStatusReport", "addLoadingTime loadingMs invalid ", null);
            return;
        }
        ArrayList arrayList = ld2.h0.f297660j;
        synchronized (arrayList) {
            arrayList.add(Integer.valueOf(iCurrentTimeMillis));
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSlideStatusReport", "addLoadingTime timeMs=" + iCurrentTimeMillis + " size=" + arrayList.size(), null);
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "onRefreshBegin", null);
        FinderLiveViewCallback finderLiveViewCallback = this.f378548b;
        finderLiveViewCallback.f105642d.post(new j4(finderLiveViewCallback));
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((yc2.p0) mVarC).Fd(yc2.v1.f434635e, -1L, -1L, -1);
    }

    @Override // s65.o3
    public void e(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", "onRefreshEnd", null);
    }
}
