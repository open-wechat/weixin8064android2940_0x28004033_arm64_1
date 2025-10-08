package s25;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ i[] f351526d;

    static {
        i[] iVarArr = {new i("NONE", 0), new i("CREATE_CHATROOM_EXISTING_CHATROOM", 1), new i("CREATE_CHATROOM_DUP_GROUP", 2), new i("CREATE_CHATROOM_MORE", 3), new i("CREATE_CHATROOM_SELECT_CONTACT", 4), new i("RECOMMEND_CHATROOM", 5), new i("RECOMMEND_CONTACT", 6), new i("QUOTE_FROM", 7), new i("MOST_RECENT_AT", 8), new i("CHATROOM_OWNER", 9), new i("CHATROOM_MANAGER", 10), new i("SEARCH", 11), new i("SEARCH_MORE", 12), new i("FAV", 13), new i("NORMAL", 14), new i("FOLD_BUTTON_ITEM", 15), new i("RECENT_FORWARD", 16)};
        f351526d = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16) {
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f351526d.clone();
    }
}
