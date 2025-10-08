package com.tencent.mapsdk.internal;

import android.content.Context;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class mx extends mv {

    /* renamed from: b, reason: collision with root package name */
    private static final String f31902b = "Tencent_MapSDK_SUB_CONFIG";

    /* renamed from: c, reason: collision with root package name */
    private static Map<String, mv> f31903c = new HashMap();

    private mx(Context context, String str) {
        this.f31896a = context.getSharedPreferences("Tencent_MapSDK_SUB_CONFIG_".concat(String.valueOf(str)), 0);
    }

    public static mv a(Context context, String str) {
        if (hr.a(str)) {
            return my.a(context);
        }
        if (f31903c.get(str) == null) {
            synchronized (mx.class) {
                if (f31903c.get(str) == null) {
                    mx mxVar = new mx(context, str);
                    f31903c.put(str, mxVar);
                    return mxVar;
                }
            }
        }
        return f31903c.get(str);
    }

    private static boolean b(Context context, String str) {
        if (hr.a(str)) {
            return false;
        }
        try {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(context.getFilesDir().getParent());
            String str2 = File.separator;
            sb6.append(str2);
            sb6.append("shared_prefs");
            sb6.append(str2);
            sb6.append("Tencent_MapSDK_SUB_CONFIG_");
            sb6.append(str);
            File file = new File(sb6.toString());
            if (file.exists()) {
                return file.delete();
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static void b() {
        Map<String, mv> map = f31903c;
        if (map != null) {
            map.clear();
        }
    }

    public static void a(Context context) {
        try {
            File[] fileArrListFiles = new File(context.getFilesDir().getParent() + File.separator + "shared_prefs").listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                if (file.getName().startsWith(f31902b)) {
                    file.delete();
                }
            }
        } catch (Exception unused) {
        }
    }
}
