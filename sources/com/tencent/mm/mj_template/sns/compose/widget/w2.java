package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes6.dex */
public final /* synthetic */ class w2 extends kotlin.jvm.internal.m implements di5.l {
    public w2(Object obj) {
        super(1, obj, c1.class, "checkTemplateItemEnablePlay", "checkTemplateItemEnablePlay(F)Z", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        c1 c1Var = (c1) this.receiver;
        int i16 = c1Var.f65786s - c1Var.f65771d;
        return Boolean.valueOf((((((float) (i16 / 2)) + c1Var.f65790w) > fFloatValue ? 1 : ((((float) (i16 / 2)) + c1Var.f65790w) == fFloatValue ? 0 : -1)) <= 0 && (fFloatValue > (((float) i16) - ((float) is4.a.a(com.tencent.mm.sdk.platformtools.a3.f181960a, c1Var.b()))) ? 1 : (fFloatValue == (((float) i16) - ((float) is4.a.a(com.tencent.mm.sdk.platformtools.a3.f181960a, c1Var.b()))) ? 0 : -1)) <= 0) && !c1Var.f65791x);
    }
}
