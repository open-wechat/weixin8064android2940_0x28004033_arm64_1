package com.tencent.mm.feature.openmsg.uic;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;

/* loaded from: classes6.dex */
public final class d extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void I3(AppBrandOpenMaterialCollection appBrandOpenMaterialCollection, i8 i8Var, MaterialModel materialModel) {
        StringBuilder sb6 = new StringBuilder("dispatch collection:");
        sb6.append(appBrandOpenMaterialCollection);
        sb6.append(" , msgId:");
        sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
        sb6.append(", materialExtension:");
        sb6.append(materialModel != null ? materialModel.f81228e : null);
        sb6.append(", mimeType: ");
        sb6.append(materialModel != null ? materialModel.f81227d : null);
        sb6.append(' ');
        m2.j("MicroMsg.OpenMsgPreProcessUIC", sb6.toString(), null);
        boolean zQ2 = i8Var != null ? i8Var.q2() : true;
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.v(new s60.b(appBrandOpenMaterialCollection, i8Var, null, true ^ zQ2));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new c(this));
        }
    }
}
