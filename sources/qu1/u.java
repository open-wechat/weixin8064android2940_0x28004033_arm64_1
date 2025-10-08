package qu1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class u {

    /* renamed from: d, reason: collision with root package name */
    public static final u f340220d;

    /* renamed from: e, reason: collision with root package name */
    public static final u f340221e;

    /* renamed from: f, reason: collision with root package name */
    public static final u f340222f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ u[] f340223g;

    static {
        u uVar = new u("Up", 0);
        f340220d = uVar;
        u uVar2 = new u("Down", 1);
        f340221e = uVar2;
        u uVar3 = new u("None", 2);
        f340222f = uVar3;
        u[] uVarArr = {uVar, uVar2, uVar3};
        f340223g = uVarArr;
        wh5.b.a(uVarArr);
    }

    public u(String str, int i16) {
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f340223g.clone();
    }
}
