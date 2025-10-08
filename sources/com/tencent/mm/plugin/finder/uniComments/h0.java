package com.tencent.mm.plugin.finder.uniComments;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f122478d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(o0 o0Var) {
        super(0);
        this.f122478d = o0Var;
    }

    @Override // di5.a
    public Object invoke() {
        o0 o0Var = this.f122478d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(o0Var.f122546d);
        r1Var.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47820ep3));
        r1Var.a(true);
        r1Var.l(g0.f122472a);
        r1Var.o();
        a2 a2Var = o0Var.f122554o;
        if (a2Var != null) {
            TextStatusCommentDrawer textStatusCommentDrawerE = a2Var.e();
            di5.a aVar = textStatusCommentDrawerE.interceptClose;
            if (!(aVar != null ? ((Boolean) aVar.invoke()).booleanValue() : false)) {
                textStatusCommentDrawerE.h();
            }
        }
        return oh5.f0.f319900a;
    }
}
