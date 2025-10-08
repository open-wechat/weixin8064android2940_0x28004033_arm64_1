package sb0;

import com.tencent.mm.plugin.websearch.webview.BaseWebSearchWebView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f354376d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f354377e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(w1 w1Var, JSONObject jSONObject) {
        super(0);
        this.f354376d = w1Var;
        this.f354377e = jSONObject;
    }

    @Override // di5.a
    public Object invoke() {
        BaseWebSearchWebView baseWebSearchWebView;
        w1 w1Var = this.f354376d;
        ph5.h0.A(w1Var.f354394i, s1.f354372d);
        Iterator it = ((ArrayList) w1Var.f354394i).iterator();
        while (it.hasNext()) {
            g1 g1Var = (g1) it.next();
            g1Var.getClass();
            JSONObject ret = this.f354377e;
            kotlin.jvm.internal.o.g(ret, "ret");
            try {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "onStoreSetData, event->" + ret, null);
                WeakReference weakReference = g1Var.f354309a;
                if (weakReference != null && (baseWebSearchWebView = (BaseWebSearchWebView) weakReference.get()) != null) {
                    vh4.l0.f381858a.a(baseWebSearchWebView, "onLiteAppSetData", ret);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebSearch.ServiceWorkerFeatureService", "onStoreSetData exp:" + e16, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
