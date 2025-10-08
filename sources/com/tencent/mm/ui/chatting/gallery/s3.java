package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class s3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t3 f189320d;

    public s3(t3 t3Var) {
        this.f189320d = t3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iO = rg0.j1.d().o();
        t3 t3Var = this.f189320d;
        if (iO != 6 && rg0.j1.d().o() != 4) {
            ImageGalleryUI imageGalleryUI = t3Var.f189356d;
            if (imageGalleryUI.F2 == 1) {
                tw4.e1.r(imageGalleryUI, imageGalleryUI.getString(R.string.f46471wu), "");
                ImageGalleryUI imageGalleryUI2 = t3Var.f189356d;
                imageGalleryUI2.q7(false);
                imageGalleryUI2.U2.a(2);
                return;
            }
            return;
        }
        ImageGalleryUI imageGalleryUI3 = t3Var.f189356d;
        if (imageGalleryUI3.f188641h == null) {
            return;
        }
        int iA7 = imageGalleryUI3.A7();
        ImageGalleryUI imageGalleryUI4 = t3Var.f189356d;
        com.tencent.mm.storage.i8 i8VarY = imageGalleryUI4.f188641h.y(iA7);
        if (i8VarY == null || !i8VarY.P2()) {
            return;
        }
        if (imageGalleryUI4.f188641h.v() == null) {
            imageGalleryUI4.f188641h.v().d();
        }
        ga gaVarV = imageGalleryUI4.f188641h.v();
        gaVarV.d();
        if (gaVarV.f188967q.getVisibility() != 0) {
            ga gaVarV2 = imageGalleryUI4.f188641h.v();
            gaVarV2.d();
            if (gaVarV2.f188975y.getVisibility() != 0) {
                return;
            }
        }
        n0 n0Var = imageGalleryUI4.f188641h;
        n0Var.f189148p.z(n0Var.y(iA7), iA7);
    }
}
