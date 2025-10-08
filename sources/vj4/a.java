package vj4;

import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.appbrand.jsapi.audio.b3;
import com.tencent.mm.plugin.appbrand.jsapi.lbs.g0;
import com.tencent.mm.plugin.appbrand.jsapi.media.c3;
import com.tencent.mm.plugin.appbrand.jsapi.share.d1;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a */
    public static final Map f383483a;

    /* renamed from: b */
    public static final Map f383484b;

    /* renamed from: c */
    public static final Map f383485c;

    static {
        HashMap map = new HashMap();
        map.put(-1, 5);
        map.put(-2, 6);
        map.put(-3, 7);
        map.put(-4, 8);
        map.put(-5, 9);
        map.put(-6, 10);
        map.put(-7, 11);
        map.put(-8, 12);
        map.put(-9, 13);
        map.put(-10, 14);
        map.put(-11, 15);
        map.put(-12, 16);
        map.put(-13, 17);
        map.put(-14, 18);
        map.put(-15, 19);
        f383483a = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put(0, 0);
        map2.put(1, 1);
        map2.put(2, 2);
        f383484b = Collections.unmodifiableMap(map2);
        HashMap map3 = new HashMap();
        map3.put("imagePreview", 2);
        map3.put(Scopes.PROFILE, 3);
        map3.put("addContact", 4);
        map3.put(d1.NAME, 7);
        map3.put("scanQRCode", 8);
        map3.put("hideOptionMenu", 10);
        map3.put("getBrandWCPayRequest", 11);
        map3.put("editAddress", 12);
        map3.put("getLatestAddress", 13);
        map3.put("jumpWCMall", 14);
        map3.put("geoLocation", 15);
        map3.put("openProductView", 16);
        map3.put("openProductViewWithPid", 16);
        map3.put(g0.NAME, 17);
        map3.put("hideMenuItems", 19);
        map3.put(b3.NAME, 21);
        map3.put(c3.NAME, 22);
        map3.put("scanCover", 23);
        map3.put("openGameWebView", 28);
        f383485c = Collections.unmodifiableMap(map3);
    }

    public static int a(int i16) {
        Integer numValueOf = Integer.valueOf(i16);
        Map map = f383483a;
        Integer num = (Integer) map.get(numValueOf);
        if (num == null) {
            num = (Integer) map.get(-1);
        }
        return num.intValue();
    }

    public static int b(long j16) {
        if (j16 < 0) {
            return -1;
        }
        if (j16 <= 2000) {
            return 1;
        }
        if (j16 <= 6000) {
            return 2;
        }
        if (j16 <= 12000) {
            return 3;
        }
        return j16 <= 60000 ? 4 : 5;
    }

    public static void c(int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1061L, i16, 1L, false);
    }
}
