package pt2;

import android.widget.ImageView;
import com.tencent.mm.plugin.gallery.picker.view.WxMediaCropLayout;

/* loaded from: classes3.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ WxMediaCropLayout f330713d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(WxMediaCropLayout wxMediaCropLayout) {
        super(0);
        this.f330713d = wxMediaCropLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return new ImageView(this.f330713d.getContext());
    }
}
