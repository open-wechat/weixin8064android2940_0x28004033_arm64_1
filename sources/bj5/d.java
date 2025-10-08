package bj5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class d implements a {

    /* renamed from: d, reason: collision with root package name */
    public static final d f16551d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f16552e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f16553f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f16554g;

    /* renamed from: h, reason: collision with root package name */
    public static final d f16555h;

    /* renamed from: i, reason: collision with root package name */
    public static final d f16556i;

    /* renamed from: m, reason: collision with root package name */
    public static final d f16557m;

    /* renamed from: n, reason: collision with root package name */
    public static final d f16558n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ d[] f16559o;

    static {
        d dVar = new d("FROM_IDE", 0);
        d dVar2 = new d("FROM_BACKEND", 1);
        d dVar3 = new d("FROM_TEST", 2);
        d dVar4 = new d("FROM_BUILTINS", 3);
        f16551d = dVar4;
        d dVar5 = new d("WHEN_CHECK_DECLARATION_CONFLICTS", 4);
        d dVar6 = new d("WHEN_CHECK_OVERRIDES", 5);
        d dVar7 = new d("FOR_SCRIPT", 6);
        d dVar8 = new d("FROM_REFLECTION", 7);
        f16552e = dVar8;
        d dVar9 = new d("WHEN_RESOLVE_DECLARATION", 8);
        d dVar10 = new d("WHEN_GET_DECLARATION_SCOPE", 9);
        d dVar11 = new d("WHEN_RESOLVING_DEFAULT_TYPE_ARGUMENTS", 10);
        d dVar12 = new d("FOR_ALREADY_TRACKED", 11);
        f16553f = dVar12;
        d dVar13 = new d("WHEN_GET_ALL_DESCRIPTORS", 12);
        f16554g = dVar13;
        d dVar14 = new d("WHEN_TYPING", 13);
        d dVar15 = new d("WHEN_GET_SUPER_MEMBERS", 14);
        f16555h = dVar15;
        d dVar16 = new d("FOR_NON_TRACKED_SCOPE", 15);
        f16556i = dVar16;
        d dVar17 = new d("FROM_SYNTHETIC_SCOPE", 16);
        d dVar18 = new d("FROM_DESERIALIZATION", 17);
        f16557m = dVar18;
        d dVar19 = new d("FROM_JAVA_LOADER", 18);
        f16558n = dVar19;
        d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10, dVar11, dVar12, dVar13, dVar14, dVar15, dVar16, dVar17, dVar18, dVar19, new d("WHEN_GET_LOCAL_VARIABLE", 19), new d("WHEN_FIND_BY_FQNAME", 20), new d("WHEN_GET_COMPANION_OBJECT", 21), new d("FOR_DEFAULT_IMPORTS", 22)};
        f16559o = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f16559o.clone();
    }
}
