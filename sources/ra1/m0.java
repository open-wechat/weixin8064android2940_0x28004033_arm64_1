package ra1;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialModel;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class m0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b5 f343762d;

    /* renamed from: e */
    public final /* synthetic */ Context f343763e;

    /* renamed from: f */
    public final /* synthetic */ AppBrandOpenMaterialCollection f343764f;

    /* renamed from: g */
    public final /* synthetic */ AppBrandOpenMaterialModel f343765g;

    public m0(b5 b5Var, Context context, AppBrandOpenMaterialCollection appBrandOpenMaterialCollection, AppBrandOpenMaterialModel appBrandOpenMaterialModel) {
        this.f343762d = b5Var;
        this.f343763e = context;
        this.f343764f = appBrandOpenMaterialCollection;
        this.f343765g = appBrandOpenMaterialModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.AppBrand.GridBottomSheetEnhanceLogic", "itemClickAction, launch appBrand", null);
        j11.w0 w0Var = new j11.w0();
        AppBrandOpenMaterialModel appBrandOpenMaterialModel = this.f343765g;
        w0Var.f275952b = appBrandOpenMaterialModel.f81220d;
        w0Var.f275954c = appBrandOpenMaterialModel.f81221e;
        w0Var.f275960f = appBrandOpenMaterialModel.f81222f;
        w0Var.f275967k = com.tencent.mm.plugin.appbrand.jsapi.finder.q0.CTRL_INDEX;
        AppBrandOpenMaterialCollection appBrandOpenMaterialCollection = this.f343764f;
        String mimeType = appBrandOpenMaterialCollection.f81207d.f81227d;
        kotlin.jvm.internal.o.f(mimeType, "mimeType");
        String materialPath = appBrandOpenMaterialCollection.f81207d.f81229f;
        kotlin.jvm.internal.o.f(materialPath, "materialPath");
        w0Var.f275965i = new ta1.e(mimeType, materialPath, null, 0, 12, null);
        ((oc) this.f343762d).Ia(this.f343763e, w0Var);
        sa1.p pVar = sa1.p.f354237b;
        MaterialModel materialModel = appBrandOpenMaterialCollection.f81207d;
        kotlin.jvm.internal.o.f(materialModel, "materialModel");
        ((rd5.t0) rd5.t0.f344539d).j(new sa1.o(materialModel), 5000L);
    }
}
