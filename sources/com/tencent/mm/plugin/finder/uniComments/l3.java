package com.tencent.mm.plugin.finder.uniComments;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q3 f122521d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(q3 q3Var) {
        super(0);
        this.f122521d = q3Var;
    }

    @Override // di5.a
    public Object invoke() {
        q3 q3Var = this.f122521d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(q3Var.f122591d);
        r1Var.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47820ep3));
        r1Var.a(true);
        r1Var.l(k3.f122510a);
        r1Var.o();
        a5 a5Var = q3Var.f122597m;
        if (a5Var != null) {
            UniCommentDrawer uniCommentDrawerH = a5Var.h();
            di5.a aVar = uniCommentDrawerH.interceptClose;
            if (!(aVar != null ? ((Boolean) aVar.invoke()).booleanValue() : false)) {
                uniCommentDrawerH.u();
            }
        }
        return oh5.f0.f319900a;
    }
}
