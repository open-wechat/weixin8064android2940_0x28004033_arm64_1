package d74;

import com.tencent.mm.plugin.thumbplayer.view.MMTPVideoLayout;
import com.tencent.mm.plugin.thumbplayer.view.MMThumbPlayerTextureView;

/* loaded from: classes10.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ MMTPVideoLayout f208628d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(MMTPVideoLayout mMTPVideoLayout) {
        super(1);
        this.f208628d = mMTPVideoLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Number) obj).longValue();
        int i16 = MMTPVideoLayout.f164547p;
        MMTPVideoLayout mMTPVideoLayout = this.f208628d;
        MMThumbPlayerTextureView textureView = mMTPVideoLayout.getTextureView();
        if (textureView != null) {
            textureView.setAlpha(1.0f);
        }
        di5.l onFrameAvailable = mMTPVideoLayout.getOnFrameAvailable();
        if (onFrameAvailable != null) {
            onFrameAvailable.invoke(mMTPVideoLayout.f164552h);
        }
        return oh5.f0.f319900a;
    }
}
