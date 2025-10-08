package oo2;

import com.tencent.mm.plugin.finder.view.snscover.SnsFinderVideoBackPreview;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsFinderVideoBackPreview f321181d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(SnsFinderVideoBackPreview snsFinderVideoBackPreview) {
        super(3);
        this.f321181d = snsFinderVideoBackPreview;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        iw3.i snsCoverReporter;
        ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        SnsFinderVideoBackPreview snsFinderVideoBackPreview = this.f321181d;
        snsFinderVideoBackPreview.getThumbView().setVisibility(8);
        iw3.k kVar = snsFinderVideoBackPreview.snsCoverStatusProvider;
        if (kVar != null && (snsCoverReporter = kVar.getSnsCoverReporter()) != null) {
            ((ow3.a) snsCoverReporter).d();
        }
        m2.j(snsFinderVideoBackPreview.TAG, "onFrameAvailable", null);
        return oh5.f0.f319900a;
    }
}
