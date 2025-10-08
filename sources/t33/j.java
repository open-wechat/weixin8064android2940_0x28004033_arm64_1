package t33;

import android.webkit.URLUtil;
import bv4.n0;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$Key;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import j23.s;
import java.io.UnsupportedEncodingException;
import java.util.Map;
import l23.h0;
import rd5.t0;

/* loaded from: classes8.dex */
public class j implements Runnable, s {
    public final boolean A;
    public final boolean B;

    /* renamed from: e, reason: collision with root package name */
    public final h0 f360577e;

    /* renamed from: f, reason: collision with root package name */
    public final e f360578f;

    /* renamed from: i, reason: collision with root package name */
    public final String f360581i;

    /* renamed from: m, reason: collision with root package name */
    public String f360582m;

    /* renamed from: n, reason: collision with root package name */
    public final String f360583n;

    /* renamed from: o, reason: collision with root package name */
    public final String f360584o;

    /* renamed from: p, reason: collision with root package name */
    public Map f360585p;

    /* renamed from: r, reason: collision with root package name */
    public volatile long f360587r;

    /* renamed from: s, reason: collision with root package name */
    public long f360588s;

    /* renamed from: t, reason: collision with root package name */
    public String f360589t;

    /* renamed from: u, reason: collision with root package name */
    public String f360590u;

    /* renamed from: w, reason: collision with root package name */
    public String f360592w;

    /* renamed from: x, reason: collision with root package name */
    public final String f360593x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f360594y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f360595z;

    /* renamed from: d, reason: collision with root package name */
    public int f360576d = 15;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f360579g = false;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f360580h = false;

    /* renamed from: q, reason: collision with root package name */
    public int f360586q = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;

    /* renamed from: v, reason: collision with root package name */
    public final long f360591v = System.currentTimeMillis();

    public j(h0 h0Var, String str, String str2, String str3, String str4, String str5, boolean z16, boolean z17, boolean z18, boolean z19, e eVar) {
        this.f360594y = false;
        this.f360595z = false;
        this.A = false;
        this.B = true;
        this.f360577e = h0Var;
        this.f360581i = str;
        this.f360582m = str2;
        this.f360583n = str3;
        this.f360584o = str4;
        this.f360578f = eVar;
        this.f360593x = str5;
        this.f360594y = z16;
        this.f360595z = z17;
        this.A = z18;
        this.B = z19;
    }

    @Override // j23.s
    public void a() {
        this.f360579g = false;
        if (x8.K0(this.f360590u)) {
            return;
        }
        CronetLogic.cancelCronetTask(this.f360590u);
    }

    @Override // j23.s
    public String getTaskId() {
        return this.f360589t;
    }

    @Override // java.lang.Runnable
    public void run() throws UnsupportedEncodingException {
        if (!URLUtil.isHttpsUrl(this.f360582m) && !URLUtil.isHttpUrl(this.f360582m)) {
            this.f360578f.d(this.f360583n, this.f360582m, "downloadFile protocol must be http or https", 300005);
            return;
        }
        i iVar = new i(this);
        if (!this.f360579g) {
            this.f360578f.d(this.f360583n, this.f360582m, "force stop", 300004);
            if (x8.K0(this.f360584o)) {
                y33.o.a(this.f360581i, this.f360592w, "GET", this.f360582m, 0L, 0L, 0, 2, (int) (System.currentTimeMillis() - this.f360591v), this.f360583n, "unknow");
                return;
            } else {
                y33.o.a(this.f360581i, this.f360592w, "GET", this.f360582m, 0L, 0L, 0, 2, (int) (System.currentTimeMillis() - this.f360591v), this.f360584o, "unknow");
                return;
            }
        }
        this.f360588s = System.currentTimeMillis();
        this.f360578f.c(this.f360583n, this.f360582m);
        ((y33.i) n0.c(y33.i.class)).xb(IMagicBrushMonitor$Key.MagicNetworkDownloadTaskCount.name(), 1, null, 0.01f);
        m2.j("MicroMsg.MagicBrushDownloadWorker", "downloadCronetFile prepare to start download taskid is %s, usehttp2 is %b, usequic is %b, usecache is %b, url is %s, filename is %s", this.f360589t, Boolean.valueOf(this.f360594y), Boolean.valueOf(this.f360595z), Boolean.valueOf(this.A), this.f360582m, this.f360583n);
        f fVar = new f(this);
        h hVar = new h(this, fVar, iVar);
        CronetLogic.CronetRequestParams cronetRequestParams = new CronetLogic.CronetRequestParams();
        cronetRequestParams.url = this.f360582m;
        cronetRequestParams.taskId = this.f360589t;
        cronetRequestParams.followRedirect = false;
        cronetRequestParams.savePath = this.f360583n;
        cronetRequestParams.method = "GET";
        cronetRequestParams.needWriteLocal = true;
        cronetRequestParams.useHttp2 = this.f360594y;
        cronetRequestParams.useQuic = this.f360595z;
        cronetRequestParams.useMemoryCache = this.A;
        cronetRequestParams.maxRetryCount = 0;
        Map<String, String> map = this.f360585p;
        if (map.containsKey("Accept-Encoding")) {
            m2.j("MicroMsg.MagicBrushDownloadWorker", "startCronetHttpsRequest Accept-Encoding:%s", map.get("Accept-Encoding"));
        } else {
            map.put("Accept-Encoding", "gzip,compress,br,deflate");
        }
        map.put("User-Agent", this.f360593x);
        cronetRequestParams.makeRequestHeader(map);
        cronetRequestParams.taskType = 2;
        ((t0) t0.f344539d).j(fVar, this.f360586q);
        m2.j("MicroMsg.MagicBrushDownloadWorker", "startCronetHttpsRequest taskId:%s", cronetRequestParams.taskId);
        CronetLogic.CronetHttpsCreateResult cronetHttpsCreateResultStartCronetDownloadTask = CronetLogic.startCronetDownloadTask(cronetRequestParams, hVar);
        m2.j("MicroMsg.MagicBrushDownloadWorker", "startCronetHttpsRequest createRet is %d, taskId %s,CronetRequestId:%s", Integer.valueOf(cronetHttpsCreateResultStartCronetDownloadTask.createRet), this.f360589t, cronetHttpsCreateResultStartCronetDownloadTask.taskId);
        if (cronetHttpsCreateResultStartCronetDownloadTask.createRet == 0) {
            this.f360590u = cronetHttpsCreateResultStartCronetDownloadTask.taskId;
            return;
        }
        if (this.f360580h) {
            return;
        }
        this.f360580h = true;
        this.f360578f.d(this.f360583n, this.f360582m, "call request error:" + cronetHttpsCreateResultStartCronetDownloadTask.createRet, 300004);
    }
}
