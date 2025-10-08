package b94;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class v2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ v2[] f13528d;

    static {
        v2[] v2VarArr = {new v2("pre", 0, 0), new v2("next", 1, 1), new v2("MAX", 2, 1), new v2("MIN", 3, 0), new v2("COUNT", 4, 2)};
        f13528d = v2VarArr;
        wh5.b.a(v2VarArr);
    }

    public v2(String str, int i16, int i17) {
    }

    public static v2 valueOf(String str) {
        return (v2) Enum.valueOf(v2.class, str);
    }

    public static v2[] values() {
        return (v2[]) f13528d.clone();
    }
}
