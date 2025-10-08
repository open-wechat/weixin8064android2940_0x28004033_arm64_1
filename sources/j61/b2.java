package j61;

import com.tencent.mm.plugin.appbrand.page.u2;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f277480d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f277481e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f277482f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c2 f277483g;

    public b2(c2 c2Var, t8 t8Var, int i16, JSONObject jSONObject) {
        this.f277483g = c2Var;
        this.f277480d = t8Var;
        this.f277481e = i16;
        this.f277482f = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        t8 t8Var = this.f277480d;
        u2 currentPage = t8Var.getRuntime().d0().getCurrentPage();
        boolean z16 = currentPage instanceof com.tencent.mm.plugin.appbrand.page.x1;
        c2 c2Var = this.f277483g;
        int i16 = this.f277481e;
        if (!z16) {
            t8Var.a(i16, c2Var.o("fail:not TabBar page"));
        } else {
            ((com.tencent.mm.plugin.appbrand.page.x1) currentPage).getTabBar().i(this.f277482f.optBoolean("animation", true));
            t8Var.a(i16, c2Var.o("ok"));
        }
    }
}
