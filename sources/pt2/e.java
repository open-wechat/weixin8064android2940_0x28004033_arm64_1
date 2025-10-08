package pt2;

import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330632d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ImageCropUI imageCropUI) {
        super(0);
        this.f330632d = imageCropUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (Button) this.f330632d.findViewById(R.id.h8x);
    }
}
