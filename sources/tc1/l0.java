package tc1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final l0 f363526d;

    /* renamed from: e, reason: collision with root package name */
    public static final l0 f363527e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ l0[] f363528f;

    static {
        l0 l0Var = new l0("NORMAL", 0);
        f363526d = l0Var;
        l0 l0Var2 = new l0("MANAGE", 1);
        f363527e = l0Var2;
        l0[] l0VarArr = {l0Var, l0Var2};
        f363528f = l0VarArr;
        wh5.b.a(l0VarArr);
    }

    public l0(String str, int i16) {
    }

    public static l0 valueOf(String str) {
        return (l0) Enum.valueOf(l0.class, str);
    }

    public static l0[] values() {
        return (l0[]) f363528f.clone();
    }
}
