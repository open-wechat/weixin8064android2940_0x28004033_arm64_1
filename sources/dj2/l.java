package dj2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final l f211927d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f211928e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f211929f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ l[] f211930g;

    static {
        l lVar = new l("LOADING", 0);
        f211927d = lVar;
        l lVar2 = new l("PENDING", 1);
        f211928e = lVar2;
        l lVar3 = new l("WAITING", 2);
        f211929f = lVar3;
        l[] lVarArr = {lVar, lVar2, lVar3};
        f211930g = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16) {
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f211930g.clone();
    }
}
