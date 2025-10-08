package vi4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class d0 {

    /* renamed from: d, reason: collision with root package name */
    public static final d0 f382829d;

    /* renamed from: e, reason: collision with root package name */
    public static final d0 f382830e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ d0[] f382831f;

    static {
        d0 d0Var = new d0("None", 0);
        d0 d0Var2 = new d0("Trans", 1);
        f382829d = d0Var2;
        d0 d0Var3 = new d0("Revert", 2);
        f382830e = d0Var3;
        d0[] d0VarArr = {d0Var, d0Var2, d0Var3};
        f382831f = d0VarArr;
        wh5.b.a(d0VarArr);
    }

    public d0(String str, int i16) {
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) f382831f.clone();
    }
}
