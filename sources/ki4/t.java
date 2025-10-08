package ki4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static final t f290465d;

    /* renamed from: e, reason: collision with root package name */
    public static final t f290466e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ t[] f290467f;

    static {
        t tVar = new t("INIT_DATA", 0);
        f290465d = tVar;
        t tVar2 = new t("REFRESH_BUTTON", 1);
        f290466e = tVar2;
        t[] tVarArr = {tVar, tVar2};
        f290467f = tVarArr;
        wh5.b.a(tVarArr);
    }

    public t(String str, int i16) {
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f290467f.clone();
    }
}
