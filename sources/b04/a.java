package b04;

import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.oj;
import iw1.c0;
import iw1.d0;
import iw1.e0;
import oy1.e;
import rg0.j1;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a */
    public static final a f10577a = new a();

    /* renamed from: b */
    public static boolean f10578b;

    /* renamed from: c */
    public static boolean f10579c;

    public final boolean a() {
        SnsMethodCalculate.markStartTimeMs("enableImproveFeed", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        boolean z16 = false;
        int iR = j1.u().d().r(y2.USERINFO_SNS_FEED_NEW_INT_SYNC, 0);
        if (iR == 1) {
            z16 = true;
        } else if (iR != 2) {
            if (oj.Q() || oj.A()) {
                if (!((e) ((e0) n0.c(e0.class))).Na(c0.clicfg_sns_feed_improve_large_window, true)) {
                    SnsMethodCalculate.markEndTimeMs("enableImproveFeed", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
                    return false;
                }
            }
            boolean zNa = ((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_sns_improve_feed_enable, true);
            SnsMethodCalculate.markEndTimeMs("enableImproveFeed", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
            return zNa;
        }
        SnsMethodCalculate.markEndTimeMs("enableImproveFeed", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        return z16;
    }
}
