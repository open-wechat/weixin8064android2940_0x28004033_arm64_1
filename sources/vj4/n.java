package vj4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class n {

    /* renamed from: e, reason: collision with root package name */
    public static final n f383540e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f383541f;

    /* renamed from: g, reason: collision with root package name */
    public static final n f383542g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ n[] f383543h;

    /* renamed from: d, reason: collision with root package name */
    public final int f383544d;

    static {
        n nVar = new n("None", 0, 0);
        f383540e = nVar;
        n nVar2 = new n("ColdBoot", 1, 1);
        f383541f = nVar2;
        n nVar3 = new n("WarmBoot", 2, 2);
        f383542g = nVar3;
        n[] nVarArr = {nVar, nVar2, nVar3};
        f383543h = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16, int i17) {
        this.f383544d = i17;
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f383543h.clone();
    }
}
