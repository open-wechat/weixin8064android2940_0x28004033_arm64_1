package pt2;

import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.plugin.gallery.picker.view.WxMediaCropLayout;

/* loaded from: classes3.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxMediaCropLayout f330703d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageCropUI f330704e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(WxMediaCropLayout wxMediaCropLayout, ImageCropUI imageCropUI) {
        super(0);
        this.f330703d = wxMediaCropLayout;
        this.f330704e = imageCropUI;
    }

    @Override // di5.a
    public Object invoke() {
        WxMediaCropLayout wxMediaCropLayout = this.f330703d;
        wxMediaCropLayout.post(new u(wxMediaCropLayout, this.f330704e));
        wxMediaCropLayout.postInvalidate();
        return oh5.f0.f319900a;
    }
}
