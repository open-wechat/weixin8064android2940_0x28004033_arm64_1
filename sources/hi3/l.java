package hi3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class l {

    /* renamed from: e, reason: collision with root package name */
    public static final l f261949e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f261950f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ l[] f261951g;

    /* renamed from: d, reason: collision with root package name */
    public final int f261952d;

    static {
        l lVar = new l("NONE", 0, 1);
        f261949e = lVar;
        l lVar2 = new l("NORMAL", 1, 2);
        f261950f = lVar2;
        l[] lVarArr = {lVar, lVar2};
        f261951g = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16, int i17) {
        this.f261952d = i17;
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f261951g.clone();
    }
}
