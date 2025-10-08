package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1.f1 f66086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f66087e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(a1.f1 f1Var, float f16) {
        super(0);
        this.f66086d = f1Var;
        this.f66087e = f16;
    }

    @Override // di5.a
    public Object invoke() {
        int size = this.f66086d.f().b().size();
        float f16 = size >= 0 && size < 2 ? 0.0f : 1.0f;
        return Float.valueOf((f16 <= 1.0f ? f16 : 1.0f) * this.f66087e);
    }
}
