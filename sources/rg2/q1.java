package rg2;

import android.view.ViewGroup;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;

/* loaded from: classes9.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f345788d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z1 f345789e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(boolean z16, z1 z1Var) {
        super(0);
        this.f345788d = z16;
        this.f345789e = z1Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f345788d;
        z1 z1Var = this.f345789e;
        if (z16) {
            ViewGroup viewGroup = z1Var.f345893q;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("fakeLoadingLayout");
                throw null;
            }
            viewGroup.setVisibility(0);
            WxRefreshLayout wxRefreshLayout = z1Var.f345892p;
            if (wxRefreshLayout == null) {
                kotlin.jvm.internal.o.o("refreshLayout");
                throw null;
            }
            wxRefreshLayout.setVisibility(8);
        } else {
            ViewGroup viewGroup2 = z1Var.f345893q;
            if (viewGroup2 == null) {
                kotlin.jvm.internal.o.o("fakeLoadingLayout");
                throw null;
            }
            viewGroup2.setVisibility(8);
            WxRefreshLayout wxRefreshLayout2 = z1Var.f345892p;
            if (wxRefreshLayout2 == null) {
                kotlin.jvm.internal.o.o("refreshLayout");
                throw null;
            }
            wxRefreshLayout2.setVisibility(0);
        }
        return oh5.f0.f319900a;
    }
}
