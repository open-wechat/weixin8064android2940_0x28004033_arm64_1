package cj3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.WxCropOperationLayout;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ WxCropOperationLayout f24224d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(WxCropOperationLayout wxCropOperationLayout) {
        super(0);
        this.f24224d = wxCropOperationLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf((int) this.f24224d.getContext().getResources().getDimension(R.dimen.d7));
    }
}
