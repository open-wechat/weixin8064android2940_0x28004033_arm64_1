package pt2;

import android.widget.ImageView;
import com.tencent.mm.plugin.gallery.picker.view.MMMediaCropLayout;

/* loaded from: classes3.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MMMediaCropLayout f330677d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(MMMediaCropLayout mMMediaCropLayout) {
        super(0);
        this.f330677d = mMMediaCropLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return new ImageView(this.f330677d.getContext());
    }
}
