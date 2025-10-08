package w51;

import c41.m;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import eo.d0;
import ia1.a0;
import ia1.j0;
import ia1.o;
import ia1.q;
import ia1.s;
import ia1.t;
import ia1.u;
import ia1.w;
import ia1.z;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import org.chromium.net.impl.CronetLibraryLoader;
import org.json.JSONObject;
import w51.a$$a;

/* loaded from: classes8.dex */
public class a implements m {

    /* renamed from: d */
    public final int f389013d;

    /* renamed from: e */
    public final o f389014e;

    /* renamed from: h */
    public final c41.a f389017h;

    /* renamed from: f */
    public boolean f389015f = false;

    /* renamed from: g */
    public boolean f389016g = false;

    /* renamed from: i */
    public final AtomicBoolean f389018i = new AtomicBoolean(false);

    public a(int i16, o oVar, c41.a aVar) {
        this.f389013d = 0;
        m2.j("MicroMsg.BaseCreateRequestTask", "BaseCreateRequestTask<init>, programType:%d", Integer.valueOf(i16));
        this.f389013d = i16;
        this.f389014e = oVar;
        this.f389017h = aVar;
    }

    @Override // c41.m
    public String a() {
        return "requestTaskId";
    }

    public final void b(l lVar, String str, String str2, int i16, Map map) {
        m2.s("MicroMsg.BaseCreateRequestTask", "sendFailMsg, requestTaskId = %s, errMsg = %s, errno = %d", str, str2, Integer.valueOf(i16));
        HashMap map2 = new HashMap();
        map2.put("requestTaskId", str);
        map2.put("state", "fail");
        map2.put("errno", Integer.valueOf(i16));
        map2.put("errMsg", str2);
        if (map != null && map.size() > 0) {
            map2.put("clientInfo", map);
        }
        String string = new JSONObject(map2).toString();
        c cVar = new c();
        cVar.p(lVar);
        cVar.r(string);
        cVar.n(this.f389017h.a(str));
    }

    @Override // c41.m
    public void d(l lVar, JSONObject jSONObject, String str) {
        if (!this.f389018i.getAndSet(true)) {
            o oVar = this.f389014e;
            if (oVar != null) {
                this.f389015f = oVar.a(lVar.getAppId());
                this.f389016g = oVar.b(lVar.getAppId());
            }
            if (this.f389015f || this.f389016g) {
                ia1.a aVar = (ia1.a) lVar.b(ia1.a.class);
                d0.o(CronetLibraryLoader.libraryName());
                if (aVar == null) {
                    m2.e("MicroMsg.BaseCreateRequestTask", "setupRequestMode config not found, setUserCertVerify false appId(%s)", lVar.getAppId());
                    CronetLogic.setUserCertVerify(false);
                } else {
                    m2.j("MicroMsg.BaseCreateRequestTask", "setupRequestMode(%b),appId(%s)", Boolean.valueOf(aVar.H), lVar.getAppId());
                    CronetLogic.setUserCertVerify(aVar.H);
                }
            }
        }
        b bVar = new b(this, new WeakReference(lVar), System.currentTimeMillis(), str, lVar);
        String strOptString = jSONObject.optString("url");
        String host = null;
        if (x8.K0(strOptString)) {
            m2.e("MicroMsg.BaseCreateRequestTask", "url is null", null);
            b(lVar, str, "url is null or nil", 600005, null);
            return;
        }
        ia1.a aVar2 = (ia1.a) lVar.b(ia1.a.class);
        int iOptInt = jSONObject.optInt("timeout", 0);
        if (iOptInt <= 0) {
            iOptInt = j0.n(aVar2, 0);
        }
        int i16 = iOptInt > 0 ? iOptInt : CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        if (aVar2.f268700m <= 0) {
            m2.j("MicroMsg.BaseCreateRequestTask", "maxRequestConcurrent <= 0 use default concurrent", null);
        }
        Map mapG = j0.g(jSONObject, aVar2);
        boolean z16 = jSONObject.optBoolean("__skipDomainCheck__") ? false : aVar2.f268695e;
        if (z16 && !j0.x(aVar2.f268704q, strOptString, false)) {
            m2.j("MicroMsg.BaseCreateRequestTask", "not in domain url %s", strOptString);
            try {
                host = new URL(strOptString).getHost();
            } catch (MalformedURLException e16) {
                m2.n("MicroMsg.BaseCreateRequestTask", e16, "get url host fail Exception", new Object[0]);
            }
            if (x8.K0(host)) {
                b(lVar, str, "url not in domain list", 600002, null);
                return;
            }
            b(lVar, str, "url not in domain list:" + host, 600002, null);
            return;
        }
        t tVar = s.f268854a;
        final a$$a a__a = new a$$a(this);
        tVar.getClass();
        nh5.a.g(null, lVar instanceof u);
        z zVar = (z) tVar.f268857a;
        zVar.getClass();
        q qVar = (q) ((w) zVar.f268900b.computeIfAbsent(a0.a((u) lVar), new Function() { // from class: ia1.z$$a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                w51.a aVar3 = ((a$$a) a__a).f389019a;
                aVar3.getClass();
                return new q((u) obj, aVar3.f389013d, aVar3.f389015f, aVar3.f389016g);
            }
        }));
        if (jSONObject.optBoolean("useHttpdnsRetry", false)) {
            m2.j("MicroMsg.BaseCreateRequestTask", "use httpdns retry taskId:%s", str);
        }
        m2.j("MicroMsg.BaseCreateRequestTask", "request requestTaskId:%s,configTimeout: %d,timeout: %d,inputTimeout: %d,url:%s", str, Integer.valueOf(iOptInt), Integer.valueOf(i16), Integer.valueOf(jSONObject.optInt("timeout", 0)), strOptString);
        if (qVar == null) {
            b(lVar, str, "create request error", 600004, null);
        } else if (z16) {
            qVar.g(lVar, i16, jSONObject, mapG, aVar2.f268704q, bVar, str, e.NAME);
        } else {
            m2.j("MicroMsg.BaseCreateRequestTask", "debug type, do not verify domains", null);
            qVar.g(lVar, i16, jSONObject, mapG, null, bVar, str, e.NAME);
        }
    }

    @Override // c41.m
    public String getTaskId() {
        return ((a0) s.f268854a.f268857a).f268714a.incrementAndGet() + "";
    }
}
