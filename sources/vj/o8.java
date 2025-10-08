package vj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class o8 {

    /* renamed from: d, reason: collision with root package name */
    public static final o8 f383259d;

    /* renamed from: e, reason: collision with root package name */
    public static final o8 f383260e;

    /* renamed from: f, reason: collision with root package name */
    public static final o8 f383261f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ o8[] f383262g;

    static {
        o8 o8Var = new o8("NORMAL", 0);
        f383259d = o8Var;
        o8 o8Var2 = new o8("LOADING", 1);
        f383260e = o8Var2;
        o8 o8Var3 = new o8("PLAYING", 2);
        f383261f = o8Var3;
        o8[] o8VarArr = {o8Var, o8Var2, o8Var3};
        f383262g = o8VarArr;
        wh5.b.a(o8VarArr);
    }

    public o8(String str, int i16) {
    }

    public static o8 valueOf(String str) {
        return (o8) Enum.valueOf(o8.class, str);
    }

    public static o8[] values() {
        return (o8[]) f383262g.clone();
    }
}
