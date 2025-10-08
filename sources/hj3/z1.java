package hj3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class z1 {

    /* renamed from: d, reason: collision with root package name */
    public static final z1 f262267d;

    /* renamed from: e, reason: collision with root package name */
    public static final z1 f262268e;

    /* renamed from: f, reason: collision with root package name */
    public static final z1 f262269f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ z1[] f262270g;

    static {
        z1 z1Var = new z1("STOP", 0);
        f262267d = z1Var;
        z1 z1Var2 = new z1("PLAYING", 1);
        f262268e = z1Var2;
        z1 z1Var3 = new z1("PAUSE", 2);
        f262269f = z1Var3;
        z1[] z1VarArr = {z1Var, z1Var2, z1Var3};
        f262270g = z1VarArr;
        wh5.b.a(z1VarArr);
    }

    public z1(String str, int i16) {
    }

    public static z1 valueOf(String str) {
        return (z1) Enum.valueOf(z1.class, str);
    }

    public static z1[] values() {
        return (z1[]) f262270g.clone();
    }
}
