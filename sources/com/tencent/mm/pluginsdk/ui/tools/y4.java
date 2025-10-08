package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.pluginsdk.ui.tools.MiniQBReaderUI;

/* loaded from: classes6.dex */
public class y4 implements v4 {
    public y4(MiniQBReaderUI.AnonymousClass1 anonymousClass1) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.v4
    public void a(MiniQBReaderUI miniQBReaderUI, com.tencent.mm.plugin.appbrand.service.m4 m4Var, AppBrandOpenMaterialCollection appBrandOpenMaterialCollection) {
        ra1.v0 v0Var = miniQBReaderUI.L;
        if (v0Var != null) {
            v0Var.dead();
        }
        m4Var.getClass();
        ra1.a aVar = ra1.n.f343766o;
        ta1.g gVar = ta1.g.ATTACH;
        gVar.toString();
        ra1.n.f343767p = gVar;
        ra1.v0 v0VarB = aVar.b(miniQBReaderUI, null, appBrandOpenMaterialCollection, null, miniQBReaderUI.N);
        miniQBReaderUI.L = v0VarB;
        v0VarB.h(new x4(this, miniQBReaderUI));
        miniQBReaderUI.L.show();
    }
}
