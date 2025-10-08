package ra1;

import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.OpenMaterialJsBridge;
import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.OpenMaterialWebView;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.List;

/* loaded from: classes6.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OpenMaterialJsBridge f343749d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f343750e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ OpenMaterialWebView f343751f;

    public j(OpenMaterialJsBridge openMaterialJsBridge, n nVar, OpenMaterialWebView openMaterialWebView) {
        this.f343749d = openMaterialJsBridge;
        this.f343750e = nVar;
        this.f343751f = openMaterialWebView;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        ni4.c cVarF = o1.f(7);
        if (cVarF == null) {
            m2.s("MicroMsg.AppBrand.AppBrandOpenMaterialBottomSheet", "loadDataAsync, openMaterialTemplate is null", null);
            return;
        }
        String str = cVarF.l() + "/app.html";
        byte[] bArrO = w6.O(str, 0, -1);
        if (bArrO != null) {
            if (!(bArrO.length == 0)) {
                OpenMaterialJsBridge openMaterialJsBridge = this.f343749d;
                ta1.g gVar = ((va1.f) this.f343750e.f343773h).f380531b;
                kotlin.jvm.internal.o.f(gVar, "getOpenMaterialScene(...)");
                List<? extends AppBrandOpenMaterialDetailModel> appBrandOpenMaterialDetailModels = this.f343750e.f343771f.f81210g;
                kotlin.jvm.internal.o.f(appBrandOpenMaterialDetailModels, "appBrandOpenMaterialDetailModels");
                ((rd5.t0) rd5.t0.f344539d).B(new i(this.f343751f, "file://" + str, openMaterialJsBridge.attachMyOpenMaterials2Template(bArrO, gVar, appBrandOpenMaterialDetailModels)));
                return;
            }
        }
        m2.s("MicroMsg.AppBrand.AppBrandOpenMaterialBottomSheet", "loadDataAsync, rawHtmlContent is empty", null);
    }
}
