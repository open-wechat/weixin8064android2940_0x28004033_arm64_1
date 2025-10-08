package v55;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class w {

    /* renamed from: e, reason: collision with root package name */
    public static final v f378980e;

    /* renamed from: f, reason: collision with root package name */
    public static final w f378981f;

    /* renamed from: g, reason: collision with root package name */
    public static final w f378982g;

    /* renamed from: h, reason: collision with root package name */
    public static final w f378983h;

    /* renamed from: i, reason: collision with root package name */
    public static final w f378984i;

    /* renamed from: m, reason: collision with root package name */
    public static final w f378985m;

    /* renamed from: n, reason: collision with root package name */
    public static final w f378986n;

    /* renamed from: o, reason: collision with root package name */
    public static final w f378987o;

    /* renamed from: p, reason: collision with root package name */
    public static final w f378988p;

    /* renamed from: q, reason: collision with root package name */
    public static final w f378989q;

    /* renamed from: r, reason: collision with root package name */
    public static final w f378990r;

    /* renamed from: s, reason: collision with root package name */
    public static final w f378991s;

    /* renamed from: t, reason: collision with root package name */
    public static final w f378992t;

    /* renamed from: u, reason: collision with root package name */
    public static final w f378993u;

    /* renamed from: v, reason: collision with root package name */
    public static final w f378994v;

    /* renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ w[] f378995w;

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f378996x;

    /* renamed from: d, reason: collision with root package name */
    public final int f378997d;

    static {
        w wVar = new w("UNKNOWN", 0, 0);
        f378981f = wVar;
        w wVar2 = new w("ORIGIN_IMAGE", 1, 1);
        f378982g = wVar2;
        w wVar3 = new w("MID_IMAGE", 2, 2);
        f378983h = wVar3;
        w wVar4 = new w("THUMB_IMAGE", 3, 3);
        f378984i = wVar4;
        w wVar5 = new w("HD_THUMB_IMAGE", 4, 4);
        f378985m = wVar5;
        w wVar6 = new w("MID_HEVC_IMAGE", 5, 8);
        f378986n = wVar6;
        w wVar7 = new w("ORIGIN_HEVC_IMAGE", 6, 9);
        f378987o = wVar7;
        w wVar8 = new w("LIVE_PHOTO_VIDEO", 7, 10);
        f378988p = wVar8;
        w wVar9 = new w("HD_LIVE_PHOTO_VIDEO", 8, 11);
        f378989q = wVar9;
        w wVar10 = new w("ORIGIN_VIDEO", 9, 5);
        f378990r = wVar10;
        w wVar11 = new w("VIDEO", 10, 6);
        f378991s = wVar11;
        w wVar12 = new w("VIDEO_THUMB", 11, 7);
        f378992t = wVar12;
        w wVar13 = new w("AUDIO", 12, 10);
        f378993u = wVar13;
        w wVar14 = new w("RECORD_DATA_ITEM", 13, 11);
        f378994v = wVar14;
        w[] wVarArr = {wVar, wVar2, wVar3, wVar4, wVar5, wVar6, wVar7, wVar8, wVar9, wVar10, wVar11, wVar12, wVar13, wVar14};
        f378995w = wVarArr;
        f378996x = wh5.b.a(wVarArr);
        f378980e = new v(null);
    }

    public w(String str, int i16, int i17) {
        this.f378997d = i17;
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) f378995w.clone();
    }
}
