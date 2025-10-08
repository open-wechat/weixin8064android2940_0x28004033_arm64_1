package pt2;

import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes3.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f330654d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f330655e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f330656f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f330657g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.p f330658h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ImageCropUI f330659i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ImageView imageView, Bitmap bitmap, int i16, int i17, di5.p pVar, ImageCropUI imageCropUI) {
        super(0);
        this.f330654d = imageView;
        this.f330655e = bitmap;
        this.f330656f = i16;
        this.f330657g = i17;
        this.f330658h = pVar;
        this.f330659i = imageCropUI;
    }

    @Override // di5.a
    public Object invoke() {
        ImageView imageView = this.f330654d;
        imageView.setImageBitmap(this.f330655e);
        int i16 = this.f330656f;
        int i17 = this.f330657g;
        imageView.setLayoutParams(new FrameLayout.LayoutParams(i16, i17));
        this.f330658h.invoke(Integer.valueOf(i16), Integer.valueOf(i17));
        ImageCropUI imageCropUI = this.f330659i;
        imageCropUI.A = true;
        r3 r3Var = imageCropUI.f130089t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        return oh5.f0.f319900a;
    }
}
