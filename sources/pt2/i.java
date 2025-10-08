package pt2;

import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330649d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(ImageCropUI imageCropUI) {
        super(0);
        this.f330649d = imageCropUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) this.f330649d.findViewById(R.id.h91);
    }
}
