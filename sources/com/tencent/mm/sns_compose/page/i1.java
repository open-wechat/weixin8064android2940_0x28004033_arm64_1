package com.tencent.mm.sns_compose.page;

/* loaded from: classes12.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f183014d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f183015e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(p1 p1Var, int i16) {
        super(2);
        this.f183014d = p1Var;
        this.f183015e = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f183015e | 1;
        j1.e(this.f183014d, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
