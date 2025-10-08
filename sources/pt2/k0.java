package pt2;

import android.widget.ImageView;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330668d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(ImageCropUI imageCropUI) {
        super(3);
        this.f330668d = imageCropUI;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String imgPath = (String) obj;
        ImageView imgView = (ImageView) obj2;
        di5.p loadedCallback = (di5.p) obj3;
        kotlin.jvm.internal.o.g(imgPath, "imgPath");
        kotlin.jvm.internal.o.g(imgView, "imgView");
        kotlin.jvm.internal.o.g(loadedCallback, "loadedCallback");
        m2.j("MicroMsg.AvatarCropUI", "enter previewMatting", null);
        ah0.v.J(null, new j0(imgPath, this.f330668d, imgView, loadedCallback));
        return oh5.f0.f319900a;
    }
}
