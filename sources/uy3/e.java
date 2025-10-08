package uy3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.storage.y2;
import kotlin.jvm.internal.o;
import nt0.w1;
import rg0.j1;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final d f376916a = new d(null);

    /* renamed from: b, reason: collision with root package name */
    public static final e f376917b = new e();

    /* renamed from: c, reason: collision with root package name */
    public static final String f376918c;

    static {
        String strS = w1.s();
        o.f(strS, "getUsernameFromUserInfo(...)");
        f376918c = strS;
    }

    public static final e a() {
        SnsMethodCalculate.markStartTimeMs("getInstance", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindHelper");
        f376916a.a();
        e eVar = f376917b;
        SnsMethodCalculate.markEndTimeMs("getInstance", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindHelper");
        return eVar;
    }

    public final int b() {
        SnsMethodCalculate.markStartTimeMs("getUserShowTipsReminderCont", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindHelper");
        int iR = j1.u().d().r(y2.USERINFO_SNS_TIPS_STOP_MSG_NOTIFY_REMAINDER_SHOW_COUNT_INT, 3);
        SnsMethodCalculate.markEndTimeMs("getUserShowTipsReminderCont", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindHelper");
        return iR;
    }

    public final void c() {
        SnsMethodCalculate.markStartTimeMs("recordUserDidUseStopRemindAfterTips", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindHelper");
        f376916a.a();
        if (f376917b.b() >= 3) {
            SnsMethodCalculate.markEndTimeMs("recordUserDidUseStopRemindAfterTips", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindHelper");
        } else {
            j1.u().d().x(y2.USERINFO_SNS_TIPS_STOP_MSG_NOTIFY_USED_AFTER_BOOLEAN, Boolean.TRUE);
            SnsMethodCalculate.markEndTimeMs("recordUserDidUseStopRemindAfterTips", "com.tencent.mm.plugin.sns.ui.helper.SnsMsgStopRemindHelper");
        }
    }
}
