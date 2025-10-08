package com.tencent.mm.feature.openmsg.uic;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class o0 extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void I3(AppBrandOpenMaterialCollection appBrandOpenMaterialCollection) {
        m2.j("MicroMsg.OpenMsgAppBrandPreProcessForOpenMaterialUIC", "dispatch collection:" + appBrandOpenMaterialCollection, null);
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.v(new s60.b(appBrandOpenMaterialCollection, null, null, true));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        v60.a aVar;
        ft4.f fVarD3 = D3();
        if (fVarD3 == null || (aVar = (v60.a) fVarD3.getState()) == null) {
            return;
        }
        AppBrandOpenMaterialCollection appBrandOpenMaterialCollectionSa = null;
        if (aVar.f379222m == null) {
            I3(null);
            return;
        }
        m4 m4Var = (m4) bv4.n0.c(m4.class);
        if (m4Var != null) {
            MaterialModel materialModel = aVar.f379222m;
            kotlin.jvm.internal.o.d(materialModel);
            appBrandOpenMaterialCollectionSa = ((ra1.p) m4Var).sa(materialModel);
        }
        I3(appBrandOpenMaterialCollectionSa);
    }
}
