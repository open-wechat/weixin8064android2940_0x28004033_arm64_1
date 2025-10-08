package t33;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$Key;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import java.util.Map;

/* loaded from: classes8.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CronetLogic.CronetTaskResult f360569d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f360570e;

    public g(h hVar, CronetLogic.CronetTaskResult cronetTaskResult) {
        this.f360570e = hVar;
        this.f360569d = cronetTaskResult;
    }

    @Override // java.lang.Runnable
    public void run() throws UnsupportedEncodingException {
        String strC;
        CronetLogic.CronetTaskResult cronetTaskResult = this.f360569d;
        int i16 = (int) cronetTaskResult.totalReceiveByte;
        int i17 = cronetTaskResult.statusCode;
        String strC2 = "";
        j jVar = this.f360570e.f360573c;
        String str = "MicroMsg.MagicBrushDownloadWorker";
        m2.j("MicroMsg.MagicBrushDownloadWorker", "magicbrush_cronetdownload_callback_thread run taskid:%s,CronetRequestId:%s", jVar.f360589t, jVar.f360590u);
        CronetLogic.CronetTaskResult cronetTaskResult2 = this.f360569d;
        if (cronetTaskResult2.errorCode != 0) {
            if (this.f360570e.f360573c.f360580h) {
                m2.e("MicroMsg.MagicBrushDownloadWorker", "cronet onCronetTaskCompleted downloadFile fail already callback", null);
                return;
            }
            this.f360570e.f360573c.f360580h = true;
            j jVar2 = this.f360570e.f360573c;
            jVar2.f360578f.d(jVar2.f360583n, jVar2.f360582m, "download fail:" + this.f360569d.errorCode + ":" + this.f360569d.errorMsg, 300002);
            j jVar3 = this.f360570e.f360573c;
            y33.o.a(jVar3.f360581i, jVar3.f360592w, "GET", jVar3.f360582m, 0L, (long) i16, i17, 2, (int) (System.currentTimeMillis() - jVar3.f360591v), this.f360570e.f360573c.f360583n, "");
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.f360570e.f360573c.f360588s);
            m2.j("MicroMsg.MagicBrushDownloadWorker", "fail request time is " + iCurrentTimeMillis, null);
            ((y33.i) n0.c(y33.i.class)).xb(IMagicBrushMonitor$Key.MagicNetworkDownloadTaskFail.name(), 1, null, 0.01f);
            ((y33.i) n0.c(y33.i.class)).xb(IMagicBrushMonitor$Key.MagicNetworkDownloadTaskFailCost.name(), iCurrentTimeMillis, null, 0.01f);
            return;
        }
        for (Map.Entry<String, String> entry : cronetTaskResult2.getHeaderMap().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key.equalsIgnoreCase("Content-Type") || key.equalsIgnoreCase("content-type")) {
                String str2 = this.f360570e.f360573c.f360582m;
                mt4.e eVarA = mt4.e.a(value);
                if (eVarA == null) {
                    strC = mt4.g.c(str2);
                } else {
                    strC = eVarA.f306900a;
                    if (strC.contains("application/octet-stream")) {
                        strC2 = mt4.g.c(str2);
                        if (x8.K0(strC2)) {
                        }
                    }
                }
                strC2 = strC;
            }
        }
        if (i17 != 200) {
            Integer numValueOf = Integer.valueOf(i17);
            j jVar4 = this.f360570e.f360573c;
            m2.e("MicroMsg.MagicBrushDownloadWorker", "failed code: %d,url is %s,filename is %s ", numValueOf, jVar4.f360582m, jVar4.f360583n);
            if (i17 == 301 || i17 == 302 || i17 == 307) {
                String str3 = this.f360569d.newLocation;
                if (!TextUtils.isEmpty(str3)) {
                    j jVar5 = this.f360570e.f360573c;
                    int i18 = jVar5.f360576d;
                    int i19 = i18 - 1;
                    jVar5.f360576d = i19;
                    if (i18 > 0) {
                        m2.j("MicroMsg.MagicBrushDownloadWorker", "redirect(%d) URL(%s) to URL(%s)", Integer.valueOf(i19), this.f360570e.f360573c.f360582m, str3);
                        j jVar6 = this.f360570e.f360573c;
                        jVar6.f360582m = str3;
                        jVar6.run();
                        return;
                    }
                    m2.s("MicroMsg.MagicBrushDownloadWorker", "reach the max redirect count(%d)", 15);
                    if (this.f360570e.f360573c.f360580h) {
                        m2.e("MicroMsg.MagicBrushDownloadWorker", "cronet onCronetTaskCompleted max redirect already callback", null);
                        return;
                    }
                    this.f360570e.f360573c.f360580h = true;
                    j jVar7 = this.f360570e.f360573c;
                    if (jVar7.B) {
                        jVar7.f360578f.b(jVar7.f360583n, strC2, jVar7.f360582m, i17, 0L, s33.b.a(this.f360569d.webPageProfile));
                    } else {
                        jVar7.f360578f.b(jVar7.f360583n, strC2, jVar7.f360582m, i17, 0L, null);
                    }
                    j jVar8 = this.f360570e.f360573c;
                    y33.o.a(jVar8.f360581i, jVar8.f360592w, "GET", jVar8.f360582m, 0L, i16, i17, 1, (int) (System.currentTimeMillis() - jVar8.f360591v), this.f360570e.f360573c.f360583n, strC2);
                    ((y33.i) n0.c(y33.i.class)).xb(IMagicBrushMonitor$Key.MagicNetworkDownloadTaskSuccess.name(), 1, null, 0.01f);
                    ((y33.i) n0.c(y33.i.class)).xb(IMagicBrushMonitor$Key.MagicNetworkDownloadTaskSuccessCost.name(), (int) (System.currentTimeMillis() - this.f360570e.f360573c.f360588s), null, 0.01f);
                    return;
                }
            }
        }
        if (this.f360570e.f360573c.f360580h) {
            m2.e("MicroMsg.MagicBrushDownloadWorker", "cronet onCronetTaskCompleted already callback", null);
            return;
        }
        this.f360570e.f360573c.f360580h = true;
        if (this.f360570e.f360573c.f360579g) {
            j jVar9 = this.f360570e.f360573c;
            if (jVar9.B) {
                jVar9.f360578f.b(jVar9.f360583n, strC2, jVar9.f360582m, i17, i16, s33.b.a(this.f360569d.webPageProfile));
            } else {
                jVar9.f360578f.b(jVar9.f360583n, strC2, jVar9.f360582m, i17, i16, null);
            }
            j jVar10 = this.f360570e.f360573c;
            long j16 = this.f360569d.totalReceiveByte;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f360570e.f360573c.f360588s;
            jVar10.getClass();
            if (j16 <= 0 || jCurrentTimeMillis <= 0) {
                m2.j("MicroMsg.MagicBrushDownloadWorker", "reportCronetSpeed len:%d, time:%d return", Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis));
            } else {
                String strName = IMagicBrushMonitor$Key.MagicNetworkDownloadTaskSpeedOtherNet.name();
                double d16 = (j16 / jCurrentTimeMillis) * 0.9765625d;
                if (w4.o(a3.f181960a)) {
                    strName = IMagicBrushMonitor$Key.MagicNetworkDownloadTaskSpeed2G.name();
                } else if (w4.p(a3.f181960a)) {
                    strName = IMagicBrushMonitor$Key.MagicNetworkDownloadTaskSpeed3G.name();
                } else if (w4.q(a3.f181960a)) {
                    strName = IMagicBrushMonitor$Key.MagicNetworkDownloadTaskSpeed4G.name();
                } else if (w4.y(a3.f181960a)) {
                    strName = IMagicBrushMonitor$Key.MagicNetworkDownloadTaskSpeedWIFI.name();
                }
                ((y33.i) n0.c(y33.i.class)).xb(strName, (int) d16, null, 0.01f);
                str = "MicroMsg.MagicBrushDownloadWorker";
                m2.j(str, "reportCronetSpeed len:%d, time:%d, speed:%f, key:%s", Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis), Double.valueOf(d16), strName);
            }
            this.f360570e.f360572b.getClass();
        } else {
            j jVar11 = this.f360570e.f360573c;
            jVar11.f360578f.d(jVar11.f360583n, jVar11.f360582m, "force stop", 300004);
        }
        j jVar12 = this.f360570e.f360573c;
        m2.j(str, "cronet download file finished taskid:%s,CronetRequestId:%s,contentType:%s,filename: %s, url:%s ", jVar12.f360589t, jVar12.f360590u, strC2, jVar12.f360583n, jVar12.f360582m);
        j jVar13 = this.f360570e.f360573c;
        jVar13.f360578f.e(jVar13.f360589t);
        j jVar14 = this.f360570e.f360573c;
        y33.o.a(jVar14.f360581i, jVar14.f360592w, "GET", jVar14.f360582m, 0L, i16, i17, 1, (int) (System.currentTimeMillis() - jVar14.f360591v), this.f360570e.f360573c.f360583n, strC2);
        int iCurrentTimeMillis2 = (int) (System.currentTimeMillis() - this.f360570e.f360573c.f360588s);
        m2.j(str, "success request time is " + iCurrentTimeMillis2, null);
        ((y33.i) n0.c(y33.i.class)).xb(IMagicBrushMonitor$Key.MagicNetworkDownloadTaskSuccess.name(), 1, null, 0.01f);
        ((y33.i) n0.c(y33.i.class)).xb(IMagicBrushMonitor$Key.MagicNetworkDownloadTaskSuccessCost.name(), iCurrentTimeMillis2, null, 0.01f);
    }
}
