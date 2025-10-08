package ki5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final n f290497d;

    /* renamed from: e, reason: collision with root package name */
    public static final n f290498e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f290499f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ n[] f290500g;

    static {
        n nVar = new n("INSTANCE", 0);
        f290497d = nVar;
        n nVar2 = new n("EXTENSION_RECEIVER", 1);
        f290498e = nVar2;
        n nVar3 = new n("VALUE", 2);
        f290499f = nVar3;
        n[] nVarArr = {nVar, nVar2, nVar3};
        f290500g = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16) {
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f290500g.clone();
    }
}
