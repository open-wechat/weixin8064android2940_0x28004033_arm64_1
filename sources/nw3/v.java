package nw3;

import com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsVideoBackPreview f314909d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(SnsVideoBackPreview snsVideoBackPreview) {
        super(1);
        this.f314909d = snsVideoBackPreview;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$createVideoLayout$1$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$createVideoLayout$1$2");
        SnsVideoBackPreview snsVideoBackPreview = this.f314909d;
        SnsVideoBackPreview.access$getThumbView(snsVideoBackPreview).setVisibility(0);
        MMTPEffectVideoLayout mMTPEffectVideoLayoutAccess$getPlayView$p = SnsVideoBackPreview.access$getPlayView$p(snsVideoBackPreview);
        if (mMTPEffectVideoLayoutAccess$getPlayView$p != null) {
            mMTPEffectVideoLayoutAccess$getPlayView$p.setOnFirstFrameAvailable(new u(snsVideoBackPreview));
        }
        m2.j("Finder.SnsVideoBackPreview", "onSurfaceDestroyListener", null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$createVideoLayout$1$2");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$createVideoLayout$1$2");
        return f0Var;
    }
}
