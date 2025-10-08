package oz3;

import android.content.Context;
import android.content.Intent;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.autogen.events.SnsJumpProfileEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDetailUIV3;
import com.tencent.mm.sdk.platformtools.m2;
import dl.aw;
import java.util.HashMap;
import java.util.HashSet;
import pw3.x0;

/* loaded from: classes4.dex */
public final class b0 {

    /* renamed from: a */
    public static final b0 f323496a = new b0();

    /* renamed from: b */
    public static v f323497b;

    /* renamed from: c */
    public static v f323498c;

    /* renamed from: d */
    public static v f323499d;

    /* renamed from: e */
    public static final HashSet f323500e;

    /* renamed from: f */
    public static String f323501f;

    /* renamed from: g */
    public static long f323502g;

    /* renamed from: h */
    public static long f323503h;

    /* renamed from: i */
    public static long f323504i;

    static {
        AppUIForegroundOwner.INSTANCE.addLifecycleCallback(new a0());
        f323500e = new HashSet();
        f323501f = "";
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("markFeedBrowseEnd", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        if (f323501f.length() == 0) {
            SnsMethodCalculate.markEndTimeMs("markFeedBrowseEnd", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
            return;
        }
        v vVar = f323499d;
        if (vVar != null) {
            SnsMethodCalculate.markStartTimeMs("getFeedBrowseTimeMsMap", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
            SnsMethodCalculate.markEndTimeMs("getFeedBrowseTimeMsMap", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
            HashMap map = vVar.f323537g;
            if (map != null) {
                String str = f323501f;
                Long l16 = (Long) map.get(str);
                if (l16 == null) {
                    l16 = 0L;
                }
                map.put(str, Long.valueOf(l16.longValue() + ((System.currentTimeMillis() - f323502g) - f323504i)));
                f323501f = "";
                f323504i = 0L;
                SnsMethodCalculate.markEndTimeMs("markFeedBrowseEnd", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
                return;
            }
        }
        SnsMethodCalculate.markEndTimeMs("markFeedBrowseEnd", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
    }

    public final void b(String feedId) {
        SnsMethodCalculate.markStartTimeMs("markFeedBrowseStart", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        kotlin.jvm.internal.o.g(feedId, "feedId");
        f323501f = feedId;
        f323502g = System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("markFeedBrowseStart", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
    }

    public final void c(String feedId, int i16) {
        SnsMethodCalculate.markStartTimeMs("markFeedClickTrace", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        kotlin.jvm.internal.o.g(feedId, "feedId");
        v vVar = f323499d;
        if (vVar != null) {
            SnsMethodCalculate.markStartTimeMs("getFeedClickList", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
            SnsMethodCalculate.markEndTimeMs("getFeedClickList", "com.tencent.mm.plugin.sns.ui.improve.report.Report16242Data");
            HashMap map = vVar.f323536f;
            if (map != null) {
                if (!map.containsKey(feedId)) {
                    map.put(feedId, String.valueOf(i16));
                    SnsMethodCalculate.markEndTimeMs("markFeedClickTrace", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
                    return;
                }
                StringBuilder sb6 = new StringBuilder();
                String str = (String) map.get(feedId);
                if (str == null) {
                    str = "";
                }
                sb6.append(str);
                sb6.append('_');
                sb6.append(i16);
                map.put(feedId, sb6.toString());
                SnsMethodCalculate.markEndTimeMs("markFeedClickTrace", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
                return;
            }
        }
        SnsMethodCalculate.markEndTimeMs("markFeedClickTrace", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
    }

    public final void d(String str) {
        SnsMethodCalculate.markStartTimeMs("markWsSnsId", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("markWsSnsId", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        } else {
            f323500e.add(str);
            SnsMethodCalculate.markEndTimeMs("markWsSnsId", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        }
    }

    public final void e(Intent intent, SnsJumpProfileEvent event) {
        SnsMethodCalculate.markStartTimeMs("packageSnsJump33050", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(event, "event");
        aw awVar = event.f52160g;
        intent.putExtra("contact_sns_page", awVar.f212343b);
        intent.putExtra("contact_sns_feed_type", awVar.f212345d);
        intent.putExtra("contact_sns_feed_id", awVar.f212346e);
        intent.putExtra("contact_sns_is_ws", awVar.f212344c);
        intent.putExtra("contact_sns_publish_user", awVar.f212347f);
        m2.j("MicroMsg.SnsReportUtil", "page:" + awVar.f212343b + " style:" + awVar.f212345d + " id:" + awVar.f212346e + " ws:" + awVar.f212344c, null);
        SnsMethodCalculate.markEndTimeMs("packageSnsJump33050", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
    }

    public final void f(Intent intent, SnsInfo info, Context context) {
        SnsMethodCalculate.markStartTimeMs("packageSnsJump33050", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(context, "context");
        if (context instanceof ImproveSnsTimelineUI) {
            intent.putExtra("contact_sns_page", 1);
        } else if ((context instanceof SnsWsFoldDetailUI) || (context instanceof SnsWsFoldDetailUIV3)) {
            intent.putExtra("contact_sns_page", 2);
        }
        intent.putExtra("contact_sns_feed_type", info.getTimeLine().ContentObj.f408747e);
        intent.putExtra("contact_sns_feed_id", x0.t0(info.field_snsId));
        intent.putExtra("contact_sns_is_ws", info.isWsFold());
        intent.putExtra("contact_sns_publish_user", info.getUserName());
        SnsMethodCalculate.markEndTimeMs("packageSnsJump33050", "com.tencent.mm.plugin.sns.ui.improve.report.SnsReportUtil");
    }
}
