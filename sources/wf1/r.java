package wf1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class r {

    /* renamed from: d, reason: collision with root package name */
    public static final r f391585d;

    /* renamed from: e, reason: collision with root package name */
    public static final r f391586e;

    /* renamed from: f, reason: collision with root package name */
    public static final r f391587f;

    /* renamed from: g, reason: collision with root package name */
    public static final r f391588g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ r[] f391589h;

    static {
        r rVar = new r("NotExpired", 0);
        f391585d = rVar;
        r rVar2 = new r("Expired", 1);
        f391586e = rVar2;
        r rVar3 = new r("Empty", 2);
        f391587f = rVar3;
        r rVar4 = new r("NotExist", 3);
        f391588g = rVar4;
        r[] rVarArr = {rVar, rVar2, rVar3, rVar4};
        f391589h = rVarArr;
        wh5.b.a(rVarArr);
    }

    public r(String str, int i16) {
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f391589h.clone();
    }
}
