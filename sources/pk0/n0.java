package pk0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class n0 {

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f327925d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ n0[] f327926e;

    static {
        n0 n0Var = new n0("PreloadStrategyDefault", 0);
        n0 n0Var2 = new n0("PreloadStrategyOnlyPrelayout", 1);
        n0 n0Var3 = new n0("PreloadStrategyPreLayoutWithCacheHeight", 2);
        n0 n0Var4 = new n0("PreloadStrategyPreLayoutWithCover", 3);
        f327925d = n0Var4;
        n0[] n0VarArr = {n0Var, n0Var2, n0Var3, n0Var4};
        f327926e = n0VarArr;
        wh5.b.a(n0VarArr);
    }

    public n0(String str, int i16) {
    }

    public static n0 valueOf(String str) {
        return (n0) Enum.valueOf(n0.class, str);
    }

    public static n0[] values() {
        return (n0[]) f327926e.clone();
    }
}
