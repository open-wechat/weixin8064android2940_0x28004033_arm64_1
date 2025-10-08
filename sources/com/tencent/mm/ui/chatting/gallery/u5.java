package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.plugin.scanner.MultiCodeMaskView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class u5 implements com.tencent.mm.plugin.scanner.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f189388a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189389b;

    public u5(ImageGalleryUI imageGalleryUI, boolean z16) {
        this.f189389b = imageGalleryUI;
        this.f189388a = z16;
    }

    @Override // com.tencent.mm.plugin.scanner.a0
    public void a(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        com.tencent.mm.plugin.scanner.c0 c0Var = com.tencent.mm.plugin.scanner.c0.f149383a;
        ImageGalleryUI imageGalleryUI = this.f189389b;
        int iA = c0Var.a(imageGalleryUI.f188629e, imageGalleryUI.f188637g);
        if (imageGalleryUI.f188665o != null) {
            imageGalleryUI.S7();
            imageGalleryUI.f188686t1.c(iA, arrayList3, arrayList, arrayList2, imageGalleryUI.f188665o.getMeasuredHeight());
        } else {
            imageGalleryUI.S7();
            MultiCodeMaskView multiCodeMaskView = imageGalleryUI.f188686t1;
            imageGalleryUI.S7();
            multiCodeMaskView.c(iA, arrayList3, arrayList, arrayList2, imageGalleryUI.f188686t1.getRootView().getHeight());
        }
        imageGalleryUI.Q8(false);
        c0Var.d(imageGalleryUI.O2.longValue(), arrayList3.size(), arrayList.size(), imageGalleryUI.f188637g ? 11 : 10, "");
        if (arrayList.size() > 1) {
            c0Var.c(imageGalleryUI.O2.longValue(), 11, arrayList3, null, imageGalleryUI.P2.longValue(), this.f189388a, iA);
        }
    }

    @Override // com.tencent.mm.plugin.scanner.a0
    public void b(ImageQBarDataBean imageQBarDataBean, ArrayList arrayList) {
        String str = imageQBarDataBean.f149281d;
        ImageGalleryUI imageGalleryUI = this.f189389b;
        imageGalleryUI.f188652k2 = str;
        imageGalleryUI.f188660m2.b(imageGalleryUI.f188646i2, imageQBarDataBean, imageGalleryUI.f188639g3);
        com.tencent.mm.plugin.scanner.c0 c0Var = com.tencent.mm.plugin.scanner.c0.f149383a;
        c0Var.d(imageGalleryUI.O2.longValue(), imageGalleryUI.f188646i2.f448151a.size(), 0, imageGalleryUI.f188637g ? 11 : 10, "");
        c0Var.c(imageGalleryUI.O2.longValue(), 1, imageGalleryUI.f188646i2.f448151a, imageQBarDataBean, imageGalleryUI.P2.longValue(), this.f189388a, c0Var.a(imageGalleryUI.f188629e, imageGalleryUI.f188637g));
    }
}
