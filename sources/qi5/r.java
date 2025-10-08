package qi5;

import java.util.Set;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class r {

    /* renamed from: h, reason: collision with root package name */
    public static final Set f337505h;

    /* renamed from: i, reason: collision with root package name */
    public static final r f337506i;

    /* renamed from: m, reason: collision with root package name */
    public static final r f337507m;

    /* renamed from: n, reason: collision with root package name */
    public static final r f337508n;

    /* renamed from: o, reason: collision with root package name */
    public static final r f337509o;

    /* renamed from: p, reason: collision with root package name */
    public static final r f337510p;

    /* renamed from: q, reason: collision with root package name */
    public static final r f337511q;

    /* renamed from: r, reason: collision with root package name */
    public static final r f337512r;

    /* renamed from: s, reason: collision with root package name */
    public static final r f337513s;

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ r[] f337514t;

    /* renamed from: d, reason: collision with root package name */
    public final sj5.g f337515d;

    /* renamed from: e, reason: collision with root package name */
    public final sj5.g f337516e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f337517f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f337518g;

    static {
        r rVar = new r("BOOLEAN", 0, "Boolean");
        f337506i = rVar;
        r rVar2 = new r("CHAR", 1, "Char");
        f337507m = rVar2;
        r rVar3 = new r("BYTE", 2, "Byte");
        f337508n = rVar3;
        r rVar4 = new r("SHORT", 3, "Short");
        f337509o = rVar4;
        r rVar5 = new r("INT", 4, "Int");
        f337510p = rVar5;
        r rVar6 = new r("FLOAT", 5, "Float");
        f337511q = rVar6;
        r rVar7 = new r("LONG", 6, "Long");
        f337512r = rVar7;
        r rVar8 = new r("DOUBLE", 7, "Double");
        f337513s = rVar8;
        r[] rVarArr = {rVar, rVar2, rVar3, rVar4, rVar5, rVar6, rVar7, rVar8};
        f337514t = rVarArr;
        wh5.b.a(rVarArr);
        f337505h = ph5.z.y0(new r[]{rVar2, rVar3, rVar4, rVar5, rVar6, rVar7, rVar8});
    }

    public r(String str, int i16, String str2) {
        this.f337515d = sj5.g.k(str2);
        this.f337516e = sj5.g.k(str2.concat("Array"));
        oh5.i iVar = oh5.i.f319904e;
        this.f337517f = oh5.h.b(iVar, new q(this));
        this.f337518g = oh5.h.b(iVar, new p(this));
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f337514t.clone();
    }
}
