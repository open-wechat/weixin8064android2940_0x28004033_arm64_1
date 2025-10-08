package qb2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class w9 {

    /* renamed from: d, reason: collision with root package name */
    public static final w9 f335085d;

    /* renamed from: e, reason: collision with root package name */
    public static final w9 f335086e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ w9[] f335087f;

    static {
        w9 w9Var = new w9("SingleResponseChoice", 0, 1);
        f335085d = w9Var;
        w9 w9Var2 = new w9("MultipleResponseChoice", 1, 4);
        f335086e = w9Var2;
        w9[] w9VarArr = {w9Var, w9Var2};
        f335087f = w9VarArr;
        wh5.b.a(w9VarArr);
    }

    public w9(String str, int i16, int i17) {
    }

    public static w9 valueOf(String str) {
        return (w9) Enum.valueOf(w9.class, str);
    }

    public static w9[] values() {
        return (w9[]) f335087f.clone();
    }
}
