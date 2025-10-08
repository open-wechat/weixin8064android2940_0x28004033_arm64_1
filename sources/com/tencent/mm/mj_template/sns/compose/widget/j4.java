package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes6.dex */
public final /* synthetic */ class j4 extends kotlin.jvm.internal.m implements di5.a {
    public j4(Object obj) {
        super(0, obj, c1.class, "onConfirmed", "onConfirmed()V", 0);
    }

    @Override // di5.a
    public Object invoke() {
        c1 c1Var = (c1) this.receiver;
        ls0.d dVar = c1Var.f65775h;
        if (dVar != null) {
            ls0.d.a(dVar, null, 1, null);
        }
        l5 l5Var = c1Var.f65782o;
        d5 d5Var = l5Var instanceof d5 ? (d5) l5Var : null;
        if (d5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsTemplate.MoreTemplateBottomSheetState", "now not select anything", null);
        } else {
            String str = c1Var.f65778k;
            String str2 = d5Var.f65955a;
            if (kotlin.jvm.internal.o.b(str2, str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.MoreTemplateBottomSheetState", "onConfirmed: " + str2 + ", same initialSelect", null);
                c1Var.c();
            } else {
                c1Var.f65773f.invoke(d5Var.f65827p);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.MoreTemplateBottomSheetState", "onConfirmed: " + str2, null);
                c1Var.f65772e.invoke();
            }
        }
        return oh5.f0.f319900a;
    }
}
