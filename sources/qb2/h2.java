package qb2;

import wq4.mp1;

/* loaded from: classes3.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f334426d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f334427e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.s f334428f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f334429g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ mp1 f334430h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(int i16, int i17, di5.s sVar, String str, mp1 mp1Var) {
        super(0);
        this.f334426d = i16;
        this.f334427e = i17;
        this.f334428f = sVar;
        this.f334429g = str;
        this.f334430h = mp1Var;
    }

    @Override // di5.a
    public Object invoke() {
        di5.s sVar = this.f334428f;
        int i16 = this.f334427e;
        int i17 = this.f334426d;
        if (i17 == 0 && i16 == 0) {
            if (sVar != null) {
                sVar.v(Boolean.TRUE, Integer.valueOf(i17), Integer.valueOf(i16), this.f334429g, this.f334430h);
            }
        } else if (sVar != null) {
            sVar.v(Boolean.FALSE, Integer.valueOf(i17), Integer.valueOf(i16), this.f334429g, this.f334430h);
        }
        return oh5.f0.f319900a;
    }
}
