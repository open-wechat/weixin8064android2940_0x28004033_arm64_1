package g11;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public abstract class d {

    /* renamed from: a */
    public static final Set f235019a;

    static {
        HashSet hashSet = new HashSet();
        f235019a = hashSet;
        hashSet.add(1001);
        hashSet.add(Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.bluetooth.z.CTRL_INDEX));
        hashSet.add(1104);
        hashSet.add(1103);
    }

    public static boolean a() {
        int iN = r4.H("appbrandAd").n("allshowad", -1);
        if (iN >= 0) {
            m2.j("MicroMsg.AppBrandAdABTests[AppBrandSplashAd]", "canAllShowAppBrandAd, command value:%s", Integer.valueOf(iN));
            return iN == 1;
        }
        int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_appbrand_all_show_ad, 0);
        m2.j("MicroMsg.AppBrandAdABTests[AppBrandSplashAd]", "canAllShowAppBrandAd, experiment value:%s", Integer.valueOf(iSa));
        return iSa == 1;
    }

    public static boolean b() {
        int iN = r4.H("appbrandAd").n("showad", -1);
        if (iN >= 0) {
            m2.j("MicroMsg.AppBrandAdABTests[AppBrandSplashAd]", "canShowAppBrandAd, command value:%s", Integer.valueOf(iN));
            return iN == 1;
        }
        int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_appbrand_ad, 0);
        m2.j("MicroMsg.AppBrandAdABTests[AppBrandSplashAd]", "canShowAppBrandAd, experiment value:%s", Integer.valueOf(iSa));
        return iSa == 1;
    }

    public static int c() {
        int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_appbrand_ad_check_block_time, 0);
        m2.j("MicroMsg.AppBrandAdABTests[AppBrandSplashAd]", "getCheckBlockTimeThreshold, timeThreshold:%d", Integer.valueOf(iSa));
        return iSa;
    }

    public static int d() {
        int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_appbrand_ad_hot_start_timeout_interval, 1500);
        m2.j("MicroMsg.AppBrandAdABTests[AppBrandSplashAd]", "getHotStartTimeoutThreshold, timeoutThreshold:%d", Integer.valueOf(iSa));
        return iSa;
    }
}
