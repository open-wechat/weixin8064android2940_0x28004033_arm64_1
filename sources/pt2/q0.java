package pt2;

import com.tencent.mm.plugin.gallery.picker.view.MMMediaCropLayout;
import com.tencent.mm.pluginsdk.ui.CommonVideoView;

/* loaded from: classes3.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MMMediaCropLayout f330681d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(MMMediaCropLayout mMMediaCropLayout) {
        super(0);
        this.f330681d = mMMediaCropLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return new CommonVideoView(this.f330681d.getContext());
    }
}
