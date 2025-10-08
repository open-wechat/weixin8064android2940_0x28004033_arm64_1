package f74;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f226782d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f226783e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ k[] f226784f;

    static {
        k kVar = new k("LIKE", 0, 1);
        f226782d = kVar;
        k kVar2 = new k("UNLIKE", 1, 2);
        f226783e = kVar2;
        k[] kVarArr = {kVar, kVar2};
        f226784f = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16, int i17) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f226784f.clone();
    }
}
