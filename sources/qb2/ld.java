package qb2;

/* loaded from: classes3.dex */
public final class ld extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f334600d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f334601e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f334602f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f334603g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f334604h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f334605i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f334606m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Integer f334607n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f334608o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f334609p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f334610q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(long j16, boolean z16, boolean z17, int i16, int i17, boolean z18, int i18, Integer num, String str, boolean z19, boolean z26) {
        super(0);
        this.f334600d = j16;
        this.f334601e = z16;
        this.f334602f = z17;
        this.f334603g = i16;
        this.f334604h = i17;
        this.f334605i = z18;
        this.f334606m = i18;
        this.f334607n = num;
        this.f334608o = str;
        this.f334609p = z19;
        this.f334610q = z26;
    }

    @Override // di5.a
    public Object invoke() {
        String message;
        try {
            lf0.g gVar = new lf0.g();
            long j16 = this.f334600d;
            boolean z16 = this.f334601e;
            boolean z17 = this.f334602f;
            int i16 = this.f334603g;
            int i17 = this.f334604h;
            boolean z18 = this.f334605i;
            int i18 = this.f334606m;
            Integer num = this.f334607n;
            String str = this.f334608o;
            boolean z19 = this.f334609p;
            boolean z26 = this.f334610q;
            gVar.s("liveId", Long.valueOf(j16));
            gVar.s("isFloat", Boolean.valueOf(z16));
            gVar.s("isForeground", Boolean.valueOf(z17));
            gVar.s("threadCntInProcess", Integer.valueOf(i16));
            gVar.s("threadCntInJava", Integer.valueOf(i17));
            gVar.s("screenOff", Boolean.valueOf(z18));
            gVar.s("battery", Integer.valueOf(i18));
            gVar.s("curBattery", num);
            gVar.s("memInfo", str);
            gVar.s("hasStack", Boolean.valueOf(z19));
            gVar.s("deleteSuc", Boolean.valueOf(z26));
            message = gVar.toString();
        } catch (Exception e16) {
            message = e16.getMessage();
            if (message == null) {
                message = "";
            }
        }
        kotlin.jvm.internal.o.d(message);
        return message;
    }
}
