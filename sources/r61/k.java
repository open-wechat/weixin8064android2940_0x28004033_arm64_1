package r61;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final j f342774d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f342775e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f342776f;

    /* renamed from: g, reason: collision with root package name */
    public static final k f342777g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ k[] f342778h;

    static {
        k kVar = new k("HIGH", 0);
        f342775e = kVar;
        k kVar2 = new k("LOW", 1);
        f342776f = kVar2;
        k kVar3 = new k("IMMEDIATE", 2);
        f342777g = kVar3;
        k[] kVarArr = {kVar, kVar2, kVar3};
        f342778h = kVarArr;
        wh5.b.a(kVarArr);
        f342774d = new j(null);
    }

    public k(String str, int i16) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f342778h.clone();
    }
}
