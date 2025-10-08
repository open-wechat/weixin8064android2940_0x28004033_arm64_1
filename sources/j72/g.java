package j72;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f278187d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f278188e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f278189f;

    /* renamed from: g, reason: collision with root package name */
    public static final g f278190g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f278191h;

    /* renamed from: i, reason: collision with root package name */
    public static final g f278192i;

    /* renamed from: m, reason: collision with root package name */
    public static final g f278193m;

    /* renamed from: n, reason: collision with root package name */
    public static final g f278194n;

    /* renamed from: o, reason: collision with root package name */
    public static final g f278195o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ g[] f278196p;

    static {
        g gVar = new g("NONE", 0);
        f278187d = gVar;
        g gVar2 = new g("REDPACKET_NOT_RECEIVE", 1);
        f278188e = gVar2;
        g gVar3 = new g("REDPACKET_RECEIVE", 2);
        f278189f = gVar3;
        g gVar4 = new g("COUPON_NOT_USE", 3);
        f278190g = gVar4;
        g gVar5 = new g("COUPON_USE", 4);
        f278191h = gVar5;
        g gVar6 = new g("FREEGIFT_SEND", 5);
        f278192i = gVar6;
        g gVar7 = new g("FREEGIFT_SENT", 6);
        f278193m = gVar7;
        g gVar8 = new g("LOCATION_FILLED", 7);
        f278194n = gVar8;
        g gVar9 = new g("LOCATION_BLANK", 8);
        f278195o = gVar9;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9};
        f278196p = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f278196p.clone();
    }
}
