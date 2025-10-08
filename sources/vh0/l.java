package vh0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f381715d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f381716e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f381717f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ l[] f381718g;

    static {
        l lVar = new l("LIVE_OUT_ROOM", 0);
        f381715d = lVar;
        l lVar2 = new l("LIVE_IN_ROOM", 1);
        f381716e = lVar2;
        l lVar3 = new l("LIVE_JOIN_ROOM", 2);
        f381717f = lVar3;
        l[] lVarArr = {lVar, lVar2, lVar3};
        f381718g = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f381718g.clone();
    }
}
