package com.tencent.mm.sns_compose.page;

/* loaded from: classes12.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ String f182946d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f182947e;

    /* renamed from: f */
    public final /* synthetic */ int f182948f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(String str, di5.a aVar, int i16) {
        super(2);
        this.f182946d = str;
        this.f182947e = aVar;
        this.f182948f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f182948f | 1;
        s0.i(this.f182946d, this.f182947e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
