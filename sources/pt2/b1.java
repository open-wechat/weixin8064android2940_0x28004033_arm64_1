package pt2;

import android.content.Context;
import com.tencent.mm.plugin.gallery.picker.view.WxMediaCropLayout;
import com.tencent.mm.plugin.recordvideo.ui.WxCropOperationLayout;

/* loaded from: classes3.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ WxMediaCropLayout f330620d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(WxMediaCropLayout wxMediaCropLayout) {
        super(0);
        this.f330620d = wxMediaCropLayout;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f330620d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new WxCropOperationLayout(context);
    }
}
