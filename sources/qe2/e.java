package qe2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f336127d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f336128e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f336129f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ e[] f336130g;

    static {
        e eVar = new e("NONE", 0);
        f336127d = eVar;
        e eVar2 = new e("COUPON_NOT_USED", 1);
        f336128e = eVar2;
        e eVar3 = new e("COUPON_USED", 2);
        f336129f = eVar3;
        e[] eVarArr = {eVar, eVar2, eVar3};
        f336130g = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f336130g.clone();
    }
}
