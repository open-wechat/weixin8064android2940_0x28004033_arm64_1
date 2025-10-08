package androidx.compose.foundation.lazy.layout;

import o2.i2;

/* loaded from: classes12.dex */
public final class y extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f6122d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f6123e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i2 f6124f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f6125g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(v vVar, k kVar, i2 i2Var, int i16) {
        super(2);
        this.f6122d = vVar;
        this.f6123e = kVar;
        this.f6124f = i2Var;
        this.f6125g = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f6125g | 1;
        k kVar = this.f6123e;
        i2 i2Var = this.f6124f;
        z.a(this.f6122d, kVar, i2Var, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
