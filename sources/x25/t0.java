package x25;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class t0 {

    /* renamed from: d, reason: collision with root package name */
    public static final t0 f419642d;

    /* renamed from: e, reason: collision with root package name */
    public static final t0 f419643e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ t0[] f419644f;

    static {
        t0 t0Var = new t0("Add", 0);
        f419642d = t0Var;
        t0 t0Var2 = new t0("Remove", 1);
        f419643e = t0Var2;
        t0[] t0VarArr = {t0Var, t0Var2};
        f419644f = t0VarArr;
        wh5.b.a(t0VarArr);
    }

    public t0(String str, int i16) {
    }

    public static t0 valueOf(String str) {
        return (t0) Enum.valueOf(t0.class, str);
    }

    public static t0[] values() {
        return (t0[]) f419644f.clone();
    }
}
