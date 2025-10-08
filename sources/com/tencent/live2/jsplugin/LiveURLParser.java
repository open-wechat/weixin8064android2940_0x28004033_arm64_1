package com.tencent.live2.jsplugin;

import android.text.TextUtils;
import com.tencent.liteav.base.util.LiteavLog;

/* loaded from: classes11.dex */
public class LiveURLParser {
    private static final String TAG = "LiveURLParser";

    public static String getStreamId(String str) {
        int i16;
        try {
        } catch (Exception unused) {
            LiteavLog.e(TAG, "getStreamId fail, url:".concat(String.valueOf(str)));
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf("/");
        int iIndexOf = str.contains("?") ? str.indexOf("?") : str.length();
        if (iLastIndexOf != -1 && iIndexOf != -1 && iIndexOf > (i16 = iLastIndexOf + 1)) {
            return str.substring(i16, iIndexOf);
        }
        return "";
    }

    public static String getURLParams(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String[] strArrSplit = str.split("\\?");
            if (strArrSplit.length < 2) {
                return "";
            }
            for (String str3 : strArrSplit[1].split("&")) {
                if (str3.indexOf("=") > 0) {
                    String strSubstring = str3.substring(0, str3.indexOf("="));
                    String strSubstring2 = str3.substring(str3.indexOf("=") + 1);
                    if (strSubstring.equalsIgnoreCase(str2)) {
                        return strSubstring2;
                    }
                }
            }
        }
        return "";
    }
}
