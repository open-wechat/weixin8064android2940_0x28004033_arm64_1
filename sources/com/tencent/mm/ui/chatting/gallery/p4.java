package com.tencent.mm.ui.chatting.gallery;

import android.content.pm.PackageManager;
import android.content.res.Resources;
import java.io.IOException;

/* loaded from: classes3.dex */
public class p4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b5 f189245d;

    public p4(b5 b5Var) {
        this.f189245d = b5Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException, PackageManager.NameNotFoundException, IOException {
        b5 b5Var = this.f189245d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = b5Var.f188811a.f188638g2;
        if (i1Var == null || !i1Var.i()) {
            b5Var.f188811a.d7(2, false);
            return;
        }
        b5Var.f188811a.d9(false);
        if (!b5Var.f188811a.j8() || b5Var.f188811a.G3 == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "scanCode onSuccess, hide enhance bottomSheet", null);
        b5Var.f188811a.G3.n(ra1.y0.HIDE);
    }
}
