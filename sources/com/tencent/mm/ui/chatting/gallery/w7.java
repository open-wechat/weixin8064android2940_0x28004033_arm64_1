package com.tencent.mm.ui.chatting.gallery;

import android.content.pm.PackageManager;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class w7 implements ra1.a1 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f189484a;

    /* renamed from: b, reason: collision with root package name */
    public final String f189485b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.service.m4 f189486c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f189487d;

    public w7(ImageGalleryUI imageGalleryUI, String str, com.tencent.mm.plugin.appbrand.service.m4 m4Var, ta1.g gVar, boolean z16) {
        this.f189484a = new WeakReference(imageGalleryUI);
        this.f189485b = str;
        this.f189486c = m4Var;
        this.f189487d = z16;
    }

    @Override // ra1.a1
    public void a(boolean z16, AppBrandOpenMaterialCollection appBrandOpenMaterialCollection) throws PackageManager.NameNotFoundException, IOException {
        ImageGalleryUI imageGalleryUI = (ImageGalleryUI) this.f189484a.get();
        if (imageGalleryUI == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "tryEnhanceBottomSheet#onMyOpenMaterialsGot, ui is null", null);
            return;
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "tryEnhanceBottomSheet#onMyOpenMaterialsGot, fail", null);
            return;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = imageGalleryUI.f188638g2;
        if (i1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "tryEnhanceBottomSheet#onMyOpenMaterialsGot, bottomSheet is null", null);
            return;
        }
        imageGalleryUI.E3 = this.f189485b;
        imageGalleryUI.F3 = appBrandOpenMaterialCollection;
        if (!((ra1.p) this.f189486c).Ca(i1Var, appBrandOpenMaterialCollection)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "tryEnhanceBottomSheet#onMyOpenMaterialsGot, not need enhance", null);
            return;
        }
        n0 n0Var = imageGalleryUI.f188641h;
        ta taVarU = n0Var != null ? n0Var.u() : null;
        if (taVarU == null || ta.f189369d == taVarU) {
            return;
        }
        imageGalleryUI.n9(this.f189487d);
    }
}
