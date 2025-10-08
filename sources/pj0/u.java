package pj0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class u {

    /* renamed from: d, reason: collision with root package name */
    public static final u f327772d;

    /* renamed from: e, reason: collision with root package name */
    public static final u f327773e;

    /* renamed from: f, reason: collision with root package name */
    public static final u f327774f;

    /* renamed from: g, reason: collision with root package name */
    public static final u f327775g;

    /* renamed from: h, reason: collision with root package name */
    public static final u f327776h;

    /* renamed from: i, reason: collision with root package name */
    public static final u f327777i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ u[] f327778m;

    static {
        u uVar = new u("Init", 0);
        f327772d = uVar;
        u uVar2 = new u("Block", 1);
        f327773e = uVar2;
        u uVar3 = new u("OK", 2);
        f327774f = uVar3;
        u uVar4 = new u("Fail", 3);
        f327775g = uVar4;
        u uVar5 = new u("Wait", 4);
        f327776h = uVar5;
        u uVar6 = new u("Running", 5);
        f327777i = uVar6;
        u[] uVarArr = {uVar, uVar2, uVar3, uVar4, uVar5, uVar6, new u("Transfer", 6)};
        f327778m = uVarArr;
        wh5.b.a(uVarArr);
    }

    public u(String str, int i16) {
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) f327778m.clone();
    }
}
