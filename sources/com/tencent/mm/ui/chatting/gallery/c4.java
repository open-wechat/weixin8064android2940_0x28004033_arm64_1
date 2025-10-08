package com.tencent.mm.ui.chatting.gallery;

import android.content.pm.PackageManager;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import java.io.IOException;
import wq4.jg3;

/* loaded from: classes3.dex */
public class c4 implements w80.f2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f188842d;

    public c4(ImageGalleryUI imageGalleryUI) {
        this.f188842d = imageGalleryUI;
    }

    @Override // w80.f2
    public void B(String str, jg3 jg3Var) throws PackageManager.NameNotFoundException, IOException {
        ImageQBarDataBean imageQBarDataBean;
        ImageGalleryUI imageGalleryUI = this.f188842d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = imageGalleryUI.f188638g2;
        if (i1Var != null && i1Var.i() && (imageQBarDataBean = imageGalleryUI.f188646i2.f448153c) != null && com.tencent.mm.sdk.platformtools.x8.D0(str, imageQBarDataBean.f149281d)) {
            imageGalleryUI.d9(false);
        }
        imageGalleryUI.f188646i2.f448153c = null;
    }
}
