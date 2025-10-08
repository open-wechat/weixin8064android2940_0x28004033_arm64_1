package fz3;

import br.q;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.repairer.config.livephoto.RCSnsPublishLivePhoto;
import com.tencent.mm.repairer.config.livephoto.RCSnsSupportCheckSysLivePhoto;
import com.tencent.mm.repairer.config.livephoto.RCSnsSupportSaveLivePhoto;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import vj.u7;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a */
    public static final e f234392a = new e();

    /* renamed from: b */
    public static final r4 f234393b = r4.G();

    /* renamed from: c */
    public static int f234394c;

    /* renamed from: d */
    public static boolean f234395d;

    /* renamed from: e */
    public static boolean f234396e;

    /* renamed from: f */
    public static boolean f234397f;

    /* renamed from: g */
    public static boolean f234398g;

    /* renamed from: h */
    public static boolean f234399h;

    /* renamed from: i */
    public static long f234400i;

    public final boolean a() {
        SnsMethodCalculate.markStartTimeMs("enablePublishLivePhoto", "com.tencent.mm.plugin.sns.ui.improve.config.SnsLivePhotoConfig");
        SnsMethodCalculate.markStartTimeMs("checkUpdateConfig", "com.tencent.mm.plugin.sns.ui.improve.config.SnsLivePhotoConfig");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f234400i >= 600000) {
            m2.j("MicroMsg.SnsLivePhotoConfig", "checkUpdateConfig is time to update", null);
            f234400i = jCurrentTimeMillis;
            f234394c = f234393b.n("SnsLivePhoto.ServerPublishConfig", 0);
            f234395d = qy1.d.g().c(new RCSnsPublishLivePhoto()) == 1;
            f234398g = qy1.d.g().c(new RCSnsSupportSaveLivePhoto()) == 1;
            boolean z16 = qy1.d.g().c(new RCSnsSupportCheckSysLivePhoto()) == 1;
            f234396e = z16;
            if (z16 && !f234399h) {
                SnsMethodCalculate.markStartTimeMs("canPublishByConfig", "com.tencent.mm.plugin.sns.ui.improve.config.SnsLivePhotoConfig");
                boolean z17 = f234394c == 0 && f234395d;
                SnsMethodCalculate.markEndTimeMs("canPublishByConfig", "com.tencent.mm.plugin.sns.ui.improve.config.SnsLivePhotoConfig");
                if (z17) {
                    f234399h = true;
                    ((q) ((u7) n0.c(u7.class))).getClass();
                    f234397f = oo.b.f321165e;
                }
            }
            m2.j("MicroMsg.SnsLivePhotoConfig", "checkUpdateConfig >> snsLivePhotoPublishServerClose: " + f234394c + "  snsLivePhotoPublishExptConfig: " + f234395d + " snsLivePhotoCanSaveLivePhoto: " + f234398g + " snsLivePhotoCheckSysConfigExptConfig: " + f234396e + " snsLivePhotoOsSupportLivePhoto: " + f234397f + ' ', null);
        }
        SnsMethodCalculate.markEndTimeMs("checkUpdateConfig", "com.tencent.mm.plugin.sns.ui.improve.config.SnsLivePhotoConfig");
        SnsMethodCalculate.markStartTimeMs("canPublishByConfig", "com.tencent.mm.plugin.sns.ui.improve.config.SnsLivePhotoConfig");
        boolean z18 = f234394c == 0 && f234395d;
        SnsMethodCalculate.markEndTimeMs("canPublishByConfig", "com.tencent.mm.plugin.sns.ui.improve.config.SnsLivePhotoConfig");
        boolean z19 = z18 && f234397f;
        SnsMethodCalculate.markEndTimeMs("enablePublishLivePhoto", "com.tencent.mm.plugin.sns.ui.improve.config.SnsLivePhotoConfig");
        return z19;
    }

    public final void b(int i16) {
        SnsMethodCalculate.markStartTimeMs("updateServerPublishConfig", "com.tencent.mm.plugin.sns.ui.improve.config.SnsLivePhotoConfig");
        m2.j("MicroMsg.SnsLivePhotoConfig", "updateServerPublishConfig " + i16, null);
        f234394c = i16;
        f234393b.x("SnsLivePhoto.ServerPublishConfig", i16);
        SnsMethodCalculate.markEndTimeMs("updateServerPublishConfig", "com.tencent.mm.plugin.sns.ui.improve.config.SnsLivePhotoConfig");
    }
}
