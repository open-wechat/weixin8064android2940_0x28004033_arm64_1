package x31;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.wexnet.WeXNet;
import com.tencent.mm.wexnet.w;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import v01.m;

/* loaded from: classes6.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f419782d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f419783e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f419784f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f419785g;

    public f(int i16, l lVar, int i17, g gVar) {
        this.f419782d = i16;
        this.f419783e = lVar;
        this.f419784f = i17;
        this.f419785g = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        long sessionPtr;
        boolean z16;
        String str;
        m mVar = (m) n0.c(m.class);
        int i16 = this.f419782d;
        h11.a aVar = (h11.a) mVar;
        synchronized (aVar) {
            m2.j("MicroMsg.AppBrandXNetSessionMgr", "try to release sessionId: " + i16, null);
            if (aVar.f257961e.containsKey(Integer.valueOf(i16))) {
                try {
                    WeXNet.Companion companion = WeXNet.INSTANCE;
                    Object obj = aVar.f257961e.get(Integer.valueOf(i16));
                    o.d(obj);
                    sessionPtr = ((v01.o) obj).getSessionPtr();
                    companion.a();
                } catch (w unused) {
                }
                if (WeXNet.releaseSession(sessionPtr).getSuccess()) {
                    m2.j("MicroMsg.AppBrandXNetSessionMgr", "release sessionId: " + i16 + " success", null);
                    v01.o oVar = (v01.o) aVar.f257961e.get(Integer.valueOf(i16));
                    if (oVar != null) {
                        oVar.expire();
                    }
                    aVar.f257961e.remove(Integer.valueOf(i16));
                    aVar.f257962f.remove(Integer.valueOf(i16));
                    z16 = true;
                } else {
                    m2.j("MicroMsg.AppBrandXNetSessionMgr", "release sessionId: " + i16 + " failed", null);
                }
            }
            z16 = false;
        }
        if (z16) {
            l lVar = this.f419783e;
            int i17 = this.f419784f;
            g gVar = this.f419785g;
            gVar.getClass();
            str = TextUtils.isEmpty(null) ? "ok" : null;
            if (str == null) {
                str = "";
            }
            String str2 = z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i17, gVar.u(str, jSONObject));
            return;
        }
        l lVar2 = this.f419783e;
        int i18 = this.f419784f;
        g gVar2 = this.f419785g;
        gVar2.getClass();
        str = TextUtils.isEmpty(null) ? "fail:session id not exist" : null;
        if (str == null) {
            str = "";
        }
        String str3 = z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 2004011);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        lVar2.a(i18, gVar2.u(str, jSONObject2));
    }
}
