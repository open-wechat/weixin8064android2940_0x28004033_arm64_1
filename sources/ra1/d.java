package ra1;

import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class d implements xa1.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.q f343727a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f343728b;

    public d(di5.q qVar, n nVar) {
        this.f343727a = qVar;
        this.f343728b = nVar;
    }

    public void a(String appId, int i16, String enterPath) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(enterPath, "enterPath");
        AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel = (AppBrandOpenMaterialDetailModel) this.f343727a.invoke(appId, Integer.valueOf(i16), enterPath);
        if (appBrandOpenMaterialDetailModel == null) {
            m2.s("MicroMsg.AppBrand.AppBrandOpenMaterialBottomSheet", "onWeAppExposure#buildHybridBottomSheet, openMaterialModel is null", null);
            return;
        }
        ((va1.f) this.f343728b.f343773h).g(appBrandOpenMaterialDetailModel.f81213d);
    }
}
