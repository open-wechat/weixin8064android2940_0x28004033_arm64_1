package od2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static final t f318555d;

    /* renamed from: e, reason: collision with root package name */
    public static final t f318556e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ t[] f318557f;

    static {
        t tVar = new t("ITEM", 0);
        f318555d = tVar;
        t tVar2 = new t("FOOTER", 1);
        f318556e = tVar2;
        t[] tVarArr = {tVar, tVar2};
        f318557f = tVarArr;
        wh5.b.a(tVarArr);
    }

    public t(String str, int i16) {
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f318557f.clone();
    }
}
