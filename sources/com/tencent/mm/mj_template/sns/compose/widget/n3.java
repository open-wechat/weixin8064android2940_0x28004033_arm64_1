package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f66006d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f66007e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f66008f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f66009g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(boolean z16, di5.a aVar, di5.a aVar2, int i16) {
        super(2);
        this.f66006d = z16;
        this.f66007e = aVar;
        this.f66008f = aVar2;
        this.f66009g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f66009g | 1;
        di5.a aVar = this.f66007e;
        di5.a aVar2 = this.f66008f;
        p4.b(this.f66006d, aVar, aVar2, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
