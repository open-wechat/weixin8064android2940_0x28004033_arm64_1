package ra1;

import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f343715d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.q f343716e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f343717f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f343718g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f343719h;

    public b(n nVar, di5.q qVar, String str, int i16, String str2) {
        this.f343715d = nVar;
        this.f343716e = qVar;
        this.f343717f = str;
        this.f343718g = i16;
        this.f343719h = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = this.f343715d;
        wa1.b bVar = nVar.f343774i;
        if (bVar != null) {
            ((xa1.d) bVar).hide();
        }
        AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel = (AppBrandOpenMaterialDetailModel) this.f343716e.invoke(this.f343717f, Integer.valueOf(this.f343718g), this.f343719h);
        if (appBrandOpenMaterialDetailModel == null) {
            m2.s("MicroMsg.AppBrand.AppBrandOpenMaterialBottomSheet", "launch#buildHybridBottomSheet, openMaterialModel is null", null);
        } else {
            ((va1.f) nVar.f343773h).f(appBrandOpenMaterialDetailModel);
        }
        String str = this.f343717f;
        int i16 = this.f343718g;
        String str2 = this.f343719h;
        nVar.getClass();
        m2.j("MicroMsg.AppBrand.AppBrandOpenMaterialBottomSheet", "tryLaunchAppBrand, appId: " + str + ", versionType: " + i16 + ", enterPath: " + str2, null);
        b5 b5Var = (b5) bv4.n0.c(b5.class);
        if (b5Var == null) {
            m2.s("MicroMsg.AppBrand.AppBrandOpenMaterialBottomSheet", "tryLaunchAppBrand, appBrandLauncher is null", null);
        } else {
            nVar.f343772g.a(new m(b5Var, nVar, str, i16, str2));
        }
    }
}
