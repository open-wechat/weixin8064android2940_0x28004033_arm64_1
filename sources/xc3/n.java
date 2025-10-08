package xc3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class n {

    /* renamed from: e, reason: collision with root package name */
    public static final n f422355e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f422356f;

    /* renamed from: g, reason: collision with root package name */
    public static final n f422357g;

    /* renamed from: h, reason: collision with root package name */
    public static final n f422358h;

    /* renamed from: i, reason: collision with root package name */
    public static final n f422359i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ n[] f422360m;

    /* renamed from: d, reason: collision with root package name */
    public final int f422361d;

    static {
        n nVar = new n("LauncherUI", 0, 1);
        f422355e = nVar;
        n nVar2 = new n("SelectConversationUI", 1, 2);
        f422356f = nVar2;
        n nVar3 = new n("MvvmSelectContactUI", 2, 3);
        f422357g = nVar3;
        n nVar4 = new n("MallIndexUI", 3, 4);
        f422358h = nVar4;
        n nVar5 = new n("UnKnown", 4, 0);
        f422359i = nVar5;
        n[] nVarArr = {nVar, nVar2, nVar3, nVar4, nVar5};
        f422360m = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16, int i17) {
        this.f422361d = i17;
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f422360m.clone();
    }
}
