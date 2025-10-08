package es0;

import j1.d5;

/* loaded from: classes12.dex */
public final class y extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ String f223589d;

    /* renamed from: e */
    public final /* synthetic */ d5 f223590e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f223591f;

    /* renamed from: g */
    public final /* synthetic */ int f223592g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(String str, d5 d5Var, di5.a aVar, int i16) {
        super(2);
        this.f223589d = str;
        this.f223590e = d5Var;
        this.f223591f = aVar;
        this.f223592g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f223592g | 1;
        d5 d5Var = this.f223590e;
        di5.a aVar = this.f223591f;
        z0.a(this.f223589d, d5Var, aVar, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
