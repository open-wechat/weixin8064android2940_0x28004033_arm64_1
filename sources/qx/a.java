package qx;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f340781d;

    static {
        a[] aVarArr = {new a("UN_KNOW", 0), new a("SHOP_CARD_TYPE", 1), new a("PRODUCT_CARD_TYPE", 2), new a("SHOP_WINDOW_TYPE", 3), new a("BULK_BUY_CARD_TYPE", 4)};
        f340781d = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f340781d.clone();
    }
}
