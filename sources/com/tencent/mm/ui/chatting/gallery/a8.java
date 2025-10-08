package com.tencent.mm.ui.chatting.gallery;

import android.os.Looper;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class a8 implements ra1.c1 {

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f188794b;

    /* renamed from: c, reason: collision with root package name */
    public Runnable f188795c = null;

    public a8(ImageGalleryUI imageGalleryUI) {
        this.f188794b = new WeakReference(imageGalleryUI);
    }

    @Override // ra1.c1
    public void a(Runnable runnable) {
        int i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "executeOrDefer", null);
        ImageGalleryUI imageGalleryUI = (ImageGalleryUI) this.f188794b.get();
        if (imageGalleryUI == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "executeOrDefer, ui is null", null);
            return;
        }
        com.tencent.mm.storage.i8 i8VarW = imageGalleryUI.f188641h.w();
        if (i8VarW == null || !i8VarW.isVideo()) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                runnable.run();
                return;
            } else {
                ((rd5.t0) rd5.t0.f344539d).B(runnable);
                return;
            }
        }
        aw0.t2 t2VarG = aw0.b3.g(i8VarW.I0());
        if (t2VarG == null || (i16 = t2VarG.f9972i) == 199 || i16 == 199) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                runnable.run();
                return;
            } else {
                ((rd5.t0) rd5.t0.f344539d).B(runnable);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryUI", "executeOrDefer, video start download and waiting", null);
        imageGalleryUI.I2 = aw0.b3.c(i8VarW.getMsgId(), 4);
        imageGalleryUI.f188641h.V(imageGalleryUI.f188665o.getCurrentItem(), true);
        this.f188795c = runnable;
    }
}
