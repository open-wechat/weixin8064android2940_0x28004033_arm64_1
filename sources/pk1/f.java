package pk1;

import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.b4;
import com.tencent.mm.sdk.platformtools.m2;
import fl1.o;
import kotlin.jvm.internal.q;
import lh4.y;
import oh5.f0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vc.l;

/* loaded from: classes6.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j f327968d;

    /* renamed from: e */
    public final /* synthetic */ String f327969e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(j jVar, String str) {
        super(0);
        this.f327968d = jVar;
        this.f327969e = str;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        this.f327968d.getClass();
        String str = this.f327969e;
        if (str != null) {
            o oVar = new o(str, com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.i(str, false), y.N, p2.f89037c, null, null, null, null, false, null, null, 2032, null);
            oVar.d();
            oVar.f();
            oVar.n();
            if (b4.a(oVar.f(), oVar.n())) {
                m2.j("MicroMsg.GameWebPrefetcherJsEngineInterceptor", "[game-web-prefetch] onUrlExposed cache expired", null);
                g0.INSTANCE.c(21075, 500, str, "", 3, 0);
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(str);
                jSONObject.put("pageUrlList", jSONArray);
                l lVar = rk1.j.f346741f;
                if (lVar != null) {
                    lVar.f380920c.a(new vc.d("urlExposed", jSONObject));
                }
            }
        }
        return f0.f319900a;
    }
}
