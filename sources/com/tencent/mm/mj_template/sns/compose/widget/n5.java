package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class n5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x4 f66014d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f66015e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f66016f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(x4 x4Var, di5.a aVar, int i16) {
        super(2);
        this.f66014d = x4Var;
        this.f66015e = aVar;
        this.f66016f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f66016f | 1;
        z6.a(this.f66014d, this.f66015e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
