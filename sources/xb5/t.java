package xb5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static final t f422308d;

    /* renamed from: e, reason: collision with root package name */
    public static final t f422309e;

    /* renamed from: f, reason: collision with root package name */
    public static final t f422310f;

    /* renamed from: g, reason: collision with root package name */
    public static final t f422311g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ t[] f422312h;

    static {
        t tVar = new t("Other", 0);
        f422308d = tVar;
        t tVar2 = new t("Anchor_OPT_MENU", 1);
        f422309e = tVar2;
        t tVar3 = new t("Banner_GIFT_WALL_ITEM", 2);
        f422310f = tVar3;
        t tVar4 = new t("WECOIN_NOT_ENOUGH_RECHARGE", 3);
        f422311g = tVar4;
        t[] tVarArr = {tVar, tVar2, tVar3, tVar4};
        f422312h = tVarArr;
        wh5.b.a(tVarArr);
    }

    public t(String str, int i16) {
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f422312h.clone();
    }
}
