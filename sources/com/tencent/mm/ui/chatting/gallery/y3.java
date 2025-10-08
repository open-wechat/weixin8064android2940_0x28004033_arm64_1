package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class y3 implements com.tencent.mm.plugin.scanner.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189542a;

    public y3(ImageGalleryUI imageGalleryUI) {
        this.f189542a = imageGalleryUI;
    }

    @Override // com.tencent.mm.plugin.scanner.e0
    public void a(ArrayList arrayList, ImageQBarDataBean imageQBarDataBean, boolean z16) {
        ImageGalleryUI imageGalleryUI = this.f189542a;
        zx4.m0 m0Var = imageGalleryUI.f188660m2;
        if (m0Var != null) {
            imageGalleryUI.f188652k2 = imageQBarDataBean.f149281d;
            m0Var.b(imageGalleryUI.f188646i2, imageQBarDataBean, imageGalleryUI.f188639g3);
        }
        int i16 = z16 ? 1 : 2;
        com.tencent.mm.plugin.scanner.c0 c0Var = com.tencent.mm.plugin.scanner.c0.f149383a;
        c0Var.c(imageGalleryUI.O2.longValue(), i16, arrayList, imageQBarDataBean, imageGalleryUI.P2.longValue(), imageGalleryUI.f188646i2.f448155e, c0Var.a(imageGalleryUI.f188629e, imageGalleryUI.f188637g));
    }

    @Override // com.tencent.mm.plugin.scanner.e0
    public void b(ArrayList arrayList) {
        com.tencent.mm.plugin.scanner.c0 c0Var = com.tencent.mm.plugin.scanner.c0.f149383a;
        ImageGalleryUI imageGalleryUI = this.f189542a;
        c0Var.c(imageGalleryUI.O2.longValue(), 3, arrayList, null, imageGalleryUI.P2.longValue(), imageGalleryUI.f188646i2.f448155e, c0Var.a(imageGalleryUI.f188629e, imageGalleryUI.f188637g));
    }
}
