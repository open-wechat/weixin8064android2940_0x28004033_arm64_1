package v51;

import c41.m;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.nf;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import eo.d0;
import ia1.h;
import ia1.i;
import ia1.j0;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.impl.CronetLibraryLoader;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c implements m {

    /* renamed from: d */
    public final ia1.e f378385d;

    /* renamed from: f */
    public final c41.a f378387f;

    /* renamed from: e */
    public boolean f378386e = false;

    /* renamed from: g */
    public final AtomicBoolean f378388g = new AtomicBoolean(false);

    public c(ia1.e eVar, c41.a aVar) {
        this.f378385d = eVar;
        this.f378387f = aVar;
    }

    public static boolean b(c cVar, l lVar, String str) {
        cVar.getClass();
        AtomicInteger atomicInteger = i.f268752b;
        ia1.f fVarA = h.f268749a.a(lVar.getAppId());
        if (fVarA == null || !fVarA.f268744g.contains(str)) {
            return false;
        }
        m2.j("MicroMsg.BaseCreateDownloadTask", "download abort %s", str);
        return true;
    }

    @Override // c41.m
    public String a() {
        return "downloadTaskId";
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(com.tencent.mm.plugin.appbrand.jsapi.l r27, ia1.a r28, boolean r29, org.json.JSONObject r30, int r31, java.util.Map r32, ia1.d r33, java.lang.String r34) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v51.c.c(com.tencent.mm.plugin.appbrand.jsapi.l, ia1.a, boolean, org.json.JSONObject, int, java.util.Map, ia1.d, java.lang.String):void");
    }

    @Override // c41.m
    public void d(l lVar, JSONObject jSONObject, String str) {
        if (!this.f378388g.getAndSet(true)) {
            if (this.f378385d != null) {
                lVar.getAppId();
                this.f378386e = nf.a(3);
            }
            if (this.f378386e) {
                ia1.a aVar = (ia1.a) lVar.b(ia1.a.class);
                d0.o(CronetLibraryLoader.libraryName());
                if (aVar == null) {
                    m2.e("MicroMsg.BaseCreateDownloadTask", "setupRequestMode config not found, setUserCertVerify false appId(%s)", lVar.getAppId());
                    CronetLogic.setUserCertVerify(false);
                } else {
                    m2.j("MicroMsg.BaseCreateDownloadTask", "setupRequestMode(%b),appId(%s)", Boolean.valueOf(aVar.H), lVar.getAppId());
                    CronetLogic.setUserCertVerify(aVar.H);
                }
            }
        }
        lVar.getAppId();
        a aVar2 = new a(this, jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH), lVar, str);
        ia1.a aVar3 = (ia1.a) lVar.b(ia1.a.class);
        Map mapG = j0.g(jSONObject, aVar3);
        String strOptString = jSONObject.optString("url");
        if (x8.K0(strOptString)) {
            m2.j("MicroMsg.BaseCreateDownloadTask", "url is null", null);
            e(lVar, str, "url is null or nil", 600005);
            return;
        }
        boolean z16 = jSONObject.optBoolean("__skipDomainCheck__") ? false : aVar3.f268695e;
        if (z16 && !j0.x(aVar3.f268707t, strOptString, false)) {
            m2.j("MicroMsg.BaseCreateDownloadTask", "not in domain url %s", strOptString);
            e(lVar, str, "url not in domain list", 600002);
            return;
        }
        if (aVar3.f268703p <= 0) {
            m2.j("MicroMsg.BaseCreateDownloadTask", "maxDownloadConcurrent <= 0 ", null);
        }
        int iOptInt = jSONObject.optInt("timeout", 0);
        if (iOptInt <= 0) {
            iOptInt = j0.n(aVar3, 3);
        }
        if (iOptInt <= 0) {
            iOptInt = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        }
        c(lVar, aVar3, z16, jSONObject, iOptInt, mapG, aVar2, str);
    }

    public void e(l lVar, String str, String str2, int i16) {
        m2.s("MicroMsg.BaseCreateDownloadTask", "sendFailMsg, downloadTaskId = %s, errMsg = %s, errno = %d", str, str2, Integer.valueOf(i16));
        HashMap map = new HashMap();
        map.put("downloadTaskId", str);
        map.put("state", "fail");
        map.put("errno", Integer.valueOf(i16));
        map.put("errMsg", str2);
        String string = new JSONObject(map).toString();
        b bVar = new b();
        bVar.p(lVar);
        bVar.r(string);
        bVar.n(this.f378387f.a(str));
    }

    @Override // c41.m
    public String getTaskId() {
        StringBuilder sb6 = new StringBuilder();
        AtomicInteger atomicInteger = i.f268752b;
        h.f268749a.getClass();
        sb6.append(i.f268752b.incrementAndGet());
        sb6.append("");
        return sb6.toString();
    }
}
