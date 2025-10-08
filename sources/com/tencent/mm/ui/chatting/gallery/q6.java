package com.tencent.mm.ui.chatting.gallery;

import android.content.res.Resources;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class q6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189270d;

    public q6(ImageGalleryUI imageGalleryUI) {
        this.f189270d = imageGalleryUI;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        ImageGalleryUI imageGalleryUI = this.f189270d;
        zx4.t tVar = imageGalleryUI.f188663n2;
        Iterator it = tVar.f448125a.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (tVar.e(iIntValue) == null) {
                tVar.b(iIntValue);
                tVar.i(iIntValue, 4);
            }
        }
        imageGalleryUI.f188663n2.i(4, 1);
        imageGalleryUI.d7(4, false);
    }
}
