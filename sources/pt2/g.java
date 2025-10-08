package pt2;

import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330642d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ImageCropUI imageCropUI) {
        super(0);
        this.f330642d = imageCropUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f330642d.getIntent().getIntExtra("CropImageMode", 0));
    }
}
