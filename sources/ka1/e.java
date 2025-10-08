package ka1;

import android.webkit.URLUtil;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import ia1.b0;
import ia1.h1;
import ia1.j0;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.SSLContext;
import rd5.t0;

/* loaded from: classes8.dex */
public class e implements Runnable {
    public final long A;
    public String B;
    public final String C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final CronetLogic.HostIPHint H;

    /* renamed from: e, reason: collision with root package name */
    public final l f287920e;

    /* renamed from: f, reason: collision with root package name */
    public final f f287921f;

    /* renamed from: i, reason: collision with root package name */
    public final String f287924i;

    /* renamed from: m, reason: collision with root package name */
    public String f287925m;

    /* renamed from: n, reason: collision with root package name */
    public final String f287926n;

    /* renamed from: o, reason: collision with root package name */
    public final String f287927o;

    /* renamed from: p, reason: collision with root package name */
    public final String f287928p;

    /* renamed from: q, reason: collision with root package name */
    public Map f287929q;

    /* renamed from: r, reason: collision with root package name */
    public Map f287930r;

    /* renamed from: t, reason: collision with root package name */
    public SSLContext f287932t;

    /* renamed from: u, reason: collision with root package name */
    public ArrayList f287933u;

    /* renamed from: v, reason: collision with root package name */
    public long f287934v;

    /* renamed from: w, reason: collision with root package name */
    public String f287935w;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f287938z;

    /* renamed from: d, reason: collision with root package name */
    public int f287919d = 15;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f287922g = false;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f287923h = false;

    /* renamed from: s, reason: collision with root package name */
    public int f287931s = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;

    /* renamed from: x, reason: collision with root package name */
    public HttpURLConnection f287936x = null;

    /* renamed from: y, reason: collision with root package name */
    public String f287937y = null;

    public e(l lVar, String str, String str2, String str3, String str4, String str5, String str6, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, CronetLogic.HostIPHint hostIPHint, f fVar) {
        this.f287938z = false;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = true;
        this.H = null;
        this.f287920e = lVar;
        this.f287925m = str;
        this.f287924i = str2;
        this.f287926n = str3;
        this.f287927o = str4;
        this.f287928p = x8.K0(str5) ? "application/octet-stream" : str5;
        this.f287921f = fVar;
        this.A = System.currentTimeMillis();
        this.C = str6;
        this.f287938z = z16;
        this.D = z17;
        this.E = z18;
        this.F = z19;
        this.G = z26;
        this.H = hostIPHint;
    }

    public void a() throws IOException {
        this.f287922g = false;
        HttpURLConnection httpURLConnection = this.f287936x;
        if (httpURLConnection != null) {
            try {
                try {
                    httpURLConnection.getInputStream().close();
                } catch (IOException e16) {
                    m2.n("MicroMsg.AppBrandNetworkUploadWorker", e16, "abortTask IOException", new Object[0]);
                }
                this.f287936x.disconnect();
            } catch (Exception e17) {
                m2.n("MicroMsg.AppBrandNetworkUploadWorker", e17, "abortTask Exception", new Object[0]);
            }
        }
        if (x8.K0(this.f287937y)) {
            return;
        }
        CronetLogic.cancelCronetTask(this.f287937y);
    }

    public int b() {
        return (int) (System.currentTimeMillis() - this.A);
    }

    public String c() {
        return this.B;
    }

    public String d() {
        return this.f287935w;
    }

    public String e() {
        return this.f287925m;
    }

    public final void f(long j16, long j17) {
        if (j16 <= 0 || j17 <= 0) {
            m2.j("MicroMsg.AppBrandNetworkUploadWorker", "reportSpeed len:%d, time:%d return", Long.valueOf(j16), Long.valueOf(j17));
        } else {
            ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(436L, w4.o(a3.f181960a) ? 30 : w4.p(a3.f181960a) ? 31 : w4.q(a3.f181960a) ? 32 : w4.y(a3.f181960a) ? 33 : 34, (long) ((j16 / j17) * 0.9765625d), false);
        }
    }

    public final void g(int i16) {
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(436L, (i16 < 100 || i16 >= 200) ? 200 == i16 ? 21 : (i16 <= 200 || i16 >= 300) ? 302 == i16 ? 23 : (i16 < 300 || i16 >= 400) ? 404 == i16 ? 25 : (i16 < 400 || i16 >= 500) ? i16 >= 500 ? 27 : 28 : 26 : 24 : 22 : 20, 1L, false);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 6 */
    public final void h() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 8416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ka1.e.h():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    @Override // java.lang.Runnable
    public void run() throws IOException {
        Class cls;
        x1 x1VarM;
        a aVar;
        CronetLogic.CronetRequestParams cronetRequestParams;
        long j16;
        int i16;
        long length;
        CronetLogic.CronetHttpsCreateResult cronetHttpsCreateResultStartCronetUploadTask;
        if (!URLUtil.isHttpsUrl(this.f287925m) && !URLUtil.isHttpUrl(this.f287925m)) {
            ((b0) this.f287921f).a(this.f287927o, this.f287925m, "uploadFile protocol must be http or https", 600005);
            ((q91.e) ((h1) uc.f.d(h1.class, true))).b(this.f287920e.getAppId(), this.B, "POST", this.f287925m, 0L, 0L, 0, 2, b(), System.currentTimeMillis(), null, this.f287928p);
            return;
        }
        ArrayList arrayList = this.f287933u;
        String host = null;
        if (arrayList != null && !j0.x(arrayList, this.f287925m, false)) {
            try {
                host = new URL(this.f287925m).getHost();
            } catch (MalformedURLException e16) {
                m2.n("MicroMsg.AppBrandNetworkUploadWorker", e16, "get redirect url host fail Exception", new Object[0]);
            }
            if (x8.K0(host)) {
                ((b0) this.f287921f).a(this.f287927o, this.f287925m, "redirect url not in domain list", 600002);
            } else {
                f fVar = this.f287921f;
                ((b0) fVar).a(this.f287927o, this.f287925m, "redirect url not in domain list:" + host, 600002);
            }
            ((q91.e) ((h1) uc.f.d(h1.class, true))).b(this.f287920e.getAppId(), this.B, "POST", this.f287925m, 0L, 0L, 0, 2, b(), System.currentTimeMillis(), null, this.f287928p);
            m2.j("MicroMsg.AppBrandNetworkUploadWorker", "not in domain url %s", this.f287925m);
            return;
        }
        if (!this.f287938z) {
            h();
            return;
        }
        if (!this.f287922g) {
            ((b0) this.f287921f).a(this.f287927o, this.f287925m, "force stop", 600004);
            ((q91.e) ((h1) uc.f.d(h1.class, true))).b(this.f287920e.getAppId(), this.B, "POST", this.f287925m, 0L, 0L, 0, 2, b(), System.currentTimeMillis(), null, this.f287928p);
            m2.e("MicroMsg.AppBrandNetworkUploadWorker", "force stop!", null);
            return;
        }
        d dVar = new d(this);
        this.f287934v = System.currentTimeMillis();
        this.f287921f.getClass();
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(1791L, 0L, 1L, false);
        z7 z7VarA = z7.a(this.f287924i);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!z7VarA.f199965f.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        try {
            z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            long j17 = (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199919c : 0L;
            StringBuilder sb6 = new StringBuilder();
            StringBuilder sb7 = new StringBuilder();
            a aVar2 = new a(this);
            String string = Long.toString(System.currentTimeMillis());
            try {
                c cVar = new c(this, aVar2, dVar);
                CronetLogic.CronetRequestParams cronetRequestParams2 = new CronetLogic.CronetRequestParams();
                cronetRequestParams2.url = this.f287925m;
                cronetRequestParams2.taskId = this.f287935w;
                cronetRequestParams2.followRedirect = false;
                cronetRequestParams2.method = "POST";
                cronetRequestParams2.useHttp2 = this.D;
                cronetRequestParams2.useQuic = this.E;
                cronetRequestParams2.useMemoryCache = this.F;
                cronetRequestParams2.miniPrograms = true;
                cronetRequestParams2.maxRetryCount = 0;
                cronetRequestParams2.hostIPHint = this.H;
                Map<String, String> map = this.f287930r;
                if (map.containsKey("Accept-Encoding")) {
                    aVar = aVar2;
                    cronetRequestParams = cronetRequestParams2;
                    j16 = j17;
                    m2.j("MicroMsg.AppBrandNetworkUploadWorker", "uploadCronetFile Accept-Encoding:%s", map.get("Accept-Encoding"));
                } else {
                    aVar = aVar2;
                    map.put("Accept-Encoding", "gzip,compress,br,deflate");
                    cronetRequestParams = cronetRequestParams2;
                    j16 = j17;
                }
                map.put("Connection", "Keep-Alive");
                map.put("User-Agent", this.C);
                if (map.containsKey("content-length")) {
                    m2.e("MicroMsg.AppBrandNetworkUploadWorker", "not allow to set content-length", null);
                    map.remove("content-length");
                } else if (map.containsKey("Content-Length")) {
                    m2.e("MicroMsg.AppBrandNetworkUploadWorker", "not allow to set Content-Length", null);
                    map.remove("Content-Length");
                }
                if (this.f287929q != null) {
                    map.put("Content-Type", "multipart/form-data; boundary=" + string);
                    for (Iterator it = this.f287929q.keySet().iterator(); it.hasNext(); it = it) {
                        String str2 = (String) it.next();
                        String str3 = (String) this.f287929q.get(str2);
                        m2.j("MicroMsg.AppBrandNetworkUploadWorker", "append form data: key = %s, value = %s", str2, str3);
                        sb6.append("--" + string + APLogFileUtil.SEPARATOR_LINE);
                        sb6.append("Content-Disposition: form-data; name=\"" + str2 + "\"");
                        sb6.append(APLogFileUtil.SEPARATOR_LINE);
                        sb6.append(APLogFileUtil.SEPARATOR_LINE);
                        sb6.append(str3);
                        sb6.append(APLogFileUtil.SEPARATOR_LINE);
                    }
                    sb6.append("--" + string + APLogFileUtil.SEPARATOR_LINE);
                    sb6.append("Content-Disposition: form-data; name=\"" + this.f287926n + "\"; filename=\"" + this.f287927o + "\"" + APLogFileUtil.SEPARATOR_LINE);
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append("Content-Type: ");
                    sb8.append(this.f287928p);
                    sb6.append(sb8.toString());
                    sb6.append(APLogFileUtil.SEPARATOR_LINE);
                    sb6.append(APLogFileUtil.SEPARATOR_LINE);
                    sb7.append(APLogFileUtil.SEPARATOR_LINE + "--" + string + "--" + APLogFileUtil.SEPARATOR_LINE);
                }
                byte[] bytes = sb6.toString().getBytes(rv.f32703b);
                byte[] bytes2 = sb7.toString().getBytes(rv.f32703b);
                if (bytes == null) {
                    i16 = 0;
                    bytes = new byte[0];
                } else {
                    i16 = 0;
                }
                if (bytes2 == null) {
                    bytes2 = new byte[i16];
                }
                length = bytes2.length + j16 + bytes.length;
                m2.j("MicroMsg.AppBrandNetworkUploadWorker", "contentLenght = %d", Long.valueOf(length));
                map.put("Content-Length", length + "");
                CronetLogic.CronetRequestParams cronetRequestParams3 = cronetRequestParams;
                cronetRequestParams3.makeRequestHeader(map);
                ((b0) this.f287921f).d(j0.d(j0.F(map), 1));
                CronetLogic.UploadParams uploadParams = new CronetLogic.UploadParams();
                uploadParams.filePath = this.f287924i;
                uploadParams.vfsPath = true;
                uploadParams.uploadOffset = 0L;
                uploadParams.uploadRange = length;
                uploadParams.formData = bytes;
                uploadParams.endData = bytes2;
                cronetRequestParams3.uploadParams = uploadParams;
                uploadParams.reportId = 1800;
                cronetRequestParams3.taskType = 7;
                ((t0) t0.f344539d).j(aVar, this.f287931s);
                cronetHttpsCreateResultStartCronetUploadTask = CronetLogic.startCronetUploadTask(cronetRequestParams3, cVar);
                cls = new Object[]{Integer.valueOf(cronetHttpsCreateResultStartCronetUploadTask.createRet), this.f287935w, cronetHttpsCreateResultStartCronetUploadTask.taskId, this.f287925m, this.f287927o};
                m2.j("MicroMsg.AppBrandNetworkUploadWorker", "startCronetHttpsRequest createRet is %d, taskId %s,CronetRequestId:%s,url is %s, filename is %s", cls);
            } catch (UnsupportedEncodingException e17) {
                e = e17;
                cls = com.tencent.mm.plugin.appbrand.profile.a.class;
            } catch (Exception e18) {
                e = e18;
                cls = com.tencent.mm.plugin.appbrand.profile.a.class;
            }
        } catch (UnsupportedEncodingException e19) {
            e = e19;
            cls = com.tencent.mm.plugin.appbrand.profile.a.class;
        } catch (Exception e26) {
            e = e26;
            cls = com.tencent.mm.plugin.appbrand.profile.a.class;
        }
        try {
            if (cronetHttpsCreateResultStartCronetUploadTask.createRet != 0) {
                if (!this.f287923h) {
                    this.f287923h = true;
                    f fVar2 = this.f287921f;
                    ((b0) fVar2).a(this.f287927o, this.f287925m, "call request error:" + cronetHttpsCreateResultStartCronetUploadTask.createRet, 600004);
                }
                Class cls2 = com.tencent.mm.plugin.appbrand.profile.a.class;
                ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(cls2, true))).c(1791L, 1L, 1L, false);
                cls = cls2;
            } else {
                Class cls3 = com.tencent.mm.plugin.appbrand.profile.a.class;
                this.f287937y = cronetHttpsCreateResultStartCronetUploadTask.taskId;
                ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(cls3, true))).c(1791L, 2L, 1L, false);
                cls = cls3;
                if (length > 0) {
                    ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(cls3, true))).c(1791L, 16L, length, false);
                    cls = cls3;
                }
            }
        } catch (UnsupportedEncodingException e27) {
            e = e27;
            m2.n("MicroMsg.AppBrandNetworkUploadWorker", e, "UnsupportedEncodingException: url is %s filepath %s ", this.f287925m, this.f287924i);
            ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(cls, true))).c(1791L, 4L, 1L, false);
        } catch (Exception e28) {
            e = e28;
            m2.n("MicroMsg.AppBrandNetworkUploadWorker", e, "IOException: url is %s filepath %s ", this.f287925m, this.f287924i);
            ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(cls, true))).c(1791L, 5L, 1L, false);
        }
    }
}
