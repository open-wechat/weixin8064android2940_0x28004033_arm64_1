package xc3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class p {

    /* renamed from: f, reason: collision with root package name */
    public static final o f422362f;

    /* renamed from: g, reason: collision with root package name */
    public static final p f422363g;

    /* renamed from: h, reason: collision with root package name */
    public static final p f422364h;

    /* renamed from: i, reason: collision with root package name */
    public static final p f422365i;

    /* renamed from: m, reason: collision with root package name */
    public static final p f422366m;

    /* renamed from: n, reason: collision with root package name */
    public static final p f422367n;

    /* renamed from: o, reason: collision with root package name */
    public static final p f422368o;

    /* renamed from: p, reason: collision with root package name */
    public static final p f422369p;

    /* renamed from: q, reason: collision with root package name */
    public static final p f422370q;

    /* renamed from: r, reason: collision with root package name */
    public static final p f422371r;

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ p[] f422372s;

    /* renamed from: d, reason: collision with root package name */
    public final n f422373d;

    /* renamed from: e, reason: collision with root package name */
    public final int f422374e;

    static {
        n nVar = n.f422355e;
        p pVar = new p("MAIN_UI_WECHAT_BTN", 0, nVar, 1);
        p pVar2 = new p("MAIN_UI_ADDRESS_BTN", 1, nVar, 2);
        f422363g = pVar2;
        p pVar3 = new p("MAIN_UI_FIND_FRIEND_BTN", 2, nVar, 3);
        f422364h = pVar3;
        p pVar4 = new p("MAIN_UI_SETTINGS_BTN", 3, nVar, 4);
        f422365i = pVar4;
        p pVar5 = new p("MAIN_UI_SEARCH_BTN", 4, nVar, 5);
        f422366m = pVar5;
        p pVar6 = new p("MAIN_UI_CHAT_ECS_GIFT_BTN", 5, nVar, 6);
        f422367n = pVar6;
        p pVar7 = new p("SELECT_COV_UI_SEND_BTN", 6, n.f422356f, 1);
        f422368o = pVar7;
        p pVar8 = new p("MSELECT_CONTACT_UI_SEND_BTN", 7, n.f422357g, 1);
        f422369p = pVar8;
        p pVar9 = new p("MALL_INDEX_UI_WALLET_BTN", 8, n.f422358h, 1);
        f422370q = pVar9;
        p pVar10 = new p("UNKNOWN_VIEW", 9, n.f422359i, 0);
        f422371r = pVar10;
        p[] pVarArr = {pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8, pVar9, pVar10};
        f422372s = pVarArr;
        wh5.b.a(pVarArr);
        f422362f = new o(null);
    }

    public p(String str, int i16, n nVar, int i17) {
        this.f422373d = nVar;
        this.f422374e = i17;
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f422372s.clone();
    }

    public final String h() {
        return "<" + this.f422373d.f422361d + ',' + this.f422374e + '>';
    }
}
