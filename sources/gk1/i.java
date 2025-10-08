package gk1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ i[] f247865d;

    static {
        i[] iVarArr = {new i("CELL_NAME_MY_SUBSCRIBE", 0, 1), new i("CELL_NAME_LAST_READING", 1, 2), new i("CELL_NAME_MY_FAVORITES", 2, 3), new i("CELL_NAME_REWARD", 3, 4), new i("CELL_NAME_PAY_SUBSCRIBE", 4, 5), new i("CELL_NAME_NOTIFICATION", 5, 6), new i("CELL_NAME_MY_SETTING", 6, 7), new i("CELL_NAME_MY_UNDERLINE", 7, 8), new i("CELL_NAME_BRAND_MY_FOLLOWING", 8, 9), new i("CELL_NAME_BRAND_NOTIFICATION", 9, 10), new i("CELL_NAME_BRAND_SETTING", 10, 11)};
        f247865d = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16, int i17) {
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f247865d.clone();
    }
}
