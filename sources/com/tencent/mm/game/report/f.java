package com.tencent.mm.game.report;

import com.tencent.mm.autogen.events.GetCurrentChannelEvent;
import com.tencent.mm.autogen.mmdata.rpt.GameChatRoomReportStruct;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLEncoder;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class f {
    public f(kotlin.jvm.internal.i iVar) {
    }

    public static /* synthetic */ void i(f fVar, long j16, long j17, long j18, long j19, long j26, long j27, String str, long j28, String str2, String str3, int i16, int i17, Object obj) throws JSONException {
        fVar.f(j16, j17, j18, j19, j26, j27, str, j28, str2, str3, (i17 & 1024) != 0 ? -1 : i16);
    }

    public static /* synthetic */ void j(f fVar, long j16, long j17, long j18, long j19, long j26, String str, long j27, int i16, String str2, int i17, Object obj) {
        fVar.h(j16, j17, j18, j19, j26, str, j27, i16, (i17 & 256) != 0 ? "{}" : str2);
    }

    public final GameChatRoomReportStruct a(long j16, long j17, long j18, long j19, long j26, long j27, long j28) {
        GameChatRoomReportStruct gameChatRoomReportStruct = new GameChatRoomReportStruct();
        gameChatRoomReportStruct.f55485d = j16;
        gameChatRoomReportStruct.f55486e = j17;
        gameChatRoomReportStruct.f55487f = j18;
        gameChatRoomReportStruct.f55488g = j19;
        gameChatRoomReportStruct.f55489h = j26;
        gameChatRoomReportStruct.f55490i = j27;
        gameChatRoomReportStruct.f55491j = j28;
        gameChatRoomReportStruct.f55500s = x8.U(g.f64200d, 0L);
        gameChatRoomReportStruct.f55502u = gameChatRoomReportStruct.b("session_id", com.tencent.mm.plugin.game.commlib.util.i.b().getString("session_id"), true);
        gameChatRoomReportStruct.f55503v = System.currentTimeMillis();
        return gameChatRoomReportStruct;
    }

    public final void b(long j16, long j17, long j18, long j19) throws JSONException {
        i(this, 1305L, j16, j17, 0L, j18, j19, g.f64199c, 0L, "", "", 0, 1024, null);
    }

    public final void c(long j16, long j17, long j18, long j19, String title) throws JSONException {
        o.g(title, "title");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, title);
        String string = jSONObject.toString();
        o.f(string, "toString(...)");
        i(this, 1324L, j16, j17, 0L, j18, j19, g.f64199c, 0L, "", string, 0, 1024, null);
    }

    public final void d(long j16, long j17, long j18) {
        GameChatRoomReportStruct gameChatRoomReportStructA = a(13L, j16, 0L, 1L, 0L, j17, j18);
        gameChatRoomReportStructA.p(g.f64198b);
        gameChatRoomReportStructA.q(g.f64199c);
        gameChatRoomReportStructA.k();
    }

    public final void e(long j16, long j17, long j18, long j19, String str) {
        GameChatRoomReportStruct gameChatRoomReportStructA = a(13L, 1308L, j16, j17, 0L, j18, j19);
        gameChatRoomReportStructA.q(g.f64199c);
        gameChatRoomReportStructA.p(g.f64198b);
        gameChatRoomReportStructA.f55497p = gameChatRoomReportStructA.b("Username", str, true);
        gameChatRoomReportStructA.f55499r = gameChatRoomReportStructA.b("ExternInfo", gameChatRoomReportStructA.f55499r, true);
        gameChatRoomReportStructA.k();
    }

    public final void f(long j16, long j17, long j18, long j19, long j26, long j27, String str, long j28, String str2, String str3, int i16) throws JSONException {
        String string = str3;
        GameChatRoomReportStruct gameChatRoomReportStructA = a(13L, j16, j17, j18, j19, j26, j27);
        gameChatRoomReportStructA.q(str);
        gameChatRoomReportStructA.p(g.f64198b);
        gameChatRoomReportStructA.f55494m = j28;
        gameChatRoomReportStructA.f55497p = gameChatRoomReportStructA.b("Username", str2, true);
        String str4 = g.f64201e;
        if (!(str4 == null || str4.length() == 0)) {
            if (string == null || str3.length() == 0) {
                string = g.f64201e;
            } else {
                try {
                    JSONObject[] jSONObjectArr = {new JSONObject(string), new JSONObject(g.f64201e)};
                    JSONObject jSONObject = new JSONObject();
                    for (int i17 = 0; i17 < 2; i17++) {
                        JSONObject jSONObject2 = jSONObjectArr[i17];
                        Iterator<String> itKeys = jSONObject2.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject.put(next, jSONObject2.get(next));
                        }
                    }
                    string = jSONObject.toString();
                } catch (JSONException unused) {
                }
            }
        }
        gameChatRoomReportStructA.f55499r = gameChatRoomReportStructA.b("ExternInfo", string != null ? URLEncoder.encode(string) : null, true);
        gameChatRoomReportStructA.f55501t = i16;
        gameChatRoomReportStructA.k();
    }

    public final void g(long j16, long j17, long j18, long j19, long j26, String str, long j27, int i16) {
        j(this, j16, j17, j18, j19, j26, str, j27, i16, null, 256, null);
    }

    public final void h(long j16, long j17, long j18, long j19, long j26, String str, long j27, int i16, String reportJsonStr) {
        JSONObject jSONObject;
        o.g(reportJsonStr, "reportJsonStr");
        GetCurrentChannelEvent getCurrentChannelEvent = new GetCurrentChannelEvent();
        getCurrentChannelEvent.e();
        try {
            jSONObject = new JSONObject(reportJsonStr);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        jSONObject.put("belongingtab", i16);
        f(1304L, j16, j17, j27, j18, j19, g.f64199c, j26, str, jSONObject.toString(), getCurrentChannelEvent.f51736g.f213992a);
    }

    public final void k(long j16, long j17, long j18, long j19, long j26, long j27, String str, String str2, String str3) {
        GameChatRoomReportStruct gameChatRoomReportStructA = a(10L, j16, j17, j18, j19, j26, j27);
        gameChatRoomReportStructA.q(str);
        gameChatRoomReportStructA.p(str2);
        gameChatRoomReportStructA.f55499r = gameChatRoomReportStructA.b("ExternInfo", str3 != null ? URLEncoder.encode(str3) : null, true);
        gameChatRoomReportStructA.k();
    }

    public final void l(long j16, long j17, long j18, long j19, String str) throws JSONException {
        i(this, 1302L, j16, j17, 0L, j18, j19, g.f64199c, 0L, str, "", 0, 1024, null);
    }

    public final void m(long j16, long j17, long j18, long j19, long j26) throws JSONException {
        n(j16, j17, j18, j19, j26, "{}");
    }

    public final void n(long j16, long j17, long j18, long j19, long j26, String str) throws JSONException {
        GetCurrentChannelEvent getCurrentChannelEvent = new GetCurrentChannelEvent();
        getCurrentChannelEvent.e();
        f(1311L, j16, j17, j18, j19, j26, g.f64199c, 0L, "", str, getCurrentChannelEvent.f51736g.f213992a);
    }

    public final void o(long j16, long j17, long j18, long j19, int i16) throws JSONException {
        String str = g.f64199c;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("belongingtab", i16);
        i(this, 1318L, j16, j17, 0L, j18, j19, str, 0L, "", jSONObject.toString(), 0, 1024, null);
    }

    public final void p(long j16, long j17, long j18, long j19, long j26) throws JSONException {
        f(1323L, j16, j17, j18, j19, j26, g.f64199c, 0L, "", "", 0);
    }
}
