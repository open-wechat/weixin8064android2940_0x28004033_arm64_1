package com.tencent.mm.plugin.finder.profile.widget;

import com.tencent.mm.plugin.finder.view.wb;
import wq4.rv1;
import wq4.ym2;

/* loaded from: classes2.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ym2 f117730d;

    /* renamed from: e */
    public final /* synthetic */ rv1 f117731e;

    /* renamed from: f */
    public final /* synthetic */ s1 f117732f;

    /* renamed from: g */
    public final /* synthetic */ l1 f117733g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(ym2 ym2Var, rv1 rv1Var, s1 s1Var, l1 l1Var) {
        super(1);
        this.f117730d = ym2Var;
        this.f117731e = rv1Var;
        this.f117732f = s1Var;
        this.f117733g = l1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        rv1 rv1Var;
        wb couponCallback = (wb) obj;
        kotlin.jvm.internal.o.g(couponCallback, "couponCallback");
        md2.f fVar = md2.f.f304023a;
        String string = this.f117730d.getString(1);
        if (string == null) {
            string = "";
        }
        rv1 rv1Var2 = this.f117731e;
        String string2 = rv1Var2.getString(4);
        fVar.d(string, string2 != null ? string2 : "", false);
        ym2 ym2Var = couponCallback.f125251a;
        wq4.l1 l1Var = (wq4.l1) ym2Var.getCustom(19);
        if (l1Var != null) {
            com.tencent.mm.plugin.finder.assist.a.b(l1Var);
        }
        s1 s1Var = this.f117732f;
        rj.l lVar = s1Var.f117852e;
        l1 l1Var2 = this.f117733g;
        com.tencent.mm.plugin.finder.profile.uic.j2 j2Var = (com.tencent.mm.plugin.finder.profile.uic.j2) lVar.get(l1Var2.f117756d.invoke());
        if (j2Var != null && (rv1Var = j2Var.f116962e) != null) {
            md2.o.d(rv1Var, ym2Var);
        }
        s1Var.l((String) l1Var2.f117756d.invoke(), rv1Var2, (((Boolean) l1Var2.f117757e.invoke()).booleanValue() || s1Var.f117851d) ? false : true);
        return oh5.f0.f319900a;
    }
}
