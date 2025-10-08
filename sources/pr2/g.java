package pr2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f330219d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f330220e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f330221f;

    /* renamed from: g, reason: collision with root package name */
    public static final g f330222g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f330223h;

    /* renamed from: i, reason: collision with root package name */
    public static final g f330224i;

    /* renamed from: m, reason: collision with root package name */
    public static final g f330225m;

    /* renamed from: n, reason: collision with root package name */
    public static final g f330226n;

    /* renamed from: o, reason: collision with root package name */
    public static final g f330227o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ g[] f330228p;

    static {
        g gVar = new g("SelfNetworkWeak", 0);
        f330219d = gVar;
        g gVar2 = new g("OtherNetworkWeak", 1);
        f330220e = gVar2;
        g gVar3 = new g("NetworkResume", 2);
        f330221f = gVar3;
        g gVar4 = new g("NetworkCostMax", 3);
        f330222g = gVar4;
        g gVar5 = new g("NetworkUseMobile", 4);
        f330223h = gVar5;
        g gVar6 = new g("RiskTip", 5);
        f330224i = gVar6;
        g gVar7 = new g("PhoneInUse", 6);
        f330225m = gVar7;
        g gVar8 = new g("RemoteCapturePause", 7);
        f330226n = gVar8;
        g gVar9 = new g("RemoteCaptureResume", 8);
        f330227o = gVar9;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9};
        f330228p = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f330228p.clone();
    }
}
