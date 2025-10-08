package com.tencent.mm.ui.conversation;

import com.tencent.mm.R;
import wq4.cu2;
import wq4.la0;
import wq4.t41;
import wq4.vi2;

/* loaded from: classes7.dex */
public final class e9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ vi2 f194763d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f194764e;

    /* renamed from: f */
    public final /* synthetic */ x8 f194765f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9(vi2 vi2Var, nx4.c cVar, x8 x8Var) {
        super(1);
        this.f194763d = vi2Var;
        this.f194764e = cVar;
        this.f194765f = x8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String string;
        la0 la0Var;
        la0 la0Var2;
        t41 t41Var = (t41) obj;
        String string2 = null;
        if ((t41Var != null ? (cu2) t41Var.getCustom(1) : null) != null) {
            cu2 cu2Var = (cu2) t41Var.getCustom(1);
            if (cu2Var != null && (la0Var2 = (la0) cu2Var.getCustom(9)) != null) {
                string2 = la0Var2.getString(2);
            }
            vi2 vi2Var = this.f194763d;
            vi2Var.set(12, string2);
            cu2 cu2Var2 = (cu2) t41Var.getCustom(1);
            if (cu2Var2 == null || (la0Var = (la0) cu2Var2.getCustom(9)) == null || (string = la0Var.getString(3)) == null) {
                string = "";
            }
            vi2Var.set(13, string);
            rn0.q qVar = new rn0.q();
            qVar.f347435i = 82;
            pp2.l lVar = new pp2.l();
            lVar.f329499b = vi2Var;
            qVar.f(lVar);
            qVar.f347435i = 82;
            qVar.f347423f = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.giz);
            qVar.f347439j = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gj0);
            ((ww.w0) rn0.d1.a()).aa(qVar, "", "", this.f194764e.v(), "", null, false);
        } else {
            x8 x8Var = this.f194765f;
            tw4.u7.g(x8Var.f195297a.g(), x8Var.f195297a.g().getResources().getString(R.string.k22));
        }
        return oh5.f0.f319900a;
    }
}
