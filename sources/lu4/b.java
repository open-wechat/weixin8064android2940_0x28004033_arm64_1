package lu4;

import oh5.f0;

/* loaded from: classes12.dex */
public final class b extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ String f300759d;

    /* renamed from: e */
    public final /* synthetic */ float f300760e;

    /* renamed from: f */
    public final /* synthetic */ v1.t f300761f;

    /* renamed from: g */
    public final /* synthetic */ di5.a f300762g;

    /* renamed from: h */
    public final /* synthetic */ int f300763h;

    /* renamed from: i */
    public final /* synthetic */ int f300764i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, float f16, v1.t tVar, di5.a aVar, int i16, int i17) {
        super(2);
        this.f300759d = str;
        this.f300760e = f16;
        this.f300761f = tVar;
        this.f300762g = aVar;
        this.f300763h = i16;
        this.f300764i = i17;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        c.a(this.f300759d, this.f300760e, this.f300761f, this.f300762g, (j1.o) obj, this.f300763h | 1, this.f300764i);
        return f0.f319900a;
    }
}
