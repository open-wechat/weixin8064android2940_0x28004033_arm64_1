package com.tencent.tencentmap.mapsdk.maps;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.hm;
import com.tencent.mapsdk.internal.hs;
import com.tencent.tencentmap.mapsdk.maps.exception.InvalidLibraryExceptions;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public final class TencentMapInitializer {
    private static final Map<String, String> EXTRA_MAP = new ConcurrentHashMap();
    public static final String KEY_AGREE_PRIVACY = "privacy";

    public enum LibraryName {
        TENCENT_MAP_ENGINE(hm.b.MAP_ENGINE),
        TENCENT_MAP_VISUALIZATION(hm.b.MAP_VIS);

        final hm.b lib;

        LibraryName(hm.b bVar) {
            this.lib = bVar;
        }
    }

    public static synchronized void addExtra(String str, String str2) {
        if (KEY_AGREE_PRIVACY.equals(str) && !TextUtils.isEmpty(str2)) {
            EXTRA_MAP.put(KEY_AGREE_PRIVACY, str2);
        } else if (isAgreePrivacy()) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                EXTRA_MAP.put(str, str2);
                hs.a(str, str2);
            }
        }
    }

    public static synchronized boolean getAgreePrivacy() {
        boolean zIsAgreePrivacy;
        zIsAgreePrivacy = isAgreePrivacy();
        if (!zIsAgreePrivacy) {
            LogUtil.d("\u8bf7\u8bbe\u7f6e\u540c\u610f\u9690\u79c1\u534f\u8bae, \u9700\u8981\u5728\u521d\u59cb\u5316\u5730\u56fe\u4e4b\u524d\u5b8c\u6210");
        }
        return zIsAgreePrivacy;
    }

    public static synchronized String getDuid(Context context) {
        if (!isAgreePrivacy()) {
            return "undefined";
        }
        return hs.g(context);
    }

    public static synchronized String getExtra(String str) {
        if (isAgreePrivacy() && !TextUtils.isEmpty(str)) {
            return EXTRA_MAP.get(str);
        }
        return null;
    }

    public static synchronized String getSuid(Context context) {
        if (!isAgreePrivacy()) {
            return "undefined";
        }
        return hs.f(context);
    }

    private static boolean isAgreePrivacy() {
        return Boolean.parseBoolean(EXTRA_MAP.get(KEY_AGREE_PRIVACY));
    }

    public static boolean isPreLoadLibrarySuccess(LibraryName libraryName) {
        hm.a aVar = hm.a().f31218a.get(libraryName.lib);
        return aVar != null && aVar.f31224f == hm.c.SUCCESS;
    }

    public static void preLoadLibrary(LibraryName libraryName, String str) throws InvalidLibraryExceptions {
        hm.a().a(libraryName.lib, str, "", "");
    }

    public static synchronized void setAgreePrivacy(boolean z16) {
        EXTRA_MAP.put(KEY_AGREE_PRIVACY, String.valueOf(z16));
    }

    public static void preLoadLibrary(LibraryName libraryName, String str, String str2, String str3) throws InvalidLibraryExceptions {
        hm.a().a(libraryName.lib, str, str2, str3);
    }

    public static void preLoadLibrary(Map<LibraryName, String> map) throws InvalidLibraryExceptions {
        for (LibraryName libraryName : map.keySet()) {
            preLoadLibrary(libraryName, map.get(libraryName));
        }
    }
}
