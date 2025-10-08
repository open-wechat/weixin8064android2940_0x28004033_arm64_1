package md2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final l0 f304104e;

    /* renamed from: f, reason: collision with root package name */
    public static final l0 f304105f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ l0[] f304106g;

    /* renamed from: d, reason: collision with root package name */
    public final String f304107d;

    static {
        l0 l0Var = new l0("AVC", 0, "avc");
        f304104e = l0Var;
        l0 l0Var2 = new l0("HEVC", 1, "hevc");
        f304105f = l0Var2;
        l0[] l0VarArr = {l0Var, l0Var2};
        f304106g = l0VarArr;
        wh5.b.a(l0VarArr);
    }

    public l0(String str, int i16, String str2) {
        this.f304107d = str2;
    }

    public static l0 valueOf(String str) {
        return (l0) Enum.valueOf(l0.class, str);
    }

    public static l0[] values() {
        return (l0[]) f304106g.clone();
    }
}
