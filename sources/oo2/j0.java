package oo2;

import com.tencent.mm.plugin.finder.view.snscover.SnsFinderVideoBackPreview;

/* loaded from: classes4.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsFinderVideoBackPreview f321205d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(SnsFinderVideoBackPreview snsFinderVideoBackPreview) {
        super(0);
        this.f321205d = snsFinderVideoBackPreview;
    }

    @Override // di5.a
    public Object invoke() {
        this.f321205d.getThumbView().setVisibility(0);
        return oh5.f0.f319900a;
    }
}
