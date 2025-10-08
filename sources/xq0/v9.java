package xq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class v9 {

    /* renamed from: d, reason: collision with root package name */
    public static final v9 f426782d;

    /* renamed from: e, reason: collision with root package name */
    public static final v9 f426783e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ v9[] f426784f;

    static {
        v9 v9Var = new v9("DOWNLOAD_PROGRESS", 0);
        f426782d = v9Var;
        v9 v9Var2 = new v9("SELECT_STATE", 1);
        f426783e = v9Var2;
        v9[] v9VarArr = {v9Var, v9Var2};
        f426784f = v9VarArr;
        wh5.b.a(v9VarArr);
    }

    public v9(String str, int i16) {
    }

    public static v9 valueOf(String str) {
        return (v9) Enum.valueOf(v9.class, str);
    }

    public static v9[] values() {
        return (v9[]) f426784f.clone();
    }
}
