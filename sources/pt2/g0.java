package pt2;

import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;

/* loaded from: classes3.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330643d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(ImageCropUI imageCropUI) {
        super(0);
        this.f330643d = imageCropUI;
    }

    @Override // di5.a
    public Object invoke() {
        ImageCropUI imageCropUI = this.f330643d;
        String stringExtra = imageCropUI.getIntent().getStringExtra("CropImage_OutputPath");
        if (stringExtra != null) {
            return stringExtra;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(vj0.b.m());
        StringBuilder sb7 = new StringBuilder();
        int i16 = ImageCropUI.E;
        sb7.append(imageCropUI.O6());
        sb7.append(System.currentTimeMillis());
        byte[] bytes = sb7.toString().getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        sb6.append(rj.k.g(bytes));
        sb6.append("_crop.jpg");
        return sb6.toString();
    }
}
