package t33;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$Key;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.UnsupportedEncodingException;
import r90.s3;
import rd5.t0;

/* loaded from: classes8.dex */
public class c implements s3 {

    /* renamed from: a */
    public final /* synthetic */ de5.b f360551a;

    /* renamed from: b */
    public final /* synthetic */ d f360552b;

    public c(d dVar, de5.b bVar) {
        this.f360552b = dVar;
        this.f360551a = bVar;
    }

    @Override // r90.s3
    public void a() {
        de5.b bVar = this.f360551a;
        if (bVar != null) {
            bVar.b();
        }
        ((t0) t0.f344539d).g(new b(this));
    }

    @Override // r90.s3
    public void d() throws UnsupportedEncodingException {
        de5.b bVar = this.f360551a;
        if (bVar != null) {
            bVar.b();
        }
        if (this.f360552b.f360555f) {
            m2.j("MicroMsg.MagicBrushCDNDownloadWorker", "cdndownload onDownloadError already callback taskid:%s", this.f360552b.f360565s);
        } else {
            this.f360552b.f360555f = true;
            d dVar = this.f360552b;
            dVar.f360553d.d(dVar.f360560n, dVar.f360557h, "fail:cdn download fail", 303306);
            d dVar2 = this.f360552b;
            String str = dVar2.f360556g;
            String str2 = dVar2.f360567u;
            String str3 = dVar2.f360557h;
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - dVar2.f360566t);
            d dVar3 = this.f360552b;
            y33.o.a(str, str2, "GET", str3, 0L, 0L, 0, 2, iCurrentTimeMillis, dVar3.f360560n, dVar3.f360562p);
            long jCurrentTimeMillis = System.currentTimeMillis();
            d dVar4 = this.f360552b;
            int i16 = (int) (jCurrentTimeMillis - dVar4.f360564r);
            String str4 = dVar4.f360565s;
            Integer numValueOf = Integer.valueOf(i16);
            d dVar5 = this.f360552b;
            m2.j("MicroMsg.MagicBrushCDNDownloadWorker", "cdndownload file error taskid:%s,cost time:%d,filePath:%s,uri:%s", str4, numValueOf, dVar5.f360560n, dVar5.f360557h);
            ((y33.i) n0.c(y33.i.class)).xb(IMagicBrushMonitor$Key.MagicNetworkCDNDownloadTaskFail.name(), 1, null, 0.01f);
            ((y33.i) n0.c(y33.i.class)).xb(IMagicBrushMonitor$Key.MagicNetworkCDNDownloadTaskFailCost.name(), i16, null, 0.01f);
        }
        d dVar6 = this.f360552b;
        dVar6.b(dVar6.f360560n);
    }
}
