package b62;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f[] f12771d;

    static {
        f[] fVarArr = {new f("TRANSPORT", 0), new f("ENTER_HINT", 1)};
        f12771d = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f12771d.clone();
    }
}
