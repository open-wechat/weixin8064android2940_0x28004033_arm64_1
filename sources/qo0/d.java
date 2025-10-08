package qo0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final b f338329e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f338330f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f338331g;

    /* renamed from: h, reason: collision with root package name */
    public static final d f338332h;

    /* renamed from: i, reason: collision with root package name */
    public static final d f338333i;

    /* renamed from: m, reason: collision with root package name */
    public static final d f338334m;

    /* renamed from: n, reason: collision with root package name */
    public static final d f338335n;

    /* renamed from: o, reason: collision with root package name */
    public static final d f338336o;

    /* renamed from: p, reason: collision with root package name */
    public static final d f338337p;

    /* renamed from: q, reason: collision with root package name */
    public static final d f338338q;

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ d[] f338339r;

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f338340s;

    /* renamed from: d, reason: collision with root package name */
    public final int f338341d;

    static {
        d dVar = new d("None", 0, -1);
        f338330f = dVar;
        d dVar2 = new d("FancyText", 1, 2);
        d dVar3 = new d("WhenWhere", 2, 3);
        ph5.b bVar = (ph5.b) c.f338328a;
        d dVar4 = new d("Emotion", 3, bVar.d() + 1);
        d dVar5 = new d("MovieTitle", 4, 0);
        f338331g = dVar5;
        d dVar6 = new d("ContentDesc", 5, 1);
        f338332h = dVar6;
        d dVar7 = new d("Font", 6, 8);
        f338333i = dVar7;
        d dVar8 = new d("ColorStyle", 7, bVar.d() + 2);
        f338334m = dVar8;
        d dVar9 = new d("AnimStyle", 8, 13);
        f338335n = dVar9;
        d dVar10 = new d("TimbreTTS", 9, 9);
        f338336o = dVar10;
        d dVar11 = new d("TimbreSTS", 10, 10);
        d dVar12 = new d("Transtition", 11, 11);
        f338337p = dVar12;
        d dVar13 = new d("TimbreVoiceChange", 12, 12);
        f338338q = dVar13;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10, dVar11, dVar12, dVar13};
        f338339r = dVarArr;
        f338340s = wh5.b.a(dVarArr);
        f338329e = new b(null);
    }

    public d(String str, int i16, int i17) {
        this.f338341d = i17;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f338339r.clone();
    }
}
