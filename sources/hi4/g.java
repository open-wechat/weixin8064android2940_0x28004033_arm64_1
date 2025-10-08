package hi4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ g[] f262029d;

    static {
        g[] gVarArr = {new g("HISTORY_DELETE", 0, "5"), new g("HISTORY_CLEAR", 1, "6"), new g("HISTORY_EXPAND", 2, "8"), new g("HISTORY_SHRINK", 3, "7"), new g("SETTING_BUTTON", 4, "1001"), new g("HISTORY_SETTING_ON", 5, "1004"), new g("HISTORY_SETTING_OFF", 6, "1005"), new g("VERTICAL_SEARCH_SETTING_ON", 7, "1006"), new g("VERTICAL_SEARCH_SETTING_OFF", 8, "1007"), new g("HOT_SEARCH_SETTING_ON", 9, "1205"), new g("HOT_SEARCH_SETTING_OFF", 10, "1206")};
        f262029d = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16, String str2) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f262029d.clone();
    }
}
