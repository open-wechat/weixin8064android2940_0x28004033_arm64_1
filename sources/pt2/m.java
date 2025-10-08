package pt2;

import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330671d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ImageCropUI imageCropUI) {
        super(0);
        this.f330671d = imageCropUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f330671d.getIntent().getStringExtra("CropImage_ImgPath");
        return stringExtra == null ? "" : stringExtra;
    }
}
