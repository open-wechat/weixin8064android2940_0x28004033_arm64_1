package ui5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final e f373286e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f373287f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f373288g;

    /* renamed from: h, reason: collision with root package name */
    public static final e f373289h;

    /* renamed from: i, reason: collision with root package name */
    public static final e f373290i;

    /* renamed from: m, reason: collision with root package name */
    public static final e f373291m;

    /* renamed from: n, reason: collision with root package name */
    public static final e f373292n;

    /* renamed from: o, reason: collision with root package name */
    public static final e f373293o;

    /* renamed from: p, reason: collision with root package name */
    public static final e f373294p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ e[] f373295q;

    /* renamed from: d, reason: collision with root package name */
    public final String f373296d;

    static {
        e eVar = new e("FIELD", 0, null, 1, null);
        f373286e = eVar;
        e eVar2 = new e("FILE", 1, null, 1, null);
        f373287f = eVar2;
        e eVar3 = new e("PROPERTY", 2, null, 1, null);
        f373288g = eVar3;
        e eVar4 = new e("PROPERTY_GETTER", 3, "get");
        f373289h = eVar4;
        e eVar5 = new e("PROPERTY_SETTER", 4, "set");
        f373290i = eVar5;
        e eVar6 = new e("RECEIVER", 5, null, 1, null);
        f373291m = eVar6;
        e eVar7 = new e("CONSTRUCTOR_PARAMETER", 6, "param");
        f373292n = eVar7;
        e eVar8 = new e("SETTER_PARAMETER", 7, "setparam");
        f373293o = eVar8;
        e eVar9 = new e("PROPERTY_DELEGATE_FIELD", 8, "delegate");
        f373294p = eVar9;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, eVar9};
        f373295q = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16, String str2) {
        this.f373296d = str2 == null ? rk5.a.c(name()) : str2;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f373295q.clone();
    }

    public /* synthetic */ e(String str, int i16, String str2, int i17, kotlin.jvm.internal.i iVar) {
        this(str, i16, (i17 & 1) != 0 ? null : str2);
    }
}
