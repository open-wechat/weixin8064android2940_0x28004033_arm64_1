package et0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f223746d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f223747e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ k[] f223748f;

    static {
        k kVar = new k("Black", 0);
        f223746d = kVar;
        k kVar2 = new k("White", 1);
        f223747e = kVar2;
        k[] kVarArr = {kVar, kVar2};
        f223748f = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f223748f.clone();
    }
}
