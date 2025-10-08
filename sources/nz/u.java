package nz;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class u {

    /* renamed from: d, reason: collision with root package name */
    public static final u f315525d;

    /* renamed from: e, reason: collision with root package name */
    public static final u f315526e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ u[] f315527f;

    static {
        u uVar = new u("STRATEGY_SPEED", 0, 0);
        f315525d = uVar;
        u uVar2 = new u("STRATEGY_SAMPLING", 1, 1);
        f315526e = uVar2;
        u[] uVarArr = {uVar, uVar2};
        f315527f = uVarArr;
        wh5.b.a(uVarArr);
    }

    public u(String str, int i16, int i17) {
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f315527f.clone();
    }
}
