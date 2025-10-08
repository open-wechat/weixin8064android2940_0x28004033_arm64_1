package rg2;

import com.tencent.mm.view.refreshLayout.WxRefreshLayout;

/* loaded from: classes9.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f345858d;

    public z(z1 z1Var) {
        this.f345858d = z1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WxRefreshLayout wxRefreshLayout = this.f345858d.f345892p;
        if (wxRefreshLayout != null) {
            wxRefreshLayout.c();
        } else {
            kotlin.jvm.internal.o.o("refreshLayout");
            throw null;
        }
    }
}
