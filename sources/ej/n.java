package ej;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class n {

    /* renamed from: e, reason: collision with root package name */
    public static final n f221734e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f221735f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ n[] f221736g;

    /* renamed from: d, reason: collision with root package name */
    public final int f221737d;

    static {
        n nVar = new n("AskCheck", 0, 0);
        f221734e = nVar;
        n nVar2 = new n("Silence", 1, 2);
        f221735f = nVar2;
        n[] nVarArr = {nVar, nVar2};
        f221736g = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16, int i17) {
        this.f221737d = i17;
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f221736g.clone();
    }
}
