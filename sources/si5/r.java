package si5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class r {

    /* renamed from: d, reason: collision with root package name */
    public static final r f356726d;

    /* renamed from: e, reason: collision with root package name */
    public static final r f356727e;

    /* renamed from: f, reason: collision with root package name */
    public static final r f356728f;

    /* renamed from: g, reason: collision with root package name */
    public static final r f356729g;

    /* renamed from: h, reason: collision with root package name */
    public static final r f356730h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ r[] f356731i;

    static {
        r rVar = new r("HIDDEN", 0);
        f356726d = rVar;
        r rVar2 = new r("VISIBLE", 1);
        f356727e = rVar2;
        r rVar3 = new r("DEPRECATED_LIST_METHODS", 2);
        f356728f = rVar3;
        r rVar4 = new r("NOT_CONSIDERED", 3);
        f356729g = rVar4;
        r rVar5 = new r("DROP", 4);
        f356730h = rVar5;
        r[] rVarArr = {rVar, rVar2, rVar3, rVar4, rVar5};
        f356731i = rVarArr;
        wh5.b.a(rVarArr);
    }

    public r(String str, int i16) {
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f356731i.clone();
    }
}
