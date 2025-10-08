package pt2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.plugin.gallery.picker.view.WxMediaCropLayout;

/* loaded from: classes3.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330644d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ImageCropUI imageCropUI) {
        super(0);
        this.f330644d = imageCropUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (WxMediaCropLayout) this.f330644d.findViewById(R.id.h8y);
    }
}
