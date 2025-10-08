package pt2;

import android.widget.ImageView;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;

/* loaded from: classes3.dex */
public final class l extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330669d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(ImageCropUI imageCropUI) {
        super(3);
        this.f330669d = imageCropUI;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String mediaPath = (String) obj;
        ImageView imageView = (ImageView) obj2;
        di5.p loadedCallback = (di5.p) obj3;
        kotlin.jvm.internal.o.g(mediaPath, "mediaPath");
        kotlin.jvm.internal.o.g(imageView, "imageView");
        kotlin.jvm.internal.o.g(loadedCallback, "loadedCallback");
        ah0.v.J(null, new k(mediaPath, this.f330669d, imageView, loadedCallback));
        return oh5.f0.f319900a;
    }
}
