package bq4;

import android.content.Context;
import android.os.Looper;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialModel;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.pluginsdk.model.d2;
import com.tencent.mm.pluginsdk.ui.otherway.e0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import ph5.p0;
import ra1.a1;
import rd5.t0;

/* loaded from: classes6.dex */
public final class u extends b implements a1 {

    /* renamed from: e, reason: collision with root package name */
    public final String f17456e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(d2 params, a aVar) {
        super(params, aVar);
        kotlin.jvm.internal.o.g(params, "params");
        this.f17456e = "MicroMsg.OpenWayControllerMiniProgram";
    }

    @Override // ra1.a1
    public void a(boolean z16, AppBrandOpenMaterialCollection openMaterialCollection) {
        kotlin.jvm.internal.o.g(openMaterialCollection, "openMaterialCollection");
        String str = this.f17456e;
        if (!z16) {
            m2.e(str, "onOpenMaterialsGot: failed, mimeType: " + this.f17411c + ", path: " + this.f17412d, null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<AppBrandOpenMaterialDetailModel> appBrandOpenMaterialDetailModels = openMaterialCollection.f81210g;
        kotlin.jvm.internal.o.f(appBrandOpenMaterialDetailModels, "appBrandOpenMaterialDetailModels");
        if (!appBrandOpenMaterialDetailModels.isEmpty()) {
            kotlin.jvm.internal.o.f(appBrandOpenMaterialDetailModels, "appBrandOpenMaterialDetailModels");
            for (AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel : appBrandOpenMaterialDetailModels) {
                com.tencent.mm.pluginsdk.ui.otherway.u uVar = new com.tencent.mm.pluginsdk.ui.otherway.u();
                uVar.f180579e = appBrandOpenMaterialDetailModel;
                arrayList.add(uVar);
            }
        } else {
            List<AppBrandOpenMaterialModel> appBrandOpenMaterialModels = openMaterialCollection.f81209f;
            kotlin.jvm.internal.o.f(appBrandOpenMaterialModels, "appBrandOpenMaterialModels");
            if (!appBrandOpenMaterialModels.isEmpty()) {
                kotlin.jvm.internal.o.f(appBrandOpenMaterialModels, "appBrandOpenMaterialModels");
                for (AppBrandOpenMaterialModel appBrandOpenMaterialModel : appBrandOpenMaterialModels) {
                    com.tencent.mm.pluginsdk.ui.otherway.u uVar2 = new com.tencent.mm.pluginsdk.ui.otherway.u();
                    String str2 = appBrandOpenMaterialModel.f81220d;
                    int i16 = appBrandOpenMaterialModel.f81221e;
                    String str3 = appBrandOpenMaterialModel.f81222f;
                    String str4 = appBrandOpenMaterialModel.f81223g;
                    String str5 = appBrandOpenMaterialModel.f81224h;
                    p0 p0Var = p0.f327427d;
                    uVar2.f180579e = new AppBrandOpenMaterialDetailModel(str2, i16, str3, str4, str5, p0Var, 0.0f, "", false, "", p0Var);
                    arrayList.add(uVar2);
                }
            }
        }
        m2.j(str, "get openway count: " + arrayList.size(), null);
        a aVar = this.f17410b;
        if (aVar != null) {
            aVar.a(arrayList);
        }
    }

    @Override // bq4.b
    public void b() {
        MaterialModel materialModel;
        String str = this.f17411c;
        boolean zB = kotlin.jvm.internal.o.b(str, "text/html");
        String str2 = this.f17412d;
        if (zB) {
            if (str2 == null) {
                str2 = "";
            }
            materialModel = new MaterialModel("text/html", "html", str2);
        } else {
            if (str == null) {
                str = "";
            }
            String str3 = this.f17409a.f178980c;
            if (str3 == null) {
                str3 = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            materialModel = new MaterialModel(str, str3, str2);
        }
        m4 m4Var = (m4) n0.c(m4.class);
        if (m4Var != null) {
            ((ra1.p) m4Var).ma(materialModel, this);
        }
    }

    @Override // bq4.b
    public void c(Context context, com.tencent.mm.pluginsdk.ui.otherway.u info) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(info, "info");
        AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel = info.f180579e;
        if (appBrandOpenMaterialDetailModel != null) {
            m2.j(this.f17456e, "tryLaunchAppBrand, appId: " + appBrandOpenMaterialDetailModel.f81213d.f81220d + ", versionType: " + appBrandOpenMaterialDetailModel.f81213d.f81221e + ", enterPath: " + appBrandOpenMaterialDetailModel.f81213d.f81222f, null);
            b5 b5Var = (b5) n0.c(b5.class);
            a aVar = this.f17410b;
            if (aVar != null) {
                ((com.tencent.mm.pluginsdk.ui.otherway.t) aVar).i();
            }
            if (b5Var == null) {
                m2.s(this.f17456e, "tryLaunchAppBrand, appBrandLauncher is null", null);
                return;
            }
            e0.f180502a.a(info.b(), this.f17411c);
            t tVar = new t(this, b5Var, context, appBrandOpenMaterialDetailModel);
            if (Looper.getMainLooper() == Looper.myLooper()) {
                tVar.run();
            } else {
                ((t0) t0.f344539d).B(tVar);
            }
        }
    }
}
