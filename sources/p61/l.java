package p61;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class l {

    /* renamed from: e, reason: collision with root package name */
    public static final l f324591e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f324592f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f324593g;

    /* renamed from: h, reason: collision with root package name */
    public static final l f324594h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ l[] f324595i;

    /* renamed from: d, reason: collision with root package name */
    public final int f324596d;

    static {
        l lVar = new l("OK", 0, 0);
        f324591e = lVar;
        l lVar2 = new l("FAIL_OTHER", 1, 1);
        f324592f = lVar2;
        l lVar3 = new l("FAIL_ADD_STAR_REACHED_MAXIMUM_LIMIT", 2, 2);
        f324593g = lVar3;
        l lVar4 = new l("FAIL_ADD_STAR_BLOCKED", 3, 3);
        f324594h = lVar4;
        l[] lVarArr = {lVar, lVar2, lVar3, lVar4};
        f324595i = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16, int i17) {
        this.f324596d = i17;
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f324595i.clone();
    }
}
