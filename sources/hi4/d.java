package hi4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final d f262000e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f262001f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f262002g;

    /* renamed from: h, reason: collision with root package name */
    public static final d f262003h;

    /* renamed from: i, reason: collision with root package name */
    public static final d f262004i;

    /* renamed from: m, reason: collision with root package name */
    public static final d f262005m;

    /* renamed from: n, reason: collision with root package name */
    public static final d f262006n;

    /* renamed from: o, reason: collision with root package name */
    public static final d f262007o;

    /* renamed from: p, reason: collision with root package name */
    public static final d f262008p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ d[] f262009q;

    /* renamed from: d, reason: collision with root package name */
    public final int f262010d;

    static {
        d dVar = new d("PULL", 0, 1000);
        f262000e = dVar;
        d dVar2 = new d("EXPOSE", 1, 2000);
        f262001f = dVar2;
        d dVar3 = new d("CLICK", 2, 3000);
        d dVar4 = new d("ALL_SEARCH", 3, 3013);
        f262002g = dVar4;
        d dVar5 = new d("TO_TEACH_PAGE", 4, 3016);
        f262003h = dVar5;
        d dVar6 = new d("TO_AI_SEARCH", 5, 3040);
        f262004i = dVar6;
        d dVar7 = new d("CLICK_DELETE", 6, 3210);
        f262005m = dVar7;
        d dVar8 = new d("CLICK_EDIT", 7, 3212);
        f262006n = dVar8;
        d dVar9 = new d("CLICK_EDIT_FINISH", 8, 3213);
        f262007o = dVar9;
        d dVar10 = new d("CLICK_SHOW_DIALOG", 9, 3406);
        f262008p = dVar10;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10};
        f262009q = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16, int i17) {
        this.f262010d = i17;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f262009q.clone();
    }
}
