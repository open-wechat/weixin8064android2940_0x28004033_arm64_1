package nm4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ k[] f312781d;

    static {
        k[] kVarArr = {new k("JSAPI_GET_FRAMESET_OFFSET_INFO", 0, "getFrameSetOffsetInfo"), new k("JSAPI_SHOW_MESSAGE_POPUP_MENU", 1, "showMessagePopupMenu")};
        f312781d = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16, String str2) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f312781d.clone();
    }
}
