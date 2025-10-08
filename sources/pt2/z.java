package pt2;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes3.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageCropUI f330716d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f330717e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(ImageCropUI imageCropUI, Bitmap bitmap) {
        super(0);
        this.f330716d = imageCropUI;
        this.f330717e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = ImageCropUI.E;
        ImageCropUI imageCropUI = this.f330716d;
        ImageView imageViewQ6 = imageCropUI.Q6();
        imageViewQ6.setVisibility(0);
        imageViewQ6.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageViewQ6.setImageBitmap(this.f330717e);
        imageCropUI.A = true;
        r3 r3Var = imageCropUI.f130089t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        return oh5.f0.f319900a;
    }
}
