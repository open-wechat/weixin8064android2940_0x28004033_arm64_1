package mp3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import lq1.v;
import yy0.i0;

/* loaded from: classes9.dex */
public final class c extends i0 {

    /* renamed from: a */
    public static final c f306146a = new c();

    /* renamed from: b */
    public static long f306147b = 1 * (60 * 1000);

    @Override // yy0.i0
    public String getEventId() {
        return "msg_notify_status_polling";
    }

    @Override // yy0.i0
    public r4 getMmkv() {
        r4 r4VarH = r4.H("settings_notification_report_storage");
        o.f(r4VarH, "getMMKV(...)");
        return r4VarH;
    }

    @Override // yy0.i0
    public int getRouteRule() {
        return 33328;
    }

    @Override // yy0.i0
    public String getTAG() {
        return "MicroMsg.SettingsNotificationReporter";
    }

    @Override // yy0.i0
    public long getTryIntervalTimeMs() {
        return f306147b;
    }

    @Override // yy0.i0
    public void realReport() {
        e eVar = e.f306153a;
        if (!wp3.c.f394256i) {
            m2.j("MicroMsg.SettingsNotificationReporter", "dailyReport isEnableReportSettingsNotification: false", null);
            return;
        }
        Map map = e.f306154b;
        ((LinkedHashMap) map).clear();
        eVar.a();
        m2.j("MicroMsg.SettingsNotificationReporter", "dailyReport reportParams: " + map, null);
        v vVar = (v) n0.c(v.class);
        if (vVar != null) {
            ((kq1.a) vVar).lc("msg_notify_status_polling", map, 33328);
        }
    }

    @Override // yy0.i0
    public void setEventId(String value) {
        o.g(value, "value");
    }

    @Override // yy0.i0
    public void setMmkv(r4 value) {
        o.g(value, "value");
    }

    @Override // yy0.i0
    public void setRouteRule(int i16) {
    }

    @Override // yy0.i0
    public void setTAG(String value) {
        o.g(value, "value");
    }

    @Override // yy0.i0
    public void setTryIntervalTimeMs(long j16) {
        f306147b = j16;
    }
}
