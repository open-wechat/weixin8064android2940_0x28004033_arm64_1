package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes6.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f65925d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(c1 c1Var) {
        super(2);
        this.f65925d = c1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b7 b7Var;
        int iIntValue = ((Number) obj).intValue();
        l5 templateData = (l5) obj2;
        kotlin.jvm.internal.o.g(templateData, "templateData");
        c1 c1Var = this.f65925d;
        c1Var.getClass();
        if (((templateData instanceof d5) || (templateData instanceof a5)) && (b7Var = c1Var.f65793z) != null) {
            b7Var.e(iIntValue, templateData.f65955a);
        }
        return oh5.f0.f319900a;
    }
}
