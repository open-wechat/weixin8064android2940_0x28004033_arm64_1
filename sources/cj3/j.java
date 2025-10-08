package cj3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.WxCropOperationLayout;

/* loaded from: classes3.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ WxCropOperationLayout f24213d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(WxCropOperationLayout wxCropOperationLayout) {
        super(0);
        this.f24213d = wxCropOperationLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return Float.valueOf(this.f24213d.getContext().getResources().getDimension(R.dimen.pa));
    }
}
