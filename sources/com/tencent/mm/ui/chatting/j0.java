package com.tencent.mm.ui.chatting;

import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class j0 implements ra1.a1 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f189637a;

    /* renamed from: b, reason: collision with root package name */
    public final MaterialModel f189638b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.service.m4 f189639c;

    public j0(AppAttachNewDownloadUI appAttachNewDownloadUI, MaterialModel materialModel, com.tencent.mm.plugin.appbrand.service.m4 m4Var) {
        this.f189637a = new WeakReference(appAttachNewDownloadUI);
        this.f189638b = materialModel;
        this.f189639c = m4Var;
    }

    @Override // ra1.a1
    public void a(boolean z16, AppBrandOpenMaterialCollection appBrandOpenMaterialCollection) {
        AppAttachNewDownloadUI appAttachNewDownloadUI = (AppAttachNewDownloadUI) this.f189637a.get();
        if (appAttachNewDownloadUI == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "loadOpenMaterials#onMyOpenMaterialsGot, ui is null", null);
            return;
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "loadOpenMaterials#onMyOpenMaterialsGot, fail", null);
            return;
        }
        appAttachNewDownloadUI.G1 = this.f189638b.f81229f;
        appAttachNewDownloadUI.H1 = appBrandOpenMaterialCollection;
        if (!appAttachNewDownloadUI.N) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "loadOpenMaterials#onMyOpenMaterialsGot, download not finish", null);
            return;
        }
        com.tencent.mm.plugin.appbrand.service.m4 m4Var = this.f189639c;
        m4Var.getClass();
        ra1.a aVar = ra1.n.f343766o;
        boolean zA = aVar.a(appBrandOpenMaterialCollection);
        ta1.g gVar = ta1.g.ATTACH;
        if (zA) {
            ra1.v0 v0Var = appAttachNewDownloadUI.I1;
            if (v0Var != null) {
                v0Var.dead();
            }
            gVar.toString();
            ra1.n.f343767p = gVar;
            ra1.n.f343768q = 1L;
            appAttachNewDownloadUI.I1 = aVar.b(appAttachNewDownloadUI, appAttachNewDownloadUI.K1, appAttachNewDownloadUI.H1, null, null);
            appAttachNewDownloadUI.r7(0);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "loadOpenMaterials#onMyOpenMaterialsGot, can not create", null);
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = appAttachNewDownloadUI.K1;
        if (i1Var != null) {
            ra1.p pVar = (ra1.p) m4Var;
            if (!pVar.Ca(i1Var, appBrandOpenMaterialCollection)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppAttachNewDownloadUI", "loadOpenMaterials#onMyOpenMaterialsGot, not need enhance", null);
                return;
            }
            ra1.z0 z0Var = appAttachNewDownloadUI.J1;
            if (z0Var != null) {
                z0Var.dead();
            }
            appAttachNewDownloadUI.J1 = pVar.da(gVar, appAttachNewDownloadUI, appAttachNewDownloadUI.K1, appAttachNewDownloadUI.H1, appAttachNewDownloadUI.I1, null);
        }
    }
}
