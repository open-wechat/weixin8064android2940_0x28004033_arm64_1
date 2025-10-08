package tx;

import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f367896d;

    static {
        a[] aVarArr = {new a("GiveGift_chooseProduct", 0, 1L), new a("GiveGift_changeProduct", 1, 2L), new a("GiveGift_changeProductCount", 2, 3L), new a("GiveGift_changeSku", 3, 4L), new a("GiveGift_showPriceDetail", 4, 5L), new a("GiveGift_submitPresentOrder", 5, 6L), new a("GiveGift_preloadChooseProduct", 6, 7L)};
        f367896d = aVarArr;
        b.a(aVarArr);
    }

    public a(String str, int i16, long j16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f367896d.clone();
    }
}
