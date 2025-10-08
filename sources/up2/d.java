package up2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final d f374667e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f374668f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f374669g;

    /* renamed from: h, reason: collision with root package name */
    public static final d f374670h;

    /* renamed from: i, reason: collision with root package name */
    public static final d f374671i;

    /* renamed from: m, reason: collision with root package name */
    public static final d f374672m;

    /* renamed from: n, reason: collision with root package name */
    public static final d f374673n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ d[] f374674o;

    /* renamed from: d, reason: collision with root package name */
    public final int f374675d;

    static {
        d dVar = new d("NONE", 0, 0);
        f374667e = dVar;
        d dVar2 = new d("FINDER_LIVE", 1, 1);
        f374668f = dVar2;
        d dVar3 = new d("SQUARE_LIVE", 2, 2);
        f374669g = dVar3;
        d dVar4 = new d("SHOP_LIVE", 3, 3);
        f374670h = dVar4;
        d dVar5 = new d("IMAGE", 4, 4);
        f374671i = dVar5;
        d dVar6 = new d("WINDOW_FLOAT", 5, 5);
        f374672m = dVar6;
        d dVar7 = new d("SCROLL_SQUARE", 6, 6);
        f374673n = dVar7;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7};
        f374674o = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16, int i17) {
        this.f374675d = i17;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f374674o.clone();
    }
}
