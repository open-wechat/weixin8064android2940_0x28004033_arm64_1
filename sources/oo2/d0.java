package oo2;

import com.tencent.mm.plugin.finder.view.snscover.SnsFinderVideoBackPreview;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsFinderVideoBackPreview f321184d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(SnsFinderVideoBackPreview snsFinderVideoBackPreview) {
        super(3);
        this.f321184d = snsFinderVideoBackPreview;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        SnsFinderVideoBackPreview snsFinderVideoBackPreview = this.f321184d;
        snsFinderVideoBackPreview.getThumbView().setVisibility(8);
        m2.j(snsFinderVideoBackPreview.TAG, "onFrameAvailable", null);
        return oh5.f0.f319900a;
    }
}
