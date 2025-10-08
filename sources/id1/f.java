package id1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f[] f269310d;

    static {
        f[] fVarArr = {new f("COMPILE_FINISHED", 0, 1), new f("COMPILE_INTERRUPTED", 1, 2), new f("COMPILE_TIMEOUT", 2, 3)};
        f269310d = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16, int i17) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f269310d.clone();
    }
}
