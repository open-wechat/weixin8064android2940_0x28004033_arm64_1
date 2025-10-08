package com.tencent.mm.feature.openmsg.uic;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes6.dex */
public final class b extends ob3.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void I3(AppBrandOpenMaterialCollection appBrandOpenMaterialCollection, List list) {
        m2.j("MicroMsg.OpenMsgAppBrandMultiSelectPreProcessUIC", "dispatch collection:" + appBrandOpenMaterialCollection, null);
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.v(new s60.b(appBrandOpenMaterialCollection, null, list, true));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new a(this));
        }
    }
}
