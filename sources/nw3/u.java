package nw3;

import com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class u extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsVideoBackPreview f314908d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(SnsVideoBackPreview snsVideoBackPreview) {
        super(3);
        this.f314908d = snsVideoBackPreview;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$createVideoLayout$1$2$1");
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$createVideoLayout$1$2$1");
        SnsVideoBackPreview.access$getThumbView(this.f314908d).setVisibility(8);
        m2.j("Finder.SnsVideoBackPreview", "onFrameAvailable", null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$createVideoLayout$1$2$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsVideoBackPreview$createVideoLayout$1$2$1");
        return f0Var;
    }
}
