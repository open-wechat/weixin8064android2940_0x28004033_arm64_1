package x51;

import c41.m;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.nf;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import ia1.d0;
import ia1.e0;
import ia1.g0;
import ia1.h0;
import ia1.j0;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import mt4.g;
import org.chromium.net.impl.CronetLibraryLoader;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c implements m {

    /* renamed from: d, reason: collision with root package name */
    public final d0 f420048d;

    /* renamed from: f, reason: collision with root package name */
    public final c41.a f420050f;

    /* renamed from: e, reason: collision with root package name */
    public boolean f420049e = false;

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f420051g = new AtomicBoolean(false);

    public c(d0 d0Var, c41.a aVar) {
        this.f420048d = d0Var;
        this.f420050f = aVar;
    }

    @Override // c41.m
    public String a() {
        return "uploadTaskId";
    }

    public final void b(l lVar, String str, String str2, int i16) {
        m2.s("MicroMsg.BaseCreateUploadTask", "sendFailMsg, uploadTaskId = %s, errMsg = %s, errno = %d", str, str2, Integer.valueOf(i16));
        HashMap map = new HashMap();
        map.put("uploadTaskId", str);
        map.put("state", "fail");
        map.put("errno", Integer.valueOf(i16));
        map.put("errMsg", str2);
        String string = new JSONObject(map).toString();
        b bVar = new b();
        bVar.p(lVar);
        bVar.r(string);
        bVar.n(this.f420050f.a(str));
    }

    @Override // c41.m
    public void d(l lVar, JSONObject jSONObject, String str) {
        ia1.a aVar;
        e0 e0VarA;
        lVar.getAppId();
        if (!this.f420051g.getAndSet(true)) {
            if (this.f420048d != null) {
                lVar.getAppId();
                this.f420049e = nf.a(5);
            }
            if (this.f420049e) {
                ia1.a aVar2 = (ia1.a) lVar.b(ia1.a.class);
                eo.d0.o(CronetLibraryLoader.libraryName());
                if (aVar2 == null) {
                    m2.e("MicroMsg.BaseCreateUploadTask", "setupRequestMode config not found, setUserCertVerify false appId(%s)", lVar.getAppId());
                    CronetLogic.setUserCertVerify(false);
                } else {
                    m2.j("MicroMsg.BaseCreateUploadTask", "setupRequestMode(%b),appId(%s)", Boolean.valueOf(aVar2.H), lVar.getAppId());
                    CronetLogic.setUserCertVerify(aVar2.H);
                }
            }
        }
        String appId = lVar.getAppId();
        String strOptString = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
        if (x8.K0(strOptString)) {
            b(lVar, str, "filePath is null", 600005);
            return;
        }
        r6 absoluteFile = lVar.getFileSystem().getAbsoluteFile(strOptString);
        if (absoluteFile == null || !absoluteFile.m()) {
            m2.e("MicroMsg.BaseCreateUploadTask", "upload appId(%s) tempFilePath(%s), found no real file", lVar.getAppId(), strOptString);
            b(lVar, str, "fail:file doesn't exist", 600005);
            return;
        }
        String strO = absoluteFile.o();
        String strC = g.c(strOptString);
        m2.j("MicroMsg.BaseCreateUploadTask", "upload appId(%s) uploadTaskId(%s)", lVar.getAppId(), str);
        a aVar3 = new a(this, str, strO, lVar);
        ia1.a aVar4 = (ia1.a) lVar.b(ia1.a.class);
        Map mapG = j0.g(jSONObject, aVar4);
        String strOptString2 = jSONObject.optString("url");
        if (x8.K0(strOptString2)) {
            m2.j("MicroMsg.BaseCreateUploadTask", "url is null", null);
            b(lVar, str, "url is null or nil", 600005);
            return;
        }
        boolean z16 = jSONObject.optBoolean("__skipDomainCheck__") ? false : aVar4.f268695e;
        if (z16 && !j0.x(aVar4.f268706s, strOptString2, false)) {
            m2.j("MicroMsg.BaseCreateUploadTask", "not in domain url %s", strOptString2);
            b(lVar, str, "url not in domain list", 600002);
            return;
        }
        if (aVar4.f268702o <= 0) {
            m2.j("MicroMsg.BaseCreateUploadTask", "concurrent <= 0 ", null);
        }
        int iOptInt = jSONObject.optInt("timeout", 0);
        if (iOptInt <= 0) {
            iOptInt = j0.n(aVar4, 2);
        }
        int i16 = iOptInt > 0 ? iOptInt : CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        AtomicInteger atomicInteger = h0.f268750b;
        h0 h0Var = g0.f268748a;
        if (h0Var.a(appId) == null) {
            aVar = aVar4;
            e0 e0Var = new e0(lVar, this.f420049e);
            HashMap map = h0Var.f268751a;
            if (!map.containsKey(appId)) {
                map.put(appId, e0Var);
            }
            e0VarA = e0Var;
        } else {
            aVar = aVar4;
            e0VarA = h0Var.a(appId);
        }
        String strD = wm5.c.d(strOptString);
        if (e0VarA != null) {
            m2.j("MicroMsg.BaseCreateUploadTask", "before do upload, checkDomains = %b, timeout %d, inputTimeout: %d", Boolean.valueOf(z16), Integer.valueOf(i16), Integer.valueOf(jSONObject.optInt("timeout", 0)));
            if (z16) {
                e0VarA.a(i16, strC, strO, jSONObject, mapG, aVar.f268706s, aVar3, str, d.NAME, strD);
            } else {
                e0VarA.a(i16, strC, strO, jSONObject, mapG, null, aVar3, str, d.NAME, strD);
            }
        }
    }

    @Override // c41.m
    public String getTaskId() {
        StringBuilder sb6 = new StringBuilder();
        AtomicInteger atomicInteger = h0.f268750b;
        g0.f268748a.getClass();
        sb6.append(h0.f268750b.incrementAndGet());
        sb6.append("");
        return sb6.toString();
    }
}
