package ra1;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.List;

/* loaded from: classes6.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public boolean a(AppBrandOpenMaterialCollection openMaterialCollection) {
        kotlin.jvm.internal.o.g(openMaterialCollection, "openMaterialCollection");
        List appBrandOpenMaterialDetailModels = openMaterialCollection.f81210g;
        kotlin.jvm.internal.o.f(appBrandOpenMaterialDetailModels, "appBrandOpenMaterialDetailModels");
        return !appBrandOpenMaterialDetailModels.isEmpty();
    }

    public v0 b(Context context, i1 i1Var, AppBrandOpenMaterialCollection openMaterialCollection, c1 c1Var, w0 w0Var) {
        w0 fVar;
        w0 fVar2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(openMaterialCollection, "openMaterialCollection");
        boolean zA = a(openMaterialCollection);
        v0 v0Var = v0.Q0;
        if (!zA) {
            m2.j("MicroMsg.AppBrand.AppBrandOpenMaterialBottomSheet", "create, can not create, use dummy", null);
            return v0Var;
        }
        if (!w.a(context)) {
            m2.j("MicroMsg.AppBrand.AppBrandOpenMaterialBottomSheet", "create, context is invalid, use dummy", null);
            return v0Var;
        }
        if (((u60.n) ((t60.k) bv4.n0.c(t60.k.class))).isEnable()) {
            if (w0Var == null) {
                long j16 = n.f343768q;
                ta1.g gVar = n.f343767p;
                kotlin.jvm.internal.o.d(gVar);
                fVar2 = new va1.f(j16, gVar, openMaterialCollection, null, 8, null);
            } else {
                fVar2 = w0Var;
            }
            return new o(context, openMaterialCollection, fVar2);
        }
        c1 c1Var2 = c1Var == null ? c1.f343726a : c1Var;
        if (w0Var == null) {
            long j17 = n.f343768q;
            ta1.g gVar2 = n.f343767p;
            kotlin.jvm.internal.o.d(gVar2);
            fVar = new va1.f(j17, gVar2, openMaterialCollection, null, 8, null);
        } else {
            fVar = w0Var;
        }
        return new n(context, i1Var, openMaterialCollection, c1Var2, fVar);
    }
}
