package pt2;

import android.content.Context;
import com.tencent.mm.plugin.gallery.picker.view.MMMediaCropLayout;
import com.tencent.mm.ui.widget.cropview.CropLayout;

/* loaded from: classes3.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MMMediaCropLayout f330679d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(MMMediaCropLayout mMMediaCropLayout) {
        super(0);
        this.f330679d = mMMediaCropLayout;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f330679d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new CropLayout(context);
    }
}
