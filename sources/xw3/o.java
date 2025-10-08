package xw3;

import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import iw1.d0;
import iw1.e0;
import rg0.j1;

/* loaded from: classes4.dex */
public final class o {

    /* renamed from: a */
    public static final o f428008a = new o();

    /* renamed from: b */
    public static int f428009b = 1;

    /* renamed from: c */
    public static long f428010c;

    public final boolean a() {
        SnsMethodCalculate.markStartTimeMs("getOptionEnable", "com.tencent.mm.plugin.sns.model.config.SnsVideoOptionConfig");
        boolean zB = b();
        int iC = c();
        m2.j("MicroMsg.SnsVideoOptionConfig", "getOptionEnable >> " + f428009b + ", " + iC, null);
        boolean z16 = zB && iC != 0;
        SnsMethodCalculate.markEndTimeMs("getOptionEnable", "com.tencent.mm.plugin.sns.model.config.SnsVideoOptionConfig");
        return z16;
    }

    public final boolean b() {
        SnsMethodCalculate.markStartTimeMs("getServerOptionEnable", "com.tencent.mm.plugin.sns.model.config.SnsVideoOptionConfig");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f428010c >= 60000) {
            m2.j("MicroMsg.SnsVideoOptionConfig", "getOptionEnable is time to update", null);
            f428010c = jCurrentTimeMillis;
            f428009b = j1.u().d().r(y2.USERINFO_SNS_BIT_RATE_MODE_INT, 1);
        }
        m2.j("MicroMsg.SnsVideoOptionConfig", "getServerOptionEnable >> " + f428009b, null);
        boolean z16 = f428009b == 1;
        SnsMethodCalculate.markEndTimeMs("getServerOptionEnable", "com.tencent.mm.plugin.sns.model.config.SnsVideoOptionConfig");
        return z16;
    }

    public final int c() {
        SnsMethodCalculate.markStartTimeMs("getVideoOptionConfig", "com.tencent.mm.plugin.sns.model.config.SnsVideoOptionConfig");
        SnsMethodCalculate.markStartTimeMs("getVideoOptionLocalConfig", "com.tencent.mm.plugin.sns.model.config.SnsVideoOptionConfig");
        int iR = j1.u().d().r(y2.USERINFO_SNS_VDIEO_DOWNLOAD_INT_SYNC, 0);
        m2.j("MicroMsg.SnsVideoOptionConfig", "getVideoOptionLocalConfig >> " + iR, null);
        SnsMethodCalculate.markEndTimeMs("getVideoOptionLocalConfig", "com.tencent.mm.plugin.sns.model.config.SnsVideoOptionConfig");
        if (iR != 0) {
            SnsMethodCalculate.markEndTimeMs("getVideoOptionConfig", "com.tencent.mm.plugin.sns.model.config.SnsVideoOptionConfig");
            return iR;
        }
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_sns_switch_video_enable_v2, 1);
        m2.j("MicroMsg.SnsVideoOptionConfig", "getVideoOptionConfig >> " + iSa, null);
        SnsMethodCalculate.markEndTimeMs("getVideoOptionConfig", "com.tencent.mm.plugin.sns.model.config.SnsVideoOptionConfig");
        return iSa;
    }

    public final boolean d() {
        SnsMethodCalculate.markStartTimeMs("getWsExptConfig", "com.tencent.mm.plugin.sns.model.config.SnsVideoOptionConfig");
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_ws_small_win_video_enable_v2, true);
        m2.j("MicroMsg.SnsVideoOptionConfig", "getWsExptConfig >> " + zNa, null);
        SnsMethodCalculate.markEndTimeMs("getWsExptConfig", "com.tencent.mm.plugin.sns.model.config.SnsVideoOptionConfig");
        return zNa;
    }
}
