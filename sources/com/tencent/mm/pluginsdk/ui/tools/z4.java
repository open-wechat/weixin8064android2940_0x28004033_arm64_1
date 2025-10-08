package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.pluginsdk.ui.tools.MiniQBReaderUI;
import java.util.List;

/* loaded from: classes6.dex */
public class z4 implements v4 {
    public z4(MiniQBReaderUI.AnonymousClass1 anonymousClass1) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.v4
    public void a(MiniQBReaderUI miniQBReaderUI, com.tencent.mm.plugin.appbrand.service.m4 m4Var, AppBrandOpenMaterialCollection openMaterialCollection) {
        m4Var.getClass();
        kotlin.jvm.internal.o.g(openMaterialCollection, "openMaterialCollection");
        List appBrandOpenMaterialDetailModels = openMaterialCollection.f81210g;
        kotlin.jvm.internal.o.f(appBrandOpenMaterialDetailModels, "appBrandOpenMaterialDetailModels");
        miniQBReaderUI.f180967x = !appBrandOpenMaterialDetailModels.isEmpty();
    }
}
