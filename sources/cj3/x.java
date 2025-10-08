package cj3;

import android.view.GestureDetector;
import com.tencent.mm.plugin.recordvideo.ui.WxCropOperationLayout;

/* loaded from: classes3.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ WxCropOperationLayout f24234d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(WxCropOperationLayout wxCropOperationLayout) {
        super(0);
        this.f24234d = wxCropOperationLayout;
    }

    @Override // di5.a
    public Object invoke() {
        WxCropOperationLayout wxCropOperationLayout = this.f24234d;
        return new GestureDetector(wxCropOperationLayout.getContext(), wxCropOperationLayout);
    }
}
