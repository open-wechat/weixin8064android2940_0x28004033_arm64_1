package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class q5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1.t f66092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f66093e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f66094f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f66095g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(v1.t tVar, String str, int i16, int i17) {
        super(2);
        this.f66092d = tVar;
        this.f66093e = str;
        this.f66094f = i16;
        this.f66095g = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f66094f | 1;
        z6.j(this.f66092d, this.f66093e, (j1.o) obj, i16, this.f66095g);
        return oh5.f0.f319900a;
    }
}
