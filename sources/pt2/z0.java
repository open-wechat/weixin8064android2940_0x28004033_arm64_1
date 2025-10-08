package pt2;

import android.content.Context;
import com.tencent.mm.plugin.gallery.picker.view.WxMediaCropLayout;
import com.tencent.mm.ui.widget.cropview.CropLayout;

/* loaded from: classes3.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ WxMediaCropLayout f330718d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(WxMediaCropLayout wxMediaCropLayout) {
        super(0);
        this.f330718d = wxMediaCropLayout;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f330718d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        CropLayout cropLayout = new CropLayout(context);
        cropLayout.setHasBorder(false);
        cropLayout.setEnableScale(true);
        cropLayout.setEnableFling(true);
        cropLayout.setEnableTouch(true);
        cropLayout.setEnableOverScroll(false);
        return cropLayout;
    }
}
