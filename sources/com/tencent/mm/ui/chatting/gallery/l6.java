package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanTranslationResultEvent;
import com.tencent.mm.ui.chatting.gallery.ImageGalleryUI;
import dl.ct;

/* loaded from: classes3.dex */
public class l6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanTranslationResultEvent f189099d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI.AnonymousClass68 f189100e;

    public l6(ImageGalleryUI.AnonymousClass68 anonymousClass68, ScanTranslationResultEvent scanTranslationResultEvent) {
        this.f189100e = anonymousClass68;
        this.f189099d = scanTranslationResultEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (ImageGalleryUI.this.B2 == this.f189099d.f52085g.f212513a) {
            ImageGalleryUI.this.q7(false);
            ct ctVar = this.f189099d.f52085g;
            if (ctVar.f212515c) {
                if (com.tencent.mm.vfs.w6.k(ctVar.f212516d)) {
                    n0 n0Var = ImageGalleryUI.this.f188641h;
                    if (n0Var != null) {
                        n0Var.S(n0Var.w(), true, ImageGalleryUI.this.M3);
                        ImageGalleryUI imageGalleryUI = ImageGalleryUI.this;
                        imageGalleryUI.Z6(imageGalleryUI.f188641h.w(), true);
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageGalleryUI", "adapter is null, fail to set translate status.", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageGalleryUI", "trans result path %s not exist!", this.f189099d.f52085g.f212516d);
                }
            }
            ImageGalleryUI.this.B2 = 0;
            ImageGalleryUI imageGalleryUI2 = ImageGalleryUI.this;
            tw4.e1.F(imageGalleryUI2, imageGalleryUI2.getString(R.string.iaw), "", false, null);
            ImageGalleryUI.this.U2.a(2);
        }
    }
}
