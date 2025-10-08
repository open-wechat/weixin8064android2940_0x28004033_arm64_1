package xw3;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.sns.model.d7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.datatransport.config.TPProxyConfig;
import com.tencent.thumbplayer.datatransport.config.TPProxyServiceConfig;
import dz0.w6;
import iw1.d0;
import iw1.e0;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;
import ph5.b1;
import pp2.f5;
import rg0.j1;
import wq4.q84;

/* loaded from: classes4.dex */
public final class n {

    /* renamed from: a */
    public static final n f428006a = new n();

    /* renamed from: b */
    public static boolean f428007b;

    public final boolean a() {
        SnsMethodCalculate.markStartTimeMs("enable", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
        boolean zA = false;
        if (!d7.a()) {
            m2.e("MicroMsg.SnsVideoDownloadStrategy", "not enable for can not play online video", null);
            SnsMethodCalculate.markEndTimeMs("enable", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("enableTPPlayer", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
        boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_enable_sns_tp, true);
        SnsMethodCalculate.markEndTimeMs("enableTPPlayer", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
        if (!zNa) {
            m2.e("MicroMsg.SnsVideoDownloadStrategy", "not enable for can not use tp player", null);
            SnsMethodCalculate.markEndTimeMs("enable", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
            return false;
        }
        int iR = j1.u().d().r(y2.USERINFO_SNS_VDIEO_DOWNLOAD_INT_SYNC, 0);
        if (iR == -2 || iR == 1 || iR == 2) {
            zA = true;
        } else if (iR != 3) {
            zA = o.f428008a.a();
        }
        m2.j("MicroMsg.SnsVideoDownloadStrategy", "enable:" + zA + " lastEnable:" + f428007b, null);
        if (f428007b != zA) {
            f428007b = zA;
            d7.f154375a.c(-1);
        }
        SnsMethodCalculate.markEndTimeMs("enable", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
        return zA;
    }

    public final int b(q84 media) {
        SnsMethodCalculate.markStartTimeMs("getMediaIlogo", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
        kotlin.jvm.internal.o.g(media, "media");
        if (TextUtils.isEmpty(media.f408102g)) {
            SnsMethodCalculate.markEndTimeMs("getMediaIlogo", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
            return 0;
        }
        String Url = media.f408102g;
        kotlin.jvm.internal.o.f(Url, "Url");
        if (!wk5.n0.y(Url, "ilogo", false)) {
            SnsMethodCalculate.markEndTimeMs("getMediaIlogo", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
            return 0;
        }
        try {
            String query = new URI(media.f408102g).getQuery();
            if (query == null) {
                SnsMethodCalculate.markEndTimeMs("getMediaIlogo", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
                return 0;
            }
            boolean z16 = true;
            List listB0 = wk5.n0.b0(query, new String[]{"&"}, false, 0, 6, null);
            int iC = b1.c(ph5.d0.q(listB0, 10));
            if (iC < 16) {
                iC = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
            Iterator it = listB0.iterator();
            while (it.hasNext()) {
                List listB02 = wk5.n0.b0((String) it.next(), new String[]{"="}, false, 0, 6, null);
                linkedHashMap.put((String) listB02.get(0), URLDecoder.decode((String) listB02.get(1), StandardCharsets.UTF_8.toString()));
            }
            String str = (String) linkedHashMap.get("ilogo");
            SnsMethodCalculate.markStartTimeMs("string2Long", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            long jA = 0;
            if (z16) {
                SnsMethodCalculate.markEndTimeMs("string2Long", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
            } else {
                try {
                    jA = ah0.d.a(str);
                } catch (Throwable th6) {
                    m2.n("Common.Kt", th6, "", new Object[0]);
                }
                SnsMethodCalculate.markEndTimeMs("string2Long", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
            }
            int i16 = (int) jA;
            SnsMethodCalculate.markEndTimeMs("getMediaIlogo", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
            return i16;
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsVideoDownloadStrategy", e16, "getMediaIlogo error:", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("getMediaIlogo", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:229:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0398 A[Catch: Exception -> 0x04eb, TRY_LEAVE, TryCatch #0 {Exception -> 0x04eb, blocks: (B:271:0x0336, B:273:0x033c, B:274:0x0398, B:277:0x03c1, B:279:0x03cb, B:281:0x03e0, B:283:0x03ea, B:285:0x03f4, B:291:0x0419, B:299:0x043a, B:308:0x0462, B:318:0x0488, B:320:0x049e, B:322:0x04aa, B:326:0x04bb, B:328:0x04cb, B:311:0x046c, B:315:0x0476, B:302:0x0444, B:306:0x044e, B:294:0x0422, B:298:0x042c, B:288:0x03fe, B:290:0x0404), top: B:344:0x0336 }] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x03f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(com.tencent.mm.plugin.sns.storage.SnsInfo r41, wq4.q84 r42, boolean r43) {
        /*
            Method dump skipped, instructions count: 1538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xw3.n.c(com.tencent.mm.plugin.sns.storage.SnsInfo, wq4.q84, boolean):void");
    }

    public final void d() {
        SnsMethodCalculate.markStartTimeMs("updateTPPlayerConfig", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
        if (a()) {
            m2.j("MicroMsg.SnsVideoDownloadStrategy", "updateTPPlayerConfig", null);
            String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_sns_switch_video_config, "", true);
            kotlin.jvm.internal.o.f(strFa, "getExpt(...)");
            m2.j("MicroMsg.TPConfig", "updateTPConfig serverConfig:".concat(strFa), null);
            if (!TextUtils.isEmpty(strFa)) {
                try {
                    JSONObject jSONObject = new JSONObject(strFa);
                    q64.a.f333484a = jSONObject.optInt("local_buffer_kb", q64.a.f333484a);
                    q64.a.f333485b = jSONObject.optInt("local_send_socket_kb", q64.a.f333485b);
                    q64.a.f333486c = jSONObject.optBoolean("switch_strategy_enable", q64.a.f333486c);
                    q64.a.f333487d = jSONObject.optLong("buffer_packet_ms", q64.a.f333487d);
                    q64.a.f333488e = jSONObject.optLong("left_packet_queue_ms", q64.a.f333488e);
                    q64.a.f333489f = jSONObject.optInt("tcp_recv_buffer_kb", q64.a.f333489f);
                    q64.a.f333490g = jSONObject.optInt("switch_video_limit_ms", q64.a.f333490g);
                    m2.j("MicroMsg.TPConfig", "updateTPConfig TP_LOCAL_BUFFER_KB:" + q64.a.f333484a + " TP_LOCAL_SEND_SOCKET_KB:" + q64.a.f333485b + " TP_SWITCH_STRATEGY_ENABLE:" + q64.a.f333486c + " TP_BUFFER_PACKET_MS:" + q64.a.f333487d + " TP_LEFT_PACKET_QUEUE_MS:" + q64.a.f333488e + " TP_TCP_RECV_BUFFER_KB:" + q64.a.f333489f, null);
                } catch (Exception e16) {
                    m2.n("MicroMsg.TPConfig", e16, "updateTPConfig parse json error!", new Object[0]);
                }
            }
            TPProxyServiceConfig tPProxyServiceConfig = new TPProxyServiceConfig();
            tPProxyServiceConfig.serviceType = 100;
            ((w6) ((f5) n0.c(f5.class))).getClass();
            tPProxyServiceConfig.dataDir = j9.f96804e;
            JSONObject jSONObject2 = new JSONObject();
            int i16 = q64.a.f333484a;
            if (i16 * 1024 > 0) {
                jSONObject2.put("key_localserver_buffer_size", i16 * 1024);
            }
            int i17 = q64.a.f333485b;
            if (i17 * 1024 > 0) {
                jSONObject2.put("key_localserver_send_socket_buffer_size", i17 * 1024);
            }
            tPProxyServiceConfig.initConfig = jSONObject2.toString();
            TPProxyConfig.setProxyConfig(tPProxyServiceConfig);
        }
        SnsMethodCalculate.markEndTimeMs("updateTPPlayerConfig", "com.tencent.mm.plugin.sns.model.config.SnsVideoDownloadStrategy");
    }
}
