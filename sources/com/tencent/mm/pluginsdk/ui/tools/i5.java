package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class i5 {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ i5[] f181264e;

    /* renamed from: d, reason: collision with root package name */
    public final int f181265d;

    static {
        i5[] i5VarArr = {new i5("MENU_ID_SHARE_TO_CHAT", 0, 303), new i5("MENU_ID_FAVORITE", 1, 304), new i5("MENU_ID_OPEN_BY_QB", 2, e81.f.CTRL_INDEX), new i5("MENU_ID_OPEN_ON_PC", 3, 311), new i5("MENU_ID_OPEN_ON_DEVICE", 4, 0, 1, null), new i5("MENU_ID_DEFAULT_APP", 5, 0, 1, null), new i5("MENU_ID_OTHER_APP", 6, 305), new i5("MENU_ID_SPLIT_SCREEN", 7, 0, 1, null), new i5("MENU_ID_FLOATING_WINDOW", 8, ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE), new i5("MENU_ID_CONTENT_FLOAT_BALL", 9, ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE), new i5("MENU_ID_SAVE", 10, ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR), new i5("MENU_ID_QB_SEARCH", 11, ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL), new i5("MENU_ID_MORE_FILE_FUNCTION", 12, 310), new i5("MENU_ID_JUMP_CHAT", 13, 0, 1, null)};
        f181264e = i5VarArr;
        wh5.b.a(i5VarArr);
    }

    public i5(String str, int i16, int i17) {
        this.f181265d = i17;
    }

    public static i5 valueOf(String str) {
        return (i5) Enum.valueOf(i5.class, str);
    }

    public static i5[] values() {
        return (i5[]) f181264e.clone();
    }

    public /* synthetic */ i5(String str, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this(str, i16, (i18 & 1) != 0 ? 0 : i17);
    }
}
