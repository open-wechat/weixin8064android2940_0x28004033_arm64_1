package wk2;

import android.view.View;

/* loaded from: classes3.dex */
public final class d3 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qd2.m0 f392847a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b4 f392848b;

    public d3(qd2.m0 m0Var, b4 b4Var) {
        this.f392847a = m0Var;
        this.f392848b = b4Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            StringBuilder sb6 = new StringBuilder("report cart exposed, productId = ");
            qd2.m0 m0Var = this.f392847a;
            sb6.append(m0Var.f335607w);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveShoppingViewHolder", sb6.toString(), null);
            b4.o(this.f392848b, m0Var);
        }
    }
}
