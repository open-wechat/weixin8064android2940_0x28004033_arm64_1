package n22;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class p0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ p0[] f308320d;

    static {
        p0[] p0VarArr = {new p0("EndExpose", 0), new p0("StartExpose", 1)};
        f308320d = p0VarArr;
        wh5.b.a(p0VarArr);
    }

    public p0(String str, int i16) {
    }

    public static p0 valueOf(String str) {
        return (p0) Enum.valueOf(p0.class, str);
    }

    public static p0[] values() {
        return (p0[]) f308320d.clone();
    }
}
