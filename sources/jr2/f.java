package jr2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final f f283151d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ f[] f283152e;

    static {
        f fVar = new f("Unknown", 0);
        f283151d = fVar;
        f[] fVarArr = {fVar, new f("GradientBlur", 1), new f("Blur", 2)};
        f283152e = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f283152e.clone();
    }
}
