package of5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static final t f319424d;

    /* renamed from: e, reason: collision with root package name */
    public static final t f319425e;

    /* renamed from: f, reason: collision with root package name */
    public static final t f319426f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ t[] f319427g;

    static {
        t tVar = new t("EXITED", 0);
        f319424d = tVar;
        t tVar2 = new t("BOOTING", 1);
        f319425e = tVar2;
        t tVar3 = new t("BOOTED", 2);
        f319426f = tVar3;
        t[] tVarArr = {tVar, tVar2, tVar3};
        f319427g = tVarArr;
        wh5.b.a(tVarArr);
    }

    public t(String str, int i16) {
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f319427g.clone();
    }
}
