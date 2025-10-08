package h21;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class e2 {

    /* renamed from: d, reason: collision with root package name */
    public static final e2 f258155d;

    /* renamed from: e, reason: collision with root package name */
    public static final e2 f258156e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ e2[] f258157f;

    static {
        e2 e2Var = new e2("NORMAL", 0);
        f258155d = e2Var;
        e2 e2Var2 = new e2("EMBED", 1);
        f258156e = e2Var2;
        e2[] e2VarArr = {e2Var, e2Var2};
        f258157f = e2VarArr;
        wh5.b.a(e2VarArr);
    }

    public e2(String str, int i16) {
    }

    public static e2 valueOf(String str) {
        return (e2) Enum.valueOf(e2.class, str);
    }

    public static e2[] values() {
        return (e2[]) f258157f.clone();
    }
}
