package cw2;

/* loaded from: classes7.dex */
public final class b0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f206468a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f206469b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f206470c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f206471d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f206472e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f206473f;

    public b0(String str, String str2, String str3, int i16, long j16, String str4) {
        this.f206468a = str;
        this.f206469b = str2;
        this.f206470c = str3;
        this.f206471d = i16;
        this.f206472e = j16;
        this.f206473f = str4;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String str;
        hw2.m mVarGa = ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).ga(this.f206468a);
        com.tencent.mm.game.report.d dVar = com.tencent.mm.game.report.e.f64196a;
        if (this.f206469b == null || (str = this.f206470c) == null) {
            dVar.c(this.f206471d, this.f206472e, "", mVarGa.field_accountType, this.f206468a, 0L, "", this.f206473f);
            return null;
        }
        if (((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).ga(str) == null) {
            return null;
        }
        dVar.c(this.f206471d, this.f206472e, this.f206469b, mVarGa.field_accountType, this.f206468a, r14.field_accountType, this.f206470c, this.f206473f);
        return null;
    }
}
