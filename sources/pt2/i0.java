package pt2;

import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes3.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f330650d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f330651e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageCropUI f330652f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f330653g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(ImageView imageView, Bitmap bitmap, ImageCropUI imageCropUI, di5.p pVar) {
        super(0);
        this.f330650d = imageView;
        this.f330651e = bitmap;
        this.f330652f = imageCropUI;
        this.f330653g = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap = this.f330651e;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(bitmap.getWidth(), bitmap.getHeight());
        ImageView imageView = this.f330650d;
        imageView.setLayoutParams(layoutParams);
        ImageCropUI imageCropUI = this.f330652f;
        imageCropUI.f130095z = bitmap;
        imageView.setImageBitmap(bitmap);
        this.f330653g.invoke(Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
        imageCropUI.A = true;
        r3 r3Var = imageCropUI.f130089t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        return oh5.f0.f319900a;
    }
}
