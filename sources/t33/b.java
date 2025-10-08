package t33;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$Key;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.vfs.w6;
import java.io.UnsupportedEncodingException;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f360550d;

    public b(c cVar) {
        this.f360550d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() throws UnsupportedEncodingException {
        long jL;
        d dVar = this.f360550d.f360552b;
        int i16 = dVar.f360561o;
        if (i16 == 0) {
            dVar.f360562p = "image";
        } else if (i16 == 1) {
            dVar.f360562p = "sight";
        }
        m2.j("MicroMsg.MagicBrushCDNDownloadWorker", "magicbrush_cnddownload_callback_thread run taskid:%s", dVar.f360565s);
        if (this.f360550d.f360552b.f360555f) {
            m2.j("MicroMsg.MagicBrushCDNDownloadWorker", "cdndownload onDownloaded already callback taskid:%s", this.f360550d.f360552b.f360565s);
            return;
        }
        this.f360550d.f360552b.f360555f = true;
        String str = this.f360550d.f360552b.f360560n;
        if (w6.k(str)) {
            jL = w6.l(str);
            m2.j("MicroMsg.MagicBrushCDNDownloadWorker", "getFileLength, fileLength :%d", Long.valueOf(jL));
        } else {
            m2.e("MicroMsg.MagicBrushCDNDownloadWorker", "getFileLength, file not exist", null);
            jL = 0;
        }
        if (this.f360550d.f360552b.f360554e) {
            d dVar2 = this.f360550d.f360552b;
            dVar2.f360553d.b(dVar2.f360560n, dVar2.f360562p, dVar2.f360557h, 0, jL, null);
            d dVar3 = this.f360550d.f360552b;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f360550d.f360552b.f360564r;
            dVar3.getClass();
            if (jL <= 0 || jCurrentTimeMillis <= 0) {
                m2.j("MicroMsg.MagicBrushCDNDownloadWorker", "reportCDNSpeed len:%d, time:%d return", Long.valueOf(jL), Long.valueOf(jCurrentTimeMillis));
            } else {
                String strName = IMagicBrushMonitor$Key.MagicNetworkCDNDownloadTaskSpeedOtherNet.name();
                double d16 = (jL / jCurrentTimeMillis) * 0.9765625d;
                if (w4.o(a3.f181960a)) {
                    strName = IMagicBrushMonitor$Key.MagicNetworkCDNDownloadTaskSpeed2G.name();
                } else if (w4.p(a3.f181960a)) {
                    strName = IMagicBrushMonitor$Key.MagicNetworkCDNDownloadTaskSpeed3G.name();
                } else if (w4.q(a3.f181960a)) {
                    strName = IMagicBrushMonitor$Key.MagicNetworkCDNDownloadTaskSpeed4G.name();
                } else if (w4.y(a3.f181960a)) {
                    strName = IMagicBrushMonitor$Key.MagicNetworkCDNDownloadTaskSpeedWIFI.name();
                }
                ((y33.i) n0.c(y33.i.class)).xb(strName, 1, null, 0.01f);
                m2.j("MicroMsg.MagicBrushCDNDownloadWorker", "reportCDNSpeed len:%d, time:%d, speed:%f, key:%s", Long.valueOf(jL), Long.valueOf(jCurrentTimeMillis), Double.valueOf(d16), strName);
            }
        } else {
            d dVar4 = this.f360550d.f360552b;
            dVar4.f360553d.d(dVar4.f360560n, dVar4.f360557h, "force stop", 300004);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        d dVar5 = this.f360550d.f360552b;
        int i17 = (int) (jCurrentTimeMillis2 - dVar5.f360564r);
        String str2 = dVar5.f360565s;
        String str3 = dVar5.f360562p;
        Integer numValueOf = Integer.valueOf(i17);
        d dVar6 = this.f360550d.f360552b;
        m2.j("MicroMsg.MagicBrushCDNDownloadWorker", "cdndownload file finished taskid:%s,contentType:%s,cost time:%d,filePath:%s,uri:%s", str2, str3, numValueOf, dVar6.f360560n, dVar6.f360557h);
        d dVar7 = this.f360550d.f360552b;
        dVar7.f360553d.e(dVar7.f360565s);
        d dVar8 = this.f360550d.f360552b;
        String str4 = dVar8.f360556g;
        String str5 = dVar8.f360567u;
        String str6 = dVar8.f360557h;
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() - dVar8.f360566t);
        d dVar9 = this.f360550d.f360552b;
        y33.o.a(str4, str5, "GET", str6, 0L, jL, 0, 1, iCurrentTimeMillis, dVar9.f360560n, dVar9.f360562p);
        ((y33.i) n0.c(y33.i.class)).xb(IMagicBrushMonitor$Key.MagicNetworkCDNDownloadTaskSuccess.name(), 1, null, 0.01f);
        ((y33.i) n0.c(y33.i.class)).xb(IMagicBrushMonitor$Key.MagicNetworkCDNDownloadTaskSuccessCost.name(), i17, null, 0.01f);
    }
}
