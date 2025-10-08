package ne;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class x1 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ x1[] f310694d;

    static {
        x1[] x1VarArr = {new x1("ANDROID", 0, 2), new x1("IOS", 1, 1)};
        f310694d = x1VarArr;
        wh5.b.a(x1VarArr);
    }

    public x1(String str, int i16, int i17) {
    }

    public static x1 valueOf(String str) {
        return (x1) Enum.valueOf(x1.class, str);
    }

    public static x1[] values() {
        return (x1[]) f310694d.clone();
    }
}
