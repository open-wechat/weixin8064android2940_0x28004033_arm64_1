package pt2;

import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330626d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ImageCropUI imageCropUI) {
        super(0);
        this.f330626d = imageCropUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (Button) this.f330626d.findViewById(R.id.h8w);
    }
}
