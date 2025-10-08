package i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f[] f265971d;

    static {
        f[] fVarArr = {new f("START", 0), new f("STEP", 1), new f("SUCCESS", 2), new f("FAIL", 3)};
        f265971d = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f265971d.clone();
    }
}
