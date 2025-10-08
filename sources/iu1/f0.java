package iu1;

import b1.r1;

/* loaded from: classes12.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f272475d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f272476e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f272477f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f272478g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f272479h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(r1 r1Var, int i16, di5.a aVar, int i17, int i18) {
        super(2);
        this.f272475d = r1Var;
        this.f272476e = i16;
        this.f272477f = aVar;
        this.f272478g = i17;
        this.f272479h = i18;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        i0.d(this.f272475d, this.f272476e, this.f272477f, (j1.o) obj, this.f272478g | 1, this.f272479h);
        return oh5.f0.f319900a;
    }
}
