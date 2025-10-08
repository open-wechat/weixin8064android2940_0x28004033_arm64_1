package do5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static final s f215197d;

    /* renamed from: e, reason: collision with root package name */
    public static final t f215198e;

    /* renamed from: f, reason: collision with root package name */
    public static final t f215199f;

    /* renamed from: g, reason: collision with root package name */
    public static final t f215200g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ t[] f215201h;

    static {
        t tVar = new t("NONE", 0, 0);
        f215198e = tVar;
        t tVar2 = new t("TIMER", 1, 1);
        f215199f = tVar2;
        t tVar3 = new t("AUTO_NEXT", 2, 2);
        f215200g = tVar3;
        t[] tVarArr = {tVar, tVar2, tVar3, new t("MAX", 3, 2), new t("MIN", 4, 0), new t("COUNT", 5, 3)};
        f215201h = tVarArr;
        wh5.b.a(tVarArr);
        f215197d = new s(null);
    }

    public t(String str, int i16, int i17) {
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f215201h.clone();
    }
}
