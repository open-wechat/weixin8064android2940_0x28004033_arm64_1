package nv2;

import android.net.Uri;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.autogen.mmdata.rpt.GameWebPageTimeReportStruct;
import com.tencent.mm.plugin.game.commlib.util.i;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import dl.si;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import nv2.e;
import org.json.JSONException;
import org.json.JSONObject;
import wk5.h0;

/* loaded from: classes12.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f314821a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static IListener f314822b;

    /* renamed from: c, reason: collision with root package name */
    public static final IListener f314823c;

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f314824d;

    /* renamed from: e, reason: collision with root package name */
    public static final List f314825e;

    /* renamed from: f, reason: collision with root package name */
    public static long f314826f;

    static {
        final b0 b0Var = b0.f50648d;
        f314823c = new IListener<LiteAppLifeCycleEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.luggage.report.PageTimeReport27743$liteAppDestroyListener$1
            {
                this.__eventId = 1907495603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LiteAppLifeCycleEvent event = (LiteAppLifeCycleEvent) iEvent;
                o.g(event, "event");
                si siVar = event.f51815g;
                if (siVar.f214096a != 3) {
                    return false;
                }
                Long l16 = siVar.f214099d;
                long j16 = e.f314826f;
                if (l16 == null || l16.longValue() != j16) {
                    return false;
                }
                IListener iListener = e.f314822b;
                if (iListener != null) {
                    iListener.dead();
                }
                ((LinkedList) e.f314825e).clear();
                dead();
                return false;
            }
        };
        f314824d = new HashMap();
        f314825e = new LinkedList();
    }

    public static final void b(int i16, String str, long j16) {
        Long lH;
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.GamePageTimeReport", "gamelog.report, 27743 ,  error url isNullOrEmpty", null);
            return;
        }
        String queryParameter = Uri.parse(str).getQueryParameter(TPDownloadProxyEnum.USER_SSID);
        long jLongValue = (queryParameter == null || (lH = h0.h(queryParameter)) == null) ? 0L : lH.longValue();
        String str2 = (String) f314824d.get(str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("a8keyScene", j16);
            if (!(str2 == null || str2.length() == 0)) {
                jSONObject.put("ext", str2);
            }
        } catch (JSONException unused) {
        }
        f314821a.a(i16, 0L, jLongValue, str, xd0.a.d(jSONObject.toString()));
    }

    public final void a(int i16, long j16, long j17, String str, String str2) {
        String string = i.b().getString("session_id", "");
        long jCurrentTimeMillis = System.currentTimeMillis();
        GameWebPageTimeReportStruct gameWebPageTimeReportStruct = new GameWebPageTimeReportStruct();
        gameWebPageTimeReportStruct.f55519d = i16;
        gameWebPageTimeReportStruct.f55520e = j16;
        gameWebPageTimeReportStruct.f55521f = gameWebPageTimeReportStruct.b("session_id", string, true);
        gameWebPageTimeReportStruct.f55522g = j17;
        gameWebPageTimeReportStruct.f55524i = jCurrentTimeMillis;
        gameWebPageTimeReportStruct.f55525j = gameWebPageTimeReportStruct.b("URL", str, true);
        gameWebPageTimeReportStruct.f55526k = gameWebPageTimeReportStruct.b("extern_info", str2, true);
        gameWebPageTimeReportStruct.k();
        m2.j("MicroMsg.GamePageTimeReport", "gamelog.report, null, report, scene:%d, stayTimeSec:%d, sessionId:%s, ssid:%s, client_timestamp:%d, url:%s, extInfo:%s", Long.valueOf(j16), Integer.valueOf(i16), string, Long.valueOf(j17), Long.valueOf(jCurrentTimeMillis), str, str2);
    }
}
