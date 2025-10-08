package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes6.dex */
public final class s3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f66129d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f66130e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f66131f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f66132g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(float f16, di5.a aVar, di5.l lVar, int i16) {
        super(2);
        this.f66129d = f16;
        this.f66130e = aVar;
        this.f66131f = lVar;
        this.f66132g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f66132g | 1;
        di5.a aVar = this.f66130e;
        di5.l lVar = this.f66131f;
        p4.c(this.f66129d, aVar, lVar, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
