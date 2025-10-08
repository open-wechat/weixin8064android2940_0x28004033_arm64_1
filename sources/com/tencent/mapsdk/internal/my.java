package com.tencent.mapsdk.internal;

import android.content.Context;

/* loaded from: classes11.dex */
public class my extends mv {

    /* renamed from: b, reason: collision with root package name */
    private static volatile my f31904b = null;

    /* renamed from: c, reason: collision with root package name */
    private static final String f31905c = "com.tencent.tencentmap.mapsdk.maps.offlinemap";

    private my(Context context) {
        if (context == null) {
            return;
        }
        this.f31896a = context.getSharedPreferences(f31905c, 0);
        if (f31904b != null) {
            a(new String[]{"taiwanClearCacheVersion", "taiwanStyle", "taiwanVersion", "mapPoiIcon", "worldTileCount", "rttConfigVersion", "rttConfigMd5", "closeRoadSytleNomalModeVersion", "closeRoadSytleNomalModeMd5", "closeRoadStyleTrafficModeVersion", "closeRoadStyleTrafficModeMd5", "offlineCityListVersion", "offlineCityListMd5"});
            String strA = a(er.f30824e);
            if (strA == null || hn.b("4.1.0", strA) <= 0) {
                return;
            }
            a();
        }
    }

    public static my a(Context context) {
        if (f31904b == null) {
            synchronized (my.class) {
                if (f31904b == null) {
                    f31904b = new my(context);
                }
            }
        }
        return f31904b;
    }

    private void b() {
        if (f31904b == null) {
            return;
        }
        a(new String[]{"taiwanClearCacheVersion", "taiwanStyle", "taiwanVersion", "mapPoiIcon", "worldTileCount", "rttConfigVersion", "rttConfigMd5", "closeRoadSytleNomalModeVersion", "closeRoadSytleNomalModeMd5", "closeRoadStyleTrafficModeVersion", "closeRoadStyleTrafficModeMd5", "offlineCityListVersion", "offlineCityListMd5"});
        String strA = a(er.f30824e);
        if (strA != null && hn.b("4.1.0", strA) > 0) {
            a();
        }
    }
}
