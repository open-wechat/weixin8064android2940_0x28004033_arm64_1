package k53;

/* loaded from: classes3.dex */
public final class t extends Enum {

    /* renamed from: d */
    public static final t f286381d;

    /* renamed from: e */
    public static final t f286382e;

    /* renamed from: f */
    public static final t f286383f;

    /* renamed from: g */
    public static final t f286384g;

    /* renamed from: h */
    public static final t f286385h;

    /* renamed from: i */
    public static final t f286386i;

    /* renamed from: m */
    public static final t f286387m;

    /* renamed from: n */
    public static final t f286388n;

    /* renamed from: o */
    public static final t f286389o;

    /* renamed from: p */
    public static final t f286390p;

    /* renamed from: q */
    public static final t f286391q;

    /* renamed from: r */
    public static final t f286392r;

    /* renamed from: s */
    public static final t f286393s;

    /* renamed from: t */
    public static final t f286394t;

    /* renamed from: u */
    public static final t f286395u;

    /* renamed from: v */
    public static final t f286396v;

    /* renamed from: w */
    public static final /* synthetic */ t[] f286397w;

    static {
        t tVar = new t("SCALE_PREPARE", 0);
        f286381d = tVar;
        t tVar2 = new t("SCALE_ING", 1);
        f286382e = tVar2;
        t tVar3 = new t("SCALE_END", 2);
        f286383f = tVar3;
        t tVar4 = new t("SCALE_RESET", 3);
        f286384g = tVar4;
        t tVar5 = new t("MOVE_DOWN", 4);
        f286385h = tVar5;
        t tVar6 = new t("MOVE_SCROLL", 5);
        f286386i = tVar6;
        t tVar7 = new t("MOVE_VERTICAL_SCROLL", 6);
        f286387m = tVar7;
        t tVar8 = new t("MOVE_FLING", 7);
        f286388n = tVar8;
        t tVar9 = new t("MOVE_BOUNCE", 8);
        f286389o = tVar9;
        t tVar10 = new t("MOVE_UP", 9);
        f286390p = tVar10;
        t tVar11 = new t("TAP_PRESS", 10);
        f286391q = tVar11;
        t tVar12 = new t("TAP_SINGLE", 11);
        f286392r = tVar12;
        t tVar13 = new t("TAP_DOUBLE", 12);
        f286393s = tVar13;
        t tVar14 = new t("DRAG_EXIT_PREPARE", 13);
        f286394t = tVar14;
        t tVar15 = new t("DRAG_EXIT_ING", 14);
        f286395u = tVar15;
        t tVar16 = new t("DRAG_EXIT_END", 15);
        f286396v = tVar16;
        t[] tVarArr = {tVar, tVar2, tVar3, tVar4, tVar5, tVar6, tVar7, tVar8, tVar9, tVar10, tVar11, tVar12, tVar13, tVar14, tVar15, tVar16, new t("RAW", 16)};
        f286397w = tVarArr;
        wh5.b.a(tVarArr);
    }

    public t(String str, int i16) {
        super(str, i16);
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f286397w.clone();
    }
}
