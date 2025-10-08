package com.tencent.map.geolocation.sapp;

/* loaded from: classes11.dex */
public class TencentLocationManagerOptions {
    private static String mKey = "";
    private static boolean sLoadLibrary = true;

    public static String getKey() {
        return mKey;
    }

    public static boolean isLoadLibraryEnabled() {
        return sLoadLibrary;
    }

    public static boolean setKey(String str) {
        if (str == null || str.equals("")) {
            return false;
        }
        mKey = str;
        return true;
    }

    public static void setLoadLibraryEnabled(boolean z16) {
        sLoadLibrary = z16;
    }
}
