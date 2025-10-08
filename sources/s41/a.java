package s41;

import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f351731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ze.f f351732e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f351733f;

    public a(h hVar, ze.f fVar, l lVar) {
        this.f351731d = hVar;
        this.f351732e = fVar;
        this.f351733f = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f351731d;
        ze.f fVar = this.f351732e;
        l lVar = this.f351733f;
        synchronized (hVar) {
            j0 j0Var = ((com.tencent.mm.plugin.appbrand.extendplugin.b) fVar).f73600c;
            if (j0Var instanceof t41.b) {
                JSONObject jSONObject = ((com.tencent.mm.plugin.appbrand.extendplugin.b) fVar).f73599b;
                o.f(jSONObject, "getData(...)");
                j0 j0Var2 = ((com.tencent.mm.plugin.appbrand.extendplugin.b) fVar).f73600c;
                o.f(j0Var2, "getJsApi(...)");
                h.r(hVar, lVar, jSONObject, j0Var2, ((com.tencent.mm.plugin.appbrand.extendplugin.b) fVar).f73598a);
            } else if (j0Var instanceof t41.d) {
                JSONObject jSONObject2 = ((com.tencent.mm.plugin.appbrand.extendplugin.b) fVar).f73599b;
                o.f(jSONObject2, "getData(...)");
                j0 j0Var3 = ((com.tencent.mm.plugin.appbrand.extendplugin.b) fVar).f73600c;
                o.f(j0Var3, "getJsApi(...)");
                h.t(hVar, lVar, jSONObject2, j0Var3, ((com.tencent.mm.plugin.appbrand.extendplugin.b) fVar).f73598a);
            } else if (j0Var instanceof t41.c) {
                JSONObject jSONObject3 = ((com.tencent.mm.plugin.appbrand.extendplugin.b) fVar).f73599b;
                o.f(jSONObject3, "getData(...)");
                j0 j0Var4 = ((com.tencent.mm.plugin.appbrand.extendplugin.b) fVar).f73600c;
                o.f(j0Var4, "getJsApi(...)");
                h.s(hVar, lVar, jSONObject3, j0Var4, ((com.tencent.mm.plugin.appbrand.extendplugin.b) fVar).f73598a);
            }
        }
    }
}
