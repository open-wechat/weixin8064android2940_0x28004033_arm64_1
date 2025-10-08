package pk1;

import com.tencent.mm.plugin.appbrand.jsruntime.r;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kh4.d0;
import kh4.e0;
import kh4.g0;
import kh4.h0;
import kh4.k0;
import kh4.l0;
import kh4.x0;
import kh4.y;
import kotlin.jvm.internal.o;
import lh4.z;
import org.json.JSONObject;
import rd5.t0;
import rk1.k;
import wk5.i0;

/* loaded from: classes6.dex */
public final class j extends z {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f327976i = 0;

    /* renamed from: c, reason: collision with root package name */
    public r f327977c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f327978d;

    /* renamed from: e, reason: collision with root package name */
    public final x0 f327979e = new x0(1477);

    /* renamed from: f, reason: collision with root package name */
    public final h0 f327980f = new h0(1696, g0.f289517f);

    /* renamed from: g, reason: collision with root package name */
    public final String f327981g = "__Game_Prefetcher_FakeAppId";

    /* renamed from: h, reason: collision with root package name */
    public final String f327982h = "GameWebPrefetcher";

    static {
        new d(null);
        m2.j("MicroMsg.GameWebPrefetcherJsEngineInterceptor", "initGameWebPrefetcherJsEngineInterceptor open: true", null);
    }

    @Override // lh4.z
    public boolean a(int i16, String str, l onCompleted) {
        o.g(onCompleted, "onCompleted");
        if (i16 != 2) {
            return false;
        }
        if (this.f327977c != null) {
            onCompleted.invoke(Boolean.TRUE);
            return true;
        }
        this.f327977c = c().F0();
        String contextName = this.f327982h;
        String appId = this.f327981g;
        x0 x0Var = this.f327979e;
        h0 h0Var = this.f327980f;
        m2.j("MicroMsg.GameWebPrefetcherJsEngineInterceptor", "initJsContext for game", null);
        r rVar = this.f327977c;
        if (rVar == null) {
            m2.e("MicroMsg.GameWebPrefetcherJsEngineInterceptor", "initJsContext not created", null);
            onCompleted.invoke(Boolean.FALSE);
            return true;
        }
        try {
            a aVar = new a(new e());
            r rVar2 = this.f327977c;
            o.d(rVar2);
            aVar.a(rVar2);
            x0Var.a(new k0());
            h0Var.a(new d0());
            try {
                rVar.setJsExceptionHandler(new g(rVar, this));
            } catch (Exception e16) {
                m2.n("MicroMsg.GameWebPrefetcherJsEngineInterceptor", e16, "setJsExceptionHandler", new Object[0]);
                h0Var.a(new kh4.z());
                String message = e16.getMessage();
                ql3.f.INSTANCE.c(20821, appId, contextName, message != null ? i0.s(message, ',', '.', false, 4, null) : null);
                onCompleted.invoke(Boolean.FALSE);
            }
            k kVar = k.f346744f;
            o.g(appId, "appId");
            o.g(contextName, "contextName");
            rk1.j.f346742g = appId;
            rk1.j.f346743h = contextName;
            r rVar3 = this.f327977c;
            o.d(rVar3);
            k.h(rVar3, str, new i(this, onCompleted), h0Var);
            x0Var.a(new l0());
            h0Var.a(new e0());
            return true;
        } catch (Exception e17) {
            x0Var.a(new kh4.i0());
            h0Var.a(new y());
            String message2 = e17.getMessage();
            ql3.f.INSTANCE.c(20821, appId, contextName, message2 != null ? i0.s(message2, ',', '.', false, 4, null) : null);
            onCompleted.invoke(Boolean.FALSE);
            return true;
        }
    }

    @Override // lh4.z
    public boolean b(String str, String str2, String event, String str3) {
        o.g(event, "event");
        if (!(str == null || str.length() == 0)) {
            return false;
        }
        if ((str2 == null || vk4.i.i(str2)) ? false : true) {
            return false;
        }
        if (!this.f327978d) {
            m2.e("MicroMsg.GameWebPrefetcherJsEngineInterceptor", "dispatchEvent jsContext not init url: " + str2 + ", event: " + event, null);
            return false;
        }
        if (o.b(event, "urlExposed")) {
            ((t0) t0.f344539d).h(new c(new f(this, str2)), "MicroMsg.GameWebPrefetcherJsEngineInterceptor");
            return true;
        }
        if (str3 == null) {
            str3 = "";
        }
        JSONObject jSONObject = new JSONObject(str3);
        vc.l lVar = rk1.j.f346741f;
        if (lVar != null) {
            lVar.f380920c.a(new vc.d(event, jSONObject));
        }
        return true;
    }
}
