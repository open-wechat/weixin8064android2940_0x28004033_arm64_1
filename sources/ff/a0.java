package ff;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class a0 {

    /* renamed from: e, reason: collision with root package name */
    public static final z f228438e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a0[] f228439f;

    /* renamed from: d, reason: collision with root package name */
    public final int f228440d;

    static {
        a0[] a0VarArr = {new a0("MATTE", 0, 0), new a0("SATIN", 1, 1), new a0("MOIST", 2, 2), new a0("HIGH_LIGHT", 3, 3), new a0("PEARL", 4, 4), new a0("METALLIC_LIGHT", 5, 5), new a0("NEON_LIGHT", 6, 6)};
        f228439f = a0VarArr;
        wh5.b.a(a0VarArr);
        f228438e = new z(null);
    }

    public a0(String str, int i16, int i17) {
        this.f228440d = i17;
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) f228439f.clone();
    }
}
