package bk2;

import com.tencent.mm.plugin.finder.live.plugin.xb0;
import com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy;

/* loaded from: classes3.dex */
public final class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveThumbPlayerProxy f16765d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f16766e;

    public p1(FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy, u1 u1Var) {
        this.f16765d = finderLiveThumbPlayerProxy;
        this.f16766e = u1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int[] iArr = new int[2];
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f16765d;
        finderLiveThumbPlayerProxy.getLocationOnScreen(iArr);
        int height = iArr[1] + finderLiveThumbPlayerProxy.getHeight();
        xb0 xb0Var = (xb0) this.f16766e.W0(xb0.class);
        if (xb0Var != null) {
            xb0.v1(xb0Var, height, 0, 2, null);
        }
    }
}
