package oo2;

import com.tencent.mm.plugin.finder.view.snscover.SnsFinderVideoBackPreview;
import com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsFinderVideoBackPreview f321187d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(SnsFinderVideoBackPreview snsFinderVideoBackPreview) {
        super(1);
        this.f321187d = snsFinderVideoBackPreview;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsFinderVideoBackPreview snsFinderVideoBackPreview = this.f321187d;
        snsFinderVideoBackPreview.getThumbView().setVisibility(0);
        MMTPEffectVideoLayout mMTPEffectVideoLayout = snsFinderVideoBackPreview.playView;
        if (mMTPEffectVideoLayout != null) {
            mMTPEffectVideoLayout.setOnFirstFrameAvailable(new d0(snsFinderVideoBackPreview));
        }
        m2.j(snsFinderVideoBackPreview.TAG, "onSurfaceDestroyListener", null);
        return oh5.f0.f319900a;
    }
}
