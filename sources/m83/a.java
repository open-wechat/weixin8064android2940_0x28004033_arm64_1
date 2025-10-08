package m83;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f303347d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f303348e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f303349f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f303350g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f303351h;

    /* renamed from: i, reason: collision with root package name */
    public static final a f303352i;

    /* renamed from: m, reason: collision with root package name */
    public static final a f303353m;

    /* renamed from: n, reason: collision with root package name */
    public static final a f303354n;

    /* renamed from: o, reason: collision with root package name */
    public static final a f303355o;

    /* renamed from: p, reason: collision with root package name */
    public static final a f303356p;

    /* renamed from: q, reason: collision with root package name */
    public static final a f303357q;

    /* renamed from: r, reason: collision with root package name */
    public static final a f303358r;

    /* renamed from: s, reason: collision with root package name */
    public static final a f303359s;

    /* renamed from: t, reason: collision with root package name */
    public static final a f303360t;

    /* renamed from: u, reason: collision with root package name */
    public static final a f303361u;

    /* renamed from: v, reason: collision with root package name */
    public static final a f303362v;

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ a[] f303363w;

    static {
        a aVar = new a("START_PROJECTOR", 0);
        f303347d = aVar;
        a aVar2 = new a("STOP_PROJECTOR", 1);
        f303348e = aVar2;
        a aVar3 = new a("SHOW_DOODLE_LAYOUT", 2);
        f303349f = aVar3;
        a aVar4 = new a("HIDE_DOODLE_LAYOUT", 3);
        f303350g = aVar4;
        a aVar5 = new a("SET_MIC_MUTE_STATUS", 4);
        a aVar6 = new a("CLEAR_SCREEN", 5);
        f303351h = aVar6;
        a aVar7 = new a("STOP_PROJECTOR_SEND", 6);
        a aVar8 = new a("AVATAR_READY", 7);
        f303352i = aVar8;
        a aVar9 = new a("AVATAR_HIDE", 8);
        f303353m = aVar9;
        a aVar10 = new a("THUMB_VIEW_PAGE_FLIP", 9);
        f303354n = aVar10;
        a aVar11 = new a("SCREEN_ON_CLICK", 10);
        f303355o = aVar11;
        a aVar12 = new a("SLIDE_CONTENT_LEFT", 11);
        f303356p = aVar12;
        a aVar13 = new a("SLIDE_CONTENT_RIGHT", 12);
        f303357q = aVar13;
        a aVar14 = new a("REQUEST_THUMB_REFRESH", 13);
        f303358r = aVar14;
        a aVar15 = new a("ON_EDITOR_LAYOUT_CHANGE", 14);
        a aVar16 = new a("SCREEN_READY_UI_FINISH", 15);
        f303359s = aVar16;
        a aVar17 = new a("SAVE_TO_PICTURE", 16);
        f303360t = aVar17;
        a aVar18 = new a("SAVE_TO_FAV", 17);
        f303361u = aVar18;
        a aVar19 = new a("SEND_TO_FRIEND", 18);
        f303362v = aVar19;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17, aVar18, aVar19, new a("SCALE_SCREEN", 19)};
        f303363w = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f303363w.clone();
    }
}
