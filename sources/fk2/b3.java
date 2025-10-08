package fk2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class b3 {

    /* renamed from: e, reason: collision with root package name */
    public static final b3 f230220e;

    /* renamed from: f, reason: collision with root package name */
    public static final b3 f230221f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b3[] f230222g;

    /* renamed from: d, reason: collision with root package name */
    public final int f230223d;

    static {
        b3 b3Var = new b3("EXPOSURE", 0, 1);
        f230220e = b3Var;
        b3 b3Var2 = new b3("CLICK", 1, 2);
        f230221f = b3Var2;
        b3[] b3VarArr = {b3Var, b3Var2};
        f230222g = b3VarArr;
        wh5.b.a(b3VarArr);
    }

    public b3(String str, int i16, int i17) {
        this.f230223d = i17;
    }

    public static b3 valueOf(String str) {
        return (b3) Enum.valueOf(b3.class, str);
    }

    public static b3[] values() {
        return (b3[]) f230222g.clone();
    }
}
