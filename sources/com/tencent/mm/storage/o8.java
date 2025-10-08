package com.tencent.mm.storage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class o8 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ o8[] f183670d;

    static {
        o8[] o8VarArr = {new o8("SESSION_BOX_TYPE_OTHER", 0, 0), new o8("SESSION_BOX_TYPE_FILE_HELPER", 1, 1), new o8("SESSION_BOX_TYPE_BRAND_SESSION_HOLDER", 2, 2), new o8("SESSION_BOX_TYPE_NOTIFICATION_MESSAGES", 3, 3), new o8("SESSION_BOX_TYPE_IWATCH_HOLDER", 4, 4), new o8("SESSION_BOX_TYPE_WXMAC_HELPER", 5, 5), new o8("SESSION_BOX_TYPE_BRAND_SESSION_HOLDER_WEAPP", 6, 6), new o8("SESSION_BOX_TYPE_FAV_WEAPP_MESSAGES", 7, 7), new o8("SESSION_BOX_TYPE_OPEN_CUSTOMER_SERVICE_MSG", 8, 8), new o8("SESSION_BOX_TYPE_CHATROOM", 9, 9), new o8("SESSION_BOX_TYPE_WXGAME", 10, 10), new o8("SESSION_BOX_TYPE_SERVICE_ACCOUNT_BOX", 11, 11), new o8("SESSION_BOX_TYPE_SINGLE_CHAT", 12, 101), new o8("SESSION_BOX_TYPE_GROUP_CHAT", 13, 102), new o8("SESSION_BOX_TYPE_SERVICE_ACCOUNT", 14, 103)};
        f183670d = o8VarArr;
        wh5.b.a(o8VarArr);
    }

    public o8(String str, int i16, int i17) {
    }

    public static o8 valueOf(String str) {
        return (o8) Enum.valueOf(o8.class, str);
    }

    public static o8[] values() {
        return (o8[]) f183670d.clone();
    }
}
