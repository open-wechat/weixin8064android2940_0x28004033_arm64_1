package pt2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330672d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(ImageCropUI imageCropUI) {
        super(0);
        this.f330672d = imageCropUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeImageView) this.f330672d.findViewById(R.id.h8z);
    }
}
