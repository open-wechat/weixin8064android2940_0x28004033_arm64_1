package jk1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class n {

    /* renamed from: e, reason: collision with root package name */
    public static final n f280516e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f280517f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ n[] f280518g;

    /* renamed from: d, reason: collision with root package name */
    public final int f280519d;

    static {
        n nVar = new n("DATE", 0, 1);
        f280516e = nVar;
        n nVar2 = new n("RECORD", 1, 2);
        f280517f = nVar2;
        n[] nVarArr = {nVar, nVar2};
        f280518g = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16, int i17) {
        this.f280519d = i17;
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f280518g.clone();
    }
}
