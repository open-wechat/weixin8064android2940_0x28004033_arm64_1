package mp3;

import android.os.Build;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import lq1.v;

/* loaded from: classes9.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f306153a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f306154b = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v18 */
    public final void a() {
        boolean zP = ho.b.p();
        ?? r06 = zP;
        if (Build.VERSION.SDK_INT >= 26) {
            r06 = (zP && ho.b.r()) ? 1 : 0;
        }
        Map map = f306154b;
        map.put("msg_notify_after_status", Integer.valueOf((int) r06));
        map.put("voice_video_after_status", Integer.valueOf(ho.b.q() ? 1 : 0));
        map.put("sys_notify_after_status", Integer.valueOf(ho.b.r() ? 1 : 0));
        wp3.c.f394251d.a();
        map.put("banner_msg_show_after_status", Integer.valueOf(wp3.c.f394252e.f394250d));
        map.put("voice_video_pop_window_after_status", 2);
    }

    public final void b(d type) {
        o.g(type, "type");
        if (!wp3.c.f394256i) {
            m2.j("MicroMsg.SettingsNotificationReporter", "reportNotificationSwitchChange isEnableReportSettingsNotification: false", null);
            return;
        }
        Map map = f306154b;
        ((LinkedHashMap) map).clear();
        a();
        map.put("notify_change_setting", Integer.valueOf(type.f306152d));
        m2.j("MicroMsg.SettingsNotificationReporter", "reportNotificationSwitchChange reportParams: " + map, null);
        v vVar = (v) n0.c(v.class);
        if (vVar != null) {
            ((kq1.a) vVar).lc("push_notify_setting_change", map, 33328);
        }
    }
}
