package j61;

import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f277520d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f277521e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f277522f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f277523g;

    public k(l lVar, t8 t8Var, int i16, JSONObject jSONObject) {
        this.f277523g = lVar;
        this.f277520d = t8Var;
        this.f277521e = i16;
        this.f277522f = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        t8 t8Var = this.f277520d;
        u2 currentPage = t8Var.getRuntime().d0().getCurrentPage();
        boolean z16 = currentPage instanceof com.tencent.mm.plugin.appbrand.page.x1;
        l lVar = this.f277523g;
        int i16 = this.f277521e;
        if (!z16) {
            t8Var.a(i16, lVar.o("fail:not TabBar page"));
        } else {
            ((com.tencent.mm.plugin.appbrand.page.x1) currentPage).getTabBar().d(this.f277522f.optBoolean("animation", true));
            t8Var.a(i16, lVar.o("ok"));
        }
    }
}
