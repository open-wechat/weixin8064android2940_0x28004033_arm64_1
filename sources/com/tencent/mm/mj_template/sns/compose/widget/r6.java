package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes6.dex */
public final /* synthetic */ class r6 extends kotlin.jvm.internal.m implements di5.l {
    public r6(Object obj) {
        super(1, obj, l7.class, "onTemplateSelected", "onTemplateSelected(Lcom/tencent/mm/mj_template/sns/compose/widget/SnsTemplateListData;)V", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l5 p06 = (l5) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        l7 l7Var = (l7) this.receiver;
        l7Var.getClass();
        boolean z16 = l7Var.f65967g;
        boolean z17 = p06.f65957c;
        String str = p06.f65955a;
        if (z16) {
            if (kotlin.jvm.internal.o.b(p06, g5.f65863e)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.SnsTemplateListState", "open more panel", null);
                l7Var.f65969i.invoke();
            } else if (!z17) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.SnsTemplateListState", "click unselectable item", null);
            } else if (kotlin.jvm.internal.o.b(str, l7Var.a())) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.SnsTemplateListState", "same current " + str + ", open segment clip", null);
                kotlinx.coroutines.l.d(l7Var.f65961a, null, null, new e7(l7Var, p06, null), 3, null);
            } else {
                ls0.d dVar = l7Var.f65972l;
                if (dVar != null) {
                    ((os0.k0) dVar).e(str);
                }
                ls0.d dVar2 = l7Var.f65972l;
                if (dVar2 != null) {
                    ((os0.k0) dVar2).f(p06, new f7(l7Var, p06));
                }
            }
        } else if (kotlin.jvm.internal.o.b(p06, g5.f65863e)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.SnsTemplateListState", "open more panel", null);
            l7Var.f65969i.invoke();
        } else if (!z17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.SnsTemplateListState", "click unselectable item", null);
        } else if (kotlin.jvm.internal.o.b(str, l7Var.a())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTemplate.SnsTemplateListState", "no need to select " + str, null);
            a7 a7Var = l7Var.f65979s;
            if (a7Var != null) {
                a7Var.d(str);
            }
            l7Var.f65970j.invoke(l7Var.a());
        } else {
            a7 a7Var2 = l7Var.f65979s;
            if (a7Var2 != null) {
                a7Var2.f(str, l7Var.b().indexOf(p06));
            }
            kotlinx.coroutines.l.d(l7Var.f65961a, null, null, new h7(p06, l7Var, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
