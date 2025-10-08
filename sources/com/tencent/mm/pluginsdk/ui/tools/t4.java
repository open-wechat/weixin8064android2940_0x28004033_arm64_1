package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class t4 implements v4 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f181440a;

    public t4(com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f181440a = new WeakReference(i1Var);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.v4
    public void a(MiniQBReaderUI miniQBReaderUI, com.tencent.mm.plugin.appbrand.service.m4 m4Var, AppBrandOpenMaterialCollection appBrandOpenMaterialCollection) {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = (com.tencent.mm.ui.widget.dialog.i1) this.f181440a.get();
        if (i1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "tryEnhanceBottomSheet#run, bottomSheet is null", null);
            return;
        }
        ra1.p pVar = (ra1.p) m4Var;
        if (!pVar.Ca(i1Var, appBrandOpenMaterialCollection)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "tryEnhanceBottomSheet#run, not need enhance", null);
            return;
        }
        ra1.z0 z0Var = miniQBReaderUI.M;
        if (z0Var != null) {
            z0Var.dead();
        }
        miniQBReaderUI.M = pVar.da(ta1.g.ATTACH, miniQBReaderUI, i1Var, appBrandOpenMaterialCollection, null, null);
    }
}
