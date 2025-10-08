package p42;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static final t f324344d;

    /* renamed from: e, reason: collision with root package name */
    public static final t f324345e;

    /* renamed from: f, reason: collision with root package name */
    public static final t f324346f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ t[] f324347g;

    static {
        t tVar = new t("ORIGINAL", 0);
        f324344d = tVar;
        t tVar2 = new t("THUMBNAIL", 1);
        f324345e = tVar2;
        t tVar3 = new t("DETAIL", 2);
        f324346f = tVar3;
        t[] tVarArr = {tVar, tVar2, tVar3};
        f324347g = tVarArr;
        wh5.b.a(tVarArr);
    }

    public t(String str, int i16) {
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f324347g.clone();
    }
}
