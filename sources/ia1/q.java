package ia1;

import com.google.android.gms.common.Scopes;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.plugin.appbrand.utils.s3;
import com.tencent.mm.plugin.appbrand.utils.t3;
import com.tencent.mm.plugin.appbrand.utils.u3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import javax.net.ssl.SSLContext;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class q implements w {

    /* renamed from: m */
    public static String f268807m = "";

    /* renamed from: n */
    public static int f268808n;

    /* renamed from: b */
    public final ArrayList f268809b = new ArrayList();

    /* renamed from: c */
    public final Set f268810c = new ConcurrentSkipListSet();

    /* renamed from: d */
    public final Set f268811d = new ConcurrentSkipListSet();

    /* renamed from: e */
    public final int f268812e;

    /* renamed from: f */
    public final SSLContext f268813f;

    /* renamed from: g */
    public final String f268814g;

    /* renamed from: h */
    public final WeakReference f268815h;

    /* renamed from: i */
    public final String f268816i;

    /* renamed from: j */
    public final int f268817j;

    /* renamed from: k */
    public final boolean f268818k;

    /* renamed from: l */
    public final boolean f268819l;

    public q(u uVar, int i16, boolean z16, boolean z17) {
        this.f268817j = 0;
        this.f268818k = false;
        this.f268819l = false;
        this.f268815h = new WeakReference(uVar);
        String appId = uVar.getAppId();
        boolean z18 = x8.f182599a;
        this.f268816i = appId == null ? "" : appId;
        a aVar = (a) uVar.b(a.class);
        if (aVar == null) {
            m2.e("MicroMsg.AppBrandNetworkRequest", "<init> hy: config not found, appId(%s)", uVar.getAppId());
            this.f268814g = "";
            return;
        }
        this.f268812e = aVar.f268700m;
        this.f268814g = aVar.B;
        this.f268813f = j0.p(aVar);
        this.f268817j = i16;
        this.f268818k = z16;
        this.f268819l = z17;
    }

    public static void a(q qVar, r rVar) {
        Runnable runnable;
        qVar.getClass();
        if (rVar == null || rVar.f268847v || (runnable = rVar.f268840o) == null) {
            return;
        }
        if (runnable instanceof de5.b) {
            ((de5.b) runnable).b();
        }
        rVar.f268847v = true;
        rVar.f268840o = null;
    }

    public static void b(q qVar, r rVar) throws IOException {
        qVar.getClass();
        n nVar = rVar.f268830e;
        ArrayList arrayList = rVar.f268832g;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String host = null;
        if (arrayList != null && !j0.x(arrayList, rVar.f268828c, false)) {
            try {
                host = new URL(rVar.f268828c).getHost();
            } catch (MalformedURLException e16) {
                m2.n("MicroMsg.AppBrandNetworkRequest", e16, "get redirect url host fail Exception", new Object[0]);
            }
            if (x8.K0(host)) {
                qVar.c(nVar, "fail", "redirect url not in domain list", rVar.f268835j, null, 600002, null);
            } else {
                qVar.c(nVar, "fail", "redirect url not in domain list:" + host, rVar.f268835j, null, 600002, null);
            }
            ((q91.e) ((h1) uc.f.d(h1.class, true))).b(qVar.f268816i, rVar.f268839n, rVar.f268829d, rVar.f268828c, 0L, 0L, 0, 2, rVar.c(), System.currentTimeMillis(), "", "");
            m2.j("MicroMsg.AppBrandNetworkRequest", "sendCronetRequest not in domain url:%s,host:%s", rVar.f268828c, host);
            return;
        }
        System.currentTimeMillis();
        p pVar = new p();
        j0.D(1095L, 0L, 1L);
        j jVar = new j(qVar, rVar, nVar, jCurrentTimeMillis, pVar);
        CronetLogic.CronetRequestParams cronetRequestParams = new CronetLogic.CronetRequestParams();
        cronetRequestParams.url = rVar.f268828c;
        cronetRequestParams.taskId = rVar.f268835j;
        cronetRequestParams.followRedirect = false;
        cronetRequestParams.bodyData = rVar.f268827b;
        cronetRequestParams.method = rVar.f268829d;
        cronetRequestParams.useHttp2 = rVar.f268842q;
        cronetRequestParams.useQuic = rVar.f268843r;
        cronetRequestParams.useMemoryCache = rVar.f268844s;
        cronetRequestParams.miniPrograms = true;
        cronetRequestParams.maxRetryCount = 0;
        cronetRequestParams.forceBindMobileNetwork = rVar.A;
        if (!x8.K0(rVar.f268848w) && !x8.K0(rVar.f268850y)) {
            CronetLogic.HostIPHint hostIPHint = new CronetLogic.HostIPHint();
            cronetRequestParams.hostIPHint = hostIPHint;
            hostIPHint.hostMap = new CronetLogic.HostIpMap[1];
            CronetLogic.HostIpMap hostIpMap = new CronetLogic.HostIpMap();
            hostIpMap.host = rVar.f268850y;
            hostIpMap.f33940ip = rVar.f268848w;
            hostIpMap.port = rVar.f268849x;
            cronetRequestParams.forbidSocketReuse = rVar.f268851z;
            cronetRequestParams.hostIPHint.hostMap[0] = hostIpMap;
        }
        Map<String, String> map = rVar.f268831f;
        if (map.containsKey("Accept-Encoding")) {
            m2.j("MicroMsg.AppBrandNetworkRequest", "startCronetHttpsRequest Accept-Encoding:%s", map.get("Accept-Encoding"));
        } else {
            map.put("Accept-Encoding", "gzip,compress,br,deflate");
        }
        map.put("charset", ProtocolPackage.ServerEncoding);
        map.put("User-Agent", qVar.f268814g);
        if (qVar.e(rVar.f268829d)) {
            map.put("Content-Length", Integer.toString(rVar.f268827b.length));
        }
        cronetRequestParams.makeRequestHeader(map);
        w51.b bVar = (w51.b) nVar;
        bVar.a(j0.d(j0.F(map), 1), 0);
        k kVar = new k(qVar, rVar, bVar);
        rVar.f268840o = kVar;
        ((rd5.t0) rd5.t0.f344539d).j(kVar, rVar.f268826a);
        if (rVar.f268846u) {
            m2.j("MicroMsg.AppBrandNetworkRequest", "startCronetHttpsRequest with chunked", null);
            cronetRequestParams.taskType = 10;
        } else {
            cronetRequestParams.taskType = 1;
        }
        CronetLogic.CronetHttpsCreateResult cronetHttpsCreateResultStartCronetHttpTask = CronetLogic.startCronetHttpTask(cronetRequestParams, jVar);
        m2.j("MicroMsg.AppBrandNetworkRequest", "sendCronetRequest prepare to send https request taskid:%s,requestid:%s,timeout:%d,url:%s", rVar.f268835j, cronetHttpsCreateResultStartCronetHttpTask.taskId, Integer.valueOf(rVar.f268826a), rVar.f268828c);
        if (cronetHttpsCreateResultStartCronetHttpTask.createRet == 0) {
            rVar.f268837l = cronetHttpsCreateResultStartCronetHttpTask.taskId;
            j0.D(1095L, 7L, 1L);
            return;
        }
        if (!rVar.f268841p) {
            rVar.f268841p = true;
            qVar.c(bVar, "fail", "call request error:" + cronetHttpsCreateResultStartCronetHttpTask.createRet, rVar.f268835j, null, 600004, null);
        }
        j0.D(1095L, 2L, 1L);
    }

    public final void c(n nVar, String str, String str2, String str3, HttpURLConnection httpURLConnection, int i16, Map map) throws IOException {
        f(str3, httpURLConnection);
        ((w51.b) nVar).b(str, str2, i16, map);
    }

    public final void d(n nVar, String str, Object obj, int i16, JSONObject jSONObject, String str2, HttpURLConnection httpURLConnection, Map map, Map map2) throws IOException {
        f(str2, httpURLConnection);
        w51.b bVar = (w51.b) nVar;
        bVar.getClass();
        int length = (obj == null || !(obj instanceof ByteBuffer)) ? (obj == null || !(obj instanceof String)) ? 0 : ((String) obj).length() : ((ByteBuffer) obj).array().length;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = (com.tencent.mm.plugin.appbrand.jsapi.l) bVar.f389020a.get();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = bVar.f389021b;
        Long lValueOf = Long.valueOf(jCurrentTimeMillis - j16);
        Integer numValueOf = Integer.valueOf(length);
        String str3 = bVar.f389022c;
        m2.j("MicroMsg.BaseCreateRequestTask", "onRequestResultWithCode, time: %d, data size: %d,requestTaskId %s", lValueOf, numValueOf, str3);
        if (lVar == null) {
            return;
        }
        q qVarA = s.f268854a.a(lVar);
        if (qVarA == null || !((ConcurrentSkipListSet) qVarA.f268810c).contains(str3)) {
            HashMap map3 = new HashMap();
            map3.put("requestTaskId", str3);
            if (str.equalsIgnoreCase("ok")) {
                map3.put("state", oa.b.SUCCESS);
                map3.put("data", obj);
                if (map != null && map.size() > 0) {
                    map3.put(Scopes.PROFILE, map);
                }
            } else {
                map3.put("state", "fail");
            }
            map3.put("statusCode", Integer.valueOf(i16));
            if (jSONObject != null) {
                map3.put("header", jSONObject);
            }
            if (map2 != null && map2.size() > 0) {
                map2.put("invokeTime", Long.valueOf(j16));
                map2.put("wxlibCallbackTimestamp", Long.valueOf(System.currentTimeMillis()));
                map3.put("clientInfo", map2);
            }
            w51.c cVar = new w51.c();
            t3 t3VarD = u3.d(lVar.getF139120e(), map3, (s3) lVar.b(s3.class));
            w51.a aVar = bVar.f389024e;
            if ((obj != null && (obj instanceof String)) || t3VarD == t3.OK) {
                String string = new JSONObject(map3).toString();
                cVar.p(lVar);
                cVar.f76779f = string;
                cVar.n(aVar.f389017h.a(str3));
            } else if (t3VarD == t3.FAIL_SIZE_EXCEED_LIMIT) {
                u3.b(lVar, w51.c.NAME);
            }
            aVar.f389017h.b(str3);
        }
    }

    public final boolean e(String str) {
        int i16 = this.f268817j;
        return ((i16 == 0 && this.f268818k) || (i16 == 1 && this.f268819l)) ? str.equalsIgnoreCase("POST") || str.equalsIgnoreCase("PUT") || str.equalsIgnoreCase("DELETE") || str.equalsIgnoreCase("PATCH") : str.equalsIgnoreCase("POST") || str.equalsIgnoreCase("PUT") || str.equalsIgnoreCase("DELETE");
    }

    public final void f(String str, HttpURLConnection httpURLConnection) throws IOException {
        synchronized (this) {
            if (str != null) {
                synchronized (this.f268809b) {
                    Iterator it = this.f268809b.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        r rVar = (r) it.next();
                        if (str.equals(rVar.f268835j)) {
                            m2.j("MicroMsg.AppBrandNetworkRequest", "lm:real removeTask %s", rVar.f268835j);
                            this.f268809b.remove(rVar);
                            break;
                        }
                    }
                }
            }
        }
        if (httpURLConnection != null) {
            try {
                httpURLConnection.getInputStream().close();
                httpURLConnection.disconnect();
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrandNetworkRequest", e16, "removeTask Exception: id %s", str);
            }
        }
    }

    public void finalize() throws Throwable {
        release();
        super.finalize();
    }

    public void g(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, JSONObject jSONObject, Map map, ArrayList arrayList, n nVar, String str, String str2) {
        ((ConcurrentSkipListSet) this.f268811d).add(str);
        l lVar2 = new l(this, str, lVar, jSONObject, nVar, i16, arrayList, str2, map);
        ((rd5.t0) rd5.t0.f344539d).g(new m(this, lVar2, str));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2443:0x0f0d
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:131)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
        */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 6 */
    public final void h(ia1.r r66) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 11545
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ia1.q.h(ia1.r):void");
    }

    @Override // ia1.w
    public void release() {
        synchronized (this.f268809b) {
            this.f268809b.clear();
        }
        this.f268811d.clear();
        this.f268810c.clear();
    }
}
