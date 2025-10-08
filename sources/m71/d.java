package m71;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final c f302972d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f302973e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f302974f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f302975g;

    /* renamed from: h, reason: collision with root package name */
    public static final d f302976h;

    /* renamed from: i, reason: collision with root package name */
    public static final d f302977i;

    /* renamed from: m, reason: collision with root package name */
    public static final d f302978m;

    /* renamed from: n, reason: collision with root package name */
    public static final d f302979n;

    /* renamed from: o, reason: collision with root package name */
    public static final d f302980o;

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ d[] f302981p;

    static {
        d dVar = new d("NETWORK", 0);
        f302973e = dVar;
        d dVar2 = new d("EXTRACT", 1);
        f302974f = dVar2;
        d dVar3 = new d("EXTRACT_NOT_SUPPORT", 2);
        f302975g = dVar3;
        d dVar4 = new d("DECODE", 3);
        f302976h = dVar4;
        d dVar5 = new d("DECODE_NOT_SUPPORT", 4);
        f302977i = dVar5;
        d dVar6 = new d("RENDER", 5);
        f302978m = dVar6;
        d dVar7 = new d("ILLEGAL", 6);
        f302979n = dVar7;
        d dVar8 = new d("OTHER", 7);
        f302980o = dVar8;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8};
        f302981p = dVarArr;
        wh5.b.a(dVarArr);
        f302972d = new c(null);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f302981p.clone();
    }
}
