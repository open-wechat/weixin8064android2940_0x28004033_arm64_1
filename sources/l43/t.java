package l43;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static final t f295716d;

    /* renamed from: e, reason: collision with root package name */
    public static final t f295717e;

    /* renamed from: f, reason: collision with root package name */
    public static final t f295718f;

    /* renamed from: g, reason: collision with root package name */
    public static final t f295719g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ t[] f295720h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f295721i;

    static {
        t tVar = new t("UNKNOWN", 0);
        f295716d = tVar;
        t tVar2 = new t("IMAGE", 1);
        f295717e = tVar2;
        t tVar3 = new t("VIDEO", 2);
        f295718f = tVar3;
        t tVar4 = new t("LIVE_IMAGE", 3);
        f295719g = tVar4;
        t[] tVarArr = {tVar, tVar2, tVar3, tVar4};
        f295720h = tVarArr;
        f295721i = wh5.b.a(tVarArr);
    }

    public t(String str, int i16) {
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f295720h.clone();
    }
}
