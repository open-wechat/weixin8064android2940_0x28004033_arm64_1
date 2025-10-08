package pt2;

import android.widget.ImageView;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes3.dex */
public final class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ImageView f330711d;

    /* renamed from: e */
    public final /* synthetic */ ImageCropUI f330712e;

    public x(ImageView imageView, ImageCropUI imageCropUI) {
        this.f330711d = imageView;
        this.f330712e = imageCropUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView = this.f330711d;
        int width = imageView.getWidth();
        ImageCropUI imageCropUI = this.f330712e;
        if (width == 0 || imageView.getHeight() == 0) {
            pg pgVarA = qg.a(null);
            ImageCropUI.L6(imageCropUI, pgVarA.f196354a, pgVarA.f196355b);
        } else {
            ImageCropUI.L6(imageCropUI, imageView.getWidth(), imageView.getHeight());
        }
        imageView.setVisibility(0);
        imageCropUI.A = true;
        r3 r3Var = imageCropUI.f130089t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }
}
