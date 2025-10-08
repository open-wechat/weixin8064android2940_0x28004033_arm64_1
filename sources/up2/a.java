package up2;

/* loaded from: classes9.dex */
public final class a extends Enum {

    /* renamed from: d */
    public static final a f374653d;

    /* renamed from: e */
    public static final a f374654e;

    /* renamed from: f */
    public static final a f374655f;

    /* renamed from: g */
    public static final a f374656g;

    /* renamed from: h */
    public static final a f374657h;

    /* renamed from: i */
    public static final a f374658i;

    /* renamed from: m */
    public static final a f374659m;

    /* renamed from: n */
    public static final a f374660n;

    /* renamed from: o */
    public static final a f374661o;

    /* renamed from: p */
    public static final a f374662p;

    /* renamed from: q */
    public static final a f374663q;

    /* renamed from: r */
    public static final a f374664r;

    /* renamed from: s */
    public static final a f374665s;

    /* renamed from: t */
    public static final /* synthetic */ a[] f374666t;

    static {
        a aVar = new a("FINDER", 0);
        f374653d = aVar;
        a aVar2 = new a("FINDER_PROFILE", 1);
        f374654e = aVar2;
        a aVar3 = new a("FINDER_NORMAL_FLOW", 2);
        f374655f = aVar3;
        a aVar4 = new a("FINDER_REPLAY", 3);
        f374656g = aVar4;
        a aVar5 = new a("LIVE_SQUARE", 4);
        f374657h = aVar5;
        a aVar6 = new a("CHAT", 5);
        f374658i = aVar6;
        a aVar7 = new a("CHAT_REPLAY", 6);
        f374659m = aVar7;
        a aVar8 = new a("SNS", 7);
        f374660n = aVar8;
        a aVar9 = new a("SNS_REPLAY", 8);
        f374661o = aVar9;
        a aVar10 = new a("SNS_VIDEO", 9);
        a aVar11 = new a("LIVE_WINDOW", 10);
        f374662p = aVar11;
        a aVar12 = new a("LIVE_SCROLL_SQUARE", 11);
        a aVar13 = new a("LIVE_LITE_APP", 12);
        f374663q = aVar13;
        a aVar14 = new a("LIVE_WEB", 13);
        f374664r = aVar14;
        a aVar15 = new a("UNKNOW", 14);
        f374665s = aVar15;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15};
        f374666t = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
        super(str, i16);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f374666t.clone();
    }
}
