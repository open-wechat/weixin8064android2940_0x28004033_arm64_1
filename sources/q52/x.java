package q52;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class x {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ x[] f333313d;

    static {
        x[] xVarArr = {new x("LOW", 0, 0), new x("MEDIUM", 1, 1), new x("HIGH", 2, 2)};
        f333313d = xVarArr;
        wh5.b.a(xVarArr);
    }

    public x(String str, int i16, int i17) {
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) f333313d.clone();
    }
}
