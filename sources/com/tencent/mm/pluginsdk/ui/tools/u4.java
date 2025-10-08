package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class u4 implements ra1.a1 {

    /* renamed from: a */
    public final WeakReference f181457a;

    /* renamed from: b */
    public final MaterialModel f181458b;

    /* renamed from: c */
    public final com.tencent.mm.plugin.appbrand.service.m4 f181459c;

    /* renamed from: d */
    public final v4 f181460d;

    public u4(MiniQBReaderUI miniQBReaderUI, MaterialModel materialModel, com.tencent.mm.plugin.appbrand.service.m4 m4Var, v4 v4Var) {
        this.f181457a = new WeakReference(miniQBReaderUI);
        this.f181458b = materialModel;
        this.f181459c = m4Var;
        this.f181460d = v4Var;
    }

    @Override // ra1.a1
    public void a(boolean z16, AppBrandOpenMaterialCollection appBrandOpenMaterialCollection) {
        MiniQBReaderUI miniQBReaderUI = (MiniQBReaderUI) this.f181457a.get();
        if (miniQBReaderUI == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "doSomeOpenMaterialTask#onMyOpenMaterialsGo, ui is null", null);
        } else {
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MiniQBReaderUI", "doSomeOpenMaterialTask#onMyOpenMaterialsGot, fail", null);
                return;
            }
            miniQBReaderUI.f180950J = this.f181458b.f81229f;
            miniQBReaderUI.K = appBrandOpenMaterialCollection;
            this.f181460d.a(miniQBReaderUI, this.f181459c, appBrandOpenMaterialCollection);
        }
    }
}
