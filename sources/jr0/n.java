package jr0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final n f282738d;

    /* renamed from: e, reason: collision with root package name */
    public static final n f282739e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f282740f;

    /* renamed from: g, reason: collision with root package name */
    public static final n f282741g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ n[] f282742h;

    static {
        n nVar = new n("NONE", 0);
        f282738d = nVar;
        n nVar2 = new n("FILTER", 1);
        f282739e = nVar2;
        n nVar3 = new n("MAKEUP", 2);
        f282740f = nVar3;
        n nVar4 = new n("FACE_EFFECT", 3);
        f282741g = nVar4;
        n[] nVarArr = {nVar, nVar2, nVar3, nVar4};
        f282742h = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16) {
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f282742h.clone();
    }
}
