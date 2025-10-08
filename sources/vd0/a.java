package vd0;

import android.content.Context;
import com.tencent.mm.game.report.l;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class a {
    public static String a(int i16, Map map) {
        if (map == null) {
            map = new HashMap();
        }
        switch (i16) {
            case 2:
                map.put(TPDownloadProxyEnum.USER_SSID, 10);
                break;
            case 3:
                map.put(TPDownloadProxyEnum.USER_SSID, 9);
                break;
            case 4:
                map.put(TPDownloadProxyEnum.USER_SSID, 11);
                break;
            case 5:
                map.put(TPDownloadProxyEnum.USER_SSID, 8);
                break;
            case 6:
                map.put(TPDownloadProxyEnum.USER_SSID, 12);
                break;
            case 7:
                map.put(TPDownloadProxyEnum.USER_SSID, 13);
                break;
        }
        return xd0.a.c(map);
    }

    public static void b(Context context, int i16, int i17, int i18, int i19, int i26, String str) {
        l.c(context, i16, i17, i18, i19, i26, str);
    }
}
