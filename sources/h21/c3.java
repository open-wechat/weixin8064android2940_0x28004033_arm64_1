package h21;

/* loaded from: classes4.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f258134d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f258135e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f258136f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a3 f258137g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y2 f258138h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d3 f258139i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(String str, long j16, String str2, a3 a3Var, y2 y2Var, d3 d3Var) {
        super(0);
        this.f258134d = str;
        this.f258135e = j16;
        this.f258136f = str2;
        this.f258137g = a3Var;
        this.f258138h = y2Var;
        this.f258139i = d3Var;
    }

    @Override // di5.a
    public Object invoke() {
        y2 y2Var = new y2();
        String str = this.f258134d;
        y2Var.field_appId = str;
        long j16 = this.f258135e;
        y2Var.field_issueTimestampMs = j16;
        y2Var.field_exptInfo = this.f258136f;
        a3 a3Var = this.f258137g;
        y2Var.field_source = a3Var.ordinal();
        y2 y2Var2 = this.f258138h;
        d3 d3Var = this.f258139i;
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WeDataExptInfoStorage", "doReplaceExptInfo, appId:" + str + ", issueTimestamp:" + j16 + ", source:" + a3Var + ", ret:" + (y2Var2 == null ? super/*ht4.l0*/.insertNotify(y2Var, true) : super/*ht4.l0*/.updateNotify(y2Var, true, "appId")), null);
        return oh5.f0.f319900a;
    }
}
