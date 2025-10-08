package t33;

import android.os.AsyncTask;
import android.webkit.URLUtil;
import bv4.n0;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$Key;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import j23.s;
import java.io.UnsupportedEncodingException;
import r90.n3;
import rd5.t0;

/* loaded from: classes8.dex */
public class d extends AsyncTask implements s {

    /* renamed from: d, reason: collision with root package name */
    public final e f360553d;

    /* renamed from: g, reason: collision with root package name */
    public final String f360556g;

    /* renamed from: h, reason: collision with root package name */
    public final String f360557h;

    /* renamed from: i, reason: collision with root package name */
    public final String f360558i;

    /* renamed from: m, reason: collision with root package name */
    public final String f360559m;

    /* renamed from: n, reason: collision with root package name */
    public final String f360560n;

    /* renamed from: o, reason: collision with root package name */
    public final int f360561o;

    /* renamed from: r, reason: collision with root package name */
    public long f360564r;

    /* renamed from: s, reason: collision with root package name */
    public String f360565s;

    /* renamed from: u, reason: collision with root package name */
    public String f360567u;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f360554e = false;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f360555f = false;

    /* renamed from: p, reason: collision with root package name */
    public String f360562p = "unknow";

    /* renamed from: q, reason: collision with root package name */
    public int f360563q = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;

    /* renamed from: t, reason: collision with root package name */
    public final long f360566t = System.currentTimeMillis();

    public d(String str, String str2, String str3, String str4, int i16, e eVar) {
        this.f360556g = str;
        this.f360557h = str2;
        this.f360559m = str4;
        this.f360558i = str3;
        this.f360560n = str4 + str3;
        this.f360561o = i16;
        this.f360553d = eVar;
    }

    @Override // j23.s
    public void a() {
        this.f360554e = false;
        cancel(true);
    }

    public final boolean b(String str) {
        if (!w6.k(str)) {
            m2.j("MicroMsg.MagicBrushCDNDownloadWorker", "delErrFile, file not exists", null);
            return true;
        }
        if (w6.h(str)) {
            m2.j("MicroMsg.MagicBrushCDNDownloadWorker", "delErrFile, succ", null);
            return true;
        }
        m2.j("MicroMsg.MagicBrushCDNDownloadWorker", "delErrFile, failed", null);
        return false;
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) throws UnsupportedEncodingException {
        if (!URLUtil.isHttpsUrl(this.f360557h) && !URLUtil.isHttpUrl(this.f360557h)) {
            this.f360553d.d(this.f360560n, this.f360557h, "downloadFile protocol must be http or https", 300005);
        } else if (this.f360554e) {
            this.f360564r = System.currentTimeMillis();
            this.f360553d.c(this.f360560n, this.f360557h);
            ((y33.i) n0.c(y33.i.class)).xb(IMagicBrushMonitor$Key.MagicNetworkCDNDownloadTaskCount.name(), 1, null, 0.01f);
            m2.j("MicroMsg.MagicBrushCDNDownloadWorker", "downloadCronetFile prepare to start download taskid is %s, filePath is %s, uri is %s", this.f360565s, this.f360560n, this.f360557h);
            a aVar = new a(this);
            c cVar = new c(this, aVar);
            ((t0) t0.f344539d).j(aVar, this.f360563q);
            m2.j("MicroMsg.MagicBrushCDNDownloadWorker", "startCDNDownload taskId:%s", this.f360565s);
            try {
                n3 n3Var = (n3) n0.c(n3.class);
                String str = this.f360559m;
                String str2 = this.f360558i;
                String str3 = this.f360557h;
                int i16 = this.f360561o;
                ((q90.a) n3Var).getClass();
                SnsMethodCalculate.markStartTimeMs("downloadLandingPagesCDNFile", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadService");
                AdLandingPagesProxy.getInstance().downloadLandingPagesCDNFile(str, str2, str3, i16, cVar);
                SnsMethodCalculate.markEndTimeMs("downloadLandingPagesCDNFile", "com.tencent.mm.feature.sns.ADLandingPagesCDNDownloadService");
            } catch (Exception e16) {
                m2.n("MicroMsg.MagicBrushCDNDownloadWorker", e16, "doInBackground Exception uri:%s", this.f360557h);
                b(this.f360560n);
                if (!this.f360555f) {
                    this.f360555f = true;
                    this.f360553d.d(this.f360560n, this.f360557h, "call cdndownload error", 300004);
                }
            }
        } else {
            this.f360553d.d(this.f360560n, this.f360557h, "force stop", 300004);
            y33.o.a(this.f360556g, this.f360567u, "GET", this.f360557h, 0L, 0L, 0, 2, (int) (System.currentTimeMillis() - this.f360566t), this.f360560n, this.f360562p);
        }
        return null;
    }

    @Override // j23.s
    public String getTaskId() {
        return this.f360565s;
    }
}
