package rp3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f347691d;

    static {
        a[] aVarArr = {new a("MENU_ID_SHARE_TO_CHAT", 0), new a("MENU_ID_SHARE_TO_SNS", 1), new a("MENU_ID_FAVORITE", 2), new a("MENU_ID_SHARE_TO_QQ", 3), new a("MENU_ID_SHARE_TO_QZONE", 4), new a("MENU_ID_SAVE_IMG", 5), new a("MENU_ID_EDIT", 6), new a("MENU_ID_RESET_QR", 7)};
        f347691d = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f347691d.clone();
    }
}
