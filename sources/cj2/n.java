package cj2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final n f24148d;

    /* renamed from: e, reason: collision with root package name */
    public static final n f24149e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f24150f;

    /* renamed from: g, reason: collision with root package name */
    public static final n f24151g;

    /* renamed from: h, reason: collision with root package name */
    public static final n f24152h;

    /* renamed from: i, reason: collision with root package name */
    public static final n f24153i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ n[] f24154m;

    static {
        n nVar = new n("NormalEnter", 0);
        f24148d = nVar;
        n nVar2 = new n("Preload", 1);
        f24149e = nVar2;
        n nVar3 = new n("UseCache", 2);
        f24150f = nVar3;
        n nVar4 = new n("RecycleCache", 3);
        f24151g = nVar4;
        n nVar5 = new n("CancelTask", 4);
        f24152h = nVar5;
        n nVar6 = new n("LivePreload", 5);
        n nVar7 = new n("LiveUseCache", 6);
        f24153i = nVar7;
        n[] nVarArr = {nVar, nVar2, nVar3, nVar4, nVar5, nVar6, nVar7};
        f24154m = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16) {
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f24154m.clone();
    }
}
