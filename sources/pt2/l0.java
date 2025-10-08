package pt2;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;

/* loaded from: classes3.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330670d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(ImageCropUI imageCropUI) {
        super(0);
        this.f330670d = imageCropUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f330670d.findViewById(R.id.h92);
    }
}
