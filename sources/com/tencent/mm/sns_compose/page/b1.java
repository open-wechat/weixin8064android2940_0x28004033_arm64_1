package com.tencent.mm.sns_compose.page;

/* loaded from: classes12.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f182949d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f182950e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f182951f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(String str, int i16, int i17) {
        super(2);
        this.f182949d = str;
        this.f182950e = i16;
        this.f182951f = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f182951f | 1;
        j1.d(this.f182949d, this.f182950e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
