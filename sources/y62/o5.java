package y62;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class o5 {

    /* renamed from: d, reason: collision with root package name */
    public static final o5 f431393d;

    /* renamed from: e, reason: collision with root package name */
    public static final o5 f431394e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ o5[] f431395f;

    static {
        o5 o5Var = new o5("Interactive", 0);
        f431393d = o5Var;
        o5 o5Var2 = new o5("Falling", 1);
        f431394e = o5Var2;
        o5[] o5VarArr = {o5Var, o5Var2};
        f431395f = o5VarArr;
        wh5.b.a(o5VarArr);
    }

    public o5(String str, int i16) {
    }

    public static o5 valueOf(String str) {
        return (o5) Enum.valueOf(o5.class, str);
    }

    public static o5[] values() {
        return (o5[]) f431395f.clone();
    }
}
