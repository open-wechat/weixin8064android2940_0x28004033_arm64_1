package e80;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class h1 {

    /* renamed from: d, reason: collision with root package name */
    public static final h1 f219668d;

    /* renamed from: e, reason: collision with root package name */
    public static final h1 f219669e;

    /* renamed from: f, reason: collision with root package name */
    public static final h1 f219670f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ h1[] f219671g;

    static {
        h1 h1Var = new h1("Video", 0);
        f219668d = h1Var;
        h1 h1Var2 = new h1("Photo", 1);
        f219669e = h1Var2;
        h1 h1Var3 = new h1("LivePhoto", 2);
        f219670f = h1Var3;
        h1[] h1VarArr = {h1Var, h1Var2, h1Var3};
        f219671g = h1VarArr;
        wh5.b.a(h1VarArr);
    }

    public h1(String str, int i16) {
    }

    public static h1 valueOf(String str) {
        return (h1) Enum.valueOf(h1.class, str);
    }

    public static h1[] values() {
        return (h1[]) f219671g.clone();
    }
}
