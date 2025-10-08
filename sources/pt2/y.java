package pt2;

import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.plugin.gallery.picker.view.WxMediaCropLayout;

/* loaded from: classes3.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageCropUI f330714d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(ImageCropUI imageCropUI) {
        super(0);
        this.f330714d = imageCropUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = ImageCropUI.E;
        ImageCropUI imageCropUI = this.f330714d;
        WxMediaCropLayout wxMediaCropLayoutM6 = imageCropUI.M6();
        wxMediaCropLayoutM6.setVisibility(0);
        wxMediaCropLayoutM6.setShowBorder(false);
        wxMediaCropLayoutM6.f(imageCropUI.N6(), cj3.o.f24219f);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strO6 = imageCropUI.O6();
        kotlin.jvm.internal.o.f(strO6, "access$getImgPath(...)");
        WxMediaCropLayout.g(wxMediaCropLayoutM6, jCurrentTimeMillis, strO6, true, null, imageCropUI.D, 8, null);
        wxMediaCropLayoutM6.j();
        return oh5.f0.f319900a;
    }
}
