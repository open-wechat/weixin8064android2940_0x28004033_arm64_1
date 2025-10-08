package ja1;

import android.webkit.URLUtil;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import ia1.h1;
import ia1.j0;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Map;
import javax.net.ssl.SSLContext;
import mt4.g;
import rd5.t0;

/* loaded from: classes8.dex */
public class f implements Runnable {
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final boolean E;
    public final CronetLogic.HostIPHint F;

    /* renamed from: d */
    public int f278793d;

    /* renamed from: e */
    public final l f278794e;

    /* renamed from: f */
    public final a f278795f;

    /* renamed from: g */
    public volatile boolean f278796g;

    /* renamed from: h */
    public volatile boolean f278797h;

    /* renamed from: i */
    public String f278798i;

    /* renamed from: m */
    public final String f278799m;

    /* renamed from: n */
    public final String f278800n;

    /* renamed from: o */
    public String f278801o;

    /* renamed from: p */
    public Map f278802p;

    /* renamed from: q */
    public int f278803q;

    /* renamed from: r */
    public SSLContext f278804r;

    /* renamed from: s */
    public ArrayList f278805s;

    /* renamed from: t */
    public volatile long f278806t;

    /* renamed from: u */
    public long f278807u;

    /* renamed from: v */
    public String f278808v;

    /* renamed from: w */
    public HttpURLConnection f278809w;

    /* renamed from: x */
    public String f278810x;

    /* renamed from: y */
    public String f278811y;

    /* renamed from: z */
    public final String f278812z;

    public f(l lVar, String str, String str2, String str3, String str4, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, a aVar) {
        this.f278793d = 15;
        this.f278796g = false;
        this.f278797h = false;
        this.f278801o = "unknow";
        this.f278803q = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        this.A = false;
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = true;
        this.F = null;
        this.f278794e = lVar;
        this.f278798i = str;
        this.f278799m = str2;
        this.f278800n = str3;
        this.f278795f = aVar;
        this.f278812z = str4;
        this.A = z16;
        this.B = z17;
        this.C = z18;
        this.D = z19;
        this.E = z26;
    }

    public void a() throws IOException {
        this.f278796g = false;
        HttpURLConnection httpURLConnection = this.f278809w;
        if (httpURLConnection != null) {
            try {
                try {
                    httpURLConnection.getInputStream().close();
                } catch (IOException e16) {
                    m2.e("MicroMsg.AppBrandDownloadWorker", e16.getMessage(), null);
                }
                this.f278809w.disconnect();
            } catch (Exception e17) {
                m2.n("MicroMsg.AppBrandDownloadWorker", e17, "abortTask Exception", new Object[0]);
            }
        }
        if (x8.K0(this.f278810x)) {
            return;
        }
        CronetLogic.cancelCronetTask(this.f278810x);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void b() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 8643
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ja1.f.b():void");
    }

    public int c() {
        return (int) (System.currentTimeMillis() - this.f278807u);
    }

    public String d() {
        return this.f278811y;
    }

    public final String e(String str, String str2) {
        mt4.e eVarA = mt4.e.a(str);
        if (eVarA == null) {
            return g.c(str2);
        }
        boolean zContains = eVarA.f306900a.contains("application/octet-stream");
        String str3 = eVarA.f306900a;
        if (!zContains) {
            return str3;
        }
        String strC = g.c(str2);
        return x8.K0(strC) ? str3 : strC;
    }

    public String f() {
        return this.f278808v;
    }

    public String g() {
        return this.f278798i;
    }

    public final void h(long j16, long j17) {
        if (j16 <= 0 || j17 <= 0) {
            m2.j("MicroMsg.AppBrandDownloadWorker", "reportSpeed len:%d, time:%d return", Long.valueOf(j16), Long.valueOf(j17));
        } else {
            ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(437L, w4.o(a3.f181960a) ? 30 : w4.p(a3.f181960a) ? 31 : w4.q(a3.f181960a) ? 32 : w4.y(a3.f181960a) ? 33 : 34, (long) ((j16 / j17) * 0.9765625d), false);
        }
    }

    public final void i(int i16) {
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(437L, (i16 < 100 || i16 >= 200) ? 200 == i16 ? 21 : (i16 <= 200 || i16 >= 300) ? 302 == i16 ? 23 : (i16 < 300 || i16 >= 400) ? 404 == i16 ? 25 : (i16 < 400 || i16 >= 500) ? i16 >= 500 ? 27 : 28 : 26 : 24 : 22 : 20, 1L, false);
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        String host;
        if (!URLUtil.isHttpsUrl(this.f278798i) && !URLUtil.isHttpUrl(this.f278798i)) {
            this.f278795f.d(this.f278799m, this.f278798i, "downloadFile protocol must be http or https", 600005);
            return;
        }
        ArrayList arrayList = this.f278805s;
        if (arrayList != null && !j0.x(arrayList, this.f278798i, false)) {
            try {
                host = new URL(this.f278798i).getHost();
            } catch (MalformedURLException e16) {
                m2.n("MicroMsg.AppBrandDownloadWorker", e16, "get redirect url host fail Exception", new Object[0]);
                host = null;
            }
            if (x8.K0(host)) {
                this.f278795f.d(this.f278799m, this.f278798i, "redirect url not in domain list", 600002);
            } else {
                this.f278795f.d(this.f278799m, this.f278798i, "redirect url not in domain list:" + host, 600002);
            }
            m2.j("MicroMsg.AppBrandDownloadWorker", "not in domain url %s", this.f278798i);
            return;
        }
        if (!this.A) {
            b();
            return;
        }
        this.f278807u = System.currentTimeMillis();
        e eVar = new e(this);
        if (!this.f278796g) {
            this.f278795f.d(this.f278799m, this.f278798i, "force stop", 600004);
            if (x8.K0(this.f278800n)) {
                ((q91.e) ((h1) uc.f.d(h1.class, true))).b(this.f278794e.getAppId(), this.f278811y, "GET", this.f278798i, 0L, 0L, 0, 2, c(), System.currentTimeMillis(), this.f278799m, this.f278801o);
                return;
            } else {
                ((q91.e) ((h1) uc.f.d(h1.class, true))).b(this.f278794e.getAppId(), this.f278811y, "GET", this.f278798i, 0L, 0L, 0, 2, c(), System.currentTimeMillis(), this.f278800n, this.f278801o);
                return;
            }
        }
        this.f278795f.c(this.f278799m, this.f278798i);
        j0.D(1197L, 0L, 1L);
        b bVar = new b(this);
        d dVar = new d(this, bVar, eVar);
        CronetLogic.CronetRequestParams cronetRequestParams = new CronetLogic.CronetRequestParams();
        cronetRequestParams.url = this.f278798i;
        cronetRequestParams.taskId = this.f278808v;
        cronetRequestParams.followRedirect = false;
        cronetRequestParams.savePath = this.f278799m;
        cronetRequestParams.method = "GET";
        cronetRequestParams.needWriteLocal = true;
        cronetRequestParams.useHttp2 = this.B;
        cronetRequestParams.useQuic = this.C;
        cronetRequestParams.useMemoryCache = this.D;
        Map<String, String> map = this.f278802p;
        cronetRequestParams.miniPrograms = true;
        cronetRequestParams.maxRetryCount = 0;
        cronetRequestParams.hostIPHint = this.F;
        if (map.containsKey("Accept-Encoding")) {
            m2.j("MicroMsg.AppBrandDownloadWorker", "startCronetHttpsRequest Accept-Encoding:%s", map.get("Accept-Encoding"));
        } else {
            map.put("Accept-Encoding", "gzip,compress,br,deflate");
        }
        map.put("User-Agent", this.f278812z);
        cronetRequestParams.makeRequestHeader(map);
        this.f278795f.a(j0.d(j0.F(map), 1));
        cronetRequestParams.taskType = 2;
        ((t0) t0.f344539d).j(bVar, this.f278803q);
        CronetLogic.CronetHttpsCreateResult cronetHttpsCreateResultStartCronetDownloadTask = CronetLogic.startCronetDownloadTask(cronetRequestParams, dVar);
        m2.j("MicroMsg.AppBrandDownloadWorker", "startCronetHttpsRequest createRet is %d, taskId %s,CronetRequestId:%s,url:%s,filename:%s", Integer.valueOf(cronetHttpsCreateResultStartCronetDownloadTask.createRet), this.f278808v, cronetHttpsCreateResultStartCronetDownloadTask.taskId, this.f278798i, this.f278799m);
        if (cronetHttpsCreateResultStartCronetDownloadTask.createRet == 0) {
            this.f278810x = cronetHttpsCreateResultStartCronetDownloadTask.taskId;
            return;
        }
        if (this.f278797h) {
            return;
        }
        this.f278797h = true;
        this.f278795f.d(this.f278799m, this.f278798i, "call request error:" + cronetHttpsCreateResultStartCronetDownloadTask.createRet, 600004);
    }

    public f(l lVar, String str, String str2, String str3, String str4, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, CronetLogic.HostIPHint hostIPHint, a aVar) {
        this(lVar, str, str2, str3, str4, z16, z17, z18, z19, z26, aVar);
        this.F = hostIPHint;
    }
}
