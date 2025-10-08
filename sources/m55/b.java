package m55;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f302738d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f302739e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f302740f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f302741g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b[] f302742h;

    static {
        b bVar = new b("CASE_INCLUDE_INCLUDE", 0, 1);
        f302738d = bVar;
        b bVar2 = new b("CASE_INCLUDE_EDGE", 1, 2);
        f302739e = bVar2;
        b bVar3 = new b("CASE_EDGE_INCLUDE", 2, 3);
        f302740f = bVar3;
        b bVar4 = new b("CASE_OTHER", 3, 4);
        f302741g = bVar4;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4};
        f302742h = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, int i17) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f302742h.clone();
    }
}
