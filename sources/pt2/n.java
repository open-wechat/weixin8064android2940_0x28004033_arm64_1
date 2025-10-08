package pt2;

import android.view.View;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.ui.nk;

/* loaded from: classes3.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f330673d;

    /* renamed from: e */
    public final /* synthetic */ ImageCropUI f330674e;

    public n(View view, ImageCropUI imageCropUI) {
        this.f330673d = view;
        this.f330674e = imageCropUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f330673d.setPadding(0, 0, 0, nk.c(this.f330674e.getContext()));
    }
}
