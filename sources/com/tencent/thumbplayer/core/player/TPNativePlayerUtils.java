package com.tencent.thumbplayer.core.player;

import android.view.Surface;
import java.util.Map;

/* loaded from: classes11.dex */
public class TPNativePlayerUtils {
    public static boolean isTPNativePlayerSurface(Surface surface) {
        return surface instanceof TPNativePlayerSurface;
    }

    public static String[] tpMapStringToStringArray(Map<String, String> map) {
        int i16 = 0;
        if (map == null || map.isEmpty()) {
            return new String[0];
        }
        String[] strArr = new String[map.size() * 2];
        for (String str : map.keySet()) {
            int i17 = i16 * 2;
            strArr[i17] = str;
            strArr[i17 + 1] = map.get(str);
            i16++;
        }
        return strArr;
    }
}
