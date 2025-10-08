package x25;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class s0 {

    /* renamed from: d, reason: collision with root package name */
    public static final s0 f419636d;

    /* renamed from: e, reason: collision with root package name */
    public static final s0 f419637e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ s0[] f419638f;

    static {
        s0 s0Var = new s0("Success", 0);
        f419636d = s0Var;
        s0 s0Var2 = new s0("MaxLimit", 1);
        f419637e = s0Var2;
        s0[] s0VarArr = {s0Var, s0Var2};
        f419638f = s0VarArr;
        wh5.b.a(s0VarArr);
    }

    public s0(String str, int i16) {
    }

    public static s0 valueOf(String str) {
        return (s0) Enum.valueOf(s0.class, str);
    }

    public static s0[] values() {
        return (s0[]) f419638f.clone();
    }
}
