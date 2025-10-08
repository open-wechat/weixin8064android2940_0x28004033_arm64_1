package ra1;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.List;

/* loaded from: classes6.dex */
public final class u {
    public u(kotlin.jvm.internal.i iVar) {
    }

    public final z0 a(long j16, ta1.g openMaterialScene, Context context, i1 bottomSheet, AppBrandOpenMaterialCollection openMaterialCollection, v0 v0Var, c1 c1Var) {
        z0 e1Var;
        kotlin.jvm.internal.o.g(openMaterialScene, "openMaterialScene");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        kotlin.jvm.internal.o.g(openMaterialCollection, "openMaterialCollection");
        boolean zA = w.a(context);
        z0 z0Var = z0.R0;
        if (!zA) {
            m2.j("MicroMsg.AppBrand.BottomSheetEnhanceLogic", "create, context is invalid, use dummy", null);
            return z0Var;
        }
        c1 c1Var2 = c1.f343726a;
        boolean z16 = true;
        List appBrandOpenMaterialDetailModels = openMaterialCollection.f81210g;
        if (bottomSheet.I1 == 0) {
            List appBrandOpenMaterialModels = openMaterialCollection.f81209f;
            kotlin.jvm.internal.o.f(appBrandOpenMaterialModels, "appBrandOpenMaterialModels");
            if (!(!appBrandOpenMaterialModels.isEmpty())) {
                kotlin.jvm.internal.o.f(appBrandOpenMaterialDetailModels, "appBrandOpenMaterialDetailModels");
                if (!(!appBrandOpenMaterialDetailModels.isEmpty())) {
                    z16 = false;
                }
            }
            if (!z16) {
                m2.j("MicroMsg.AppBrand.BottomSheetEnhanceLogic", "create, can not enhance, use dummy", null);
                return z0Var;
            }
            m2.j("MicroMsg.AppBrand.BottomSheetEnhanceLogic", "create, create GridBottomSheetEnhanceLogic", null);
            e1Var = new r0(j16, openMaterialScene, context, bottomSheet, openMaterialCollection, v0Var, c1Var == null ? c1Var2 : c1Var);
        } else {
            kotlin.jvm.internal.o.f(appBrandOpenMaterialDetailModels, "appBrandOpenMaterialDetailModels");
            if (!(true ^ appBrandOpenMaterialDetailModels.isEmpty())) {
                m2.j("MicroMsg.AppBrand.BottomSheetEnhanceLogic", "create, can not enhance, use dummy", null);
                return z0Var;
            }
            m2.j("MicroMsg.AppBrand.BottomSheetEnhanceLogic", "create, create ListBottomSheetEnhanceLogic", null);
            e1Var = new e1(j16, openMaterialScene, context, bottomSheet, openMaterialCollection, v0Var, c1Var == null ? c1Var2 : c1Var);
        }
        return e1Var;
    }
}
