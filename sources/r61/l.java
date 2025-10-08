package r61;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class l {

    /* renamed from: e, reason: collision with root package name */
    public static final l f342779e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f342780f;

    /* renamed from: g, reason: collision with root package name */
    public static final l f342781g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ l[] f342782h;

    /* renamed from: d, reason: collision with root package name */
    public final int f342783d;

    static {
        l lVar = new l("Enqueued", 0, 1);
        f342779e = lVar;
        l lVar2 = new l("Succeed", 1, 2);
        f342780f = lVar2;
        l lVar3 = new l("Failed", 2, 3);
        f342781g = lVar3;
        l[] lVarArr = {lVar, lVar2, lVar3};
        f342782h = lVarArr;
        wh5.b.a(lVarArr);
    }

    public l(String str, int i16, int i17) {
        this.f342783d = i17;
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f342782h.clone();
    }
}
