package oo2;

import com.tencent.mm.plugin.finder.view.snscover.SnsFinderImageBackView;

/* loaded from: classes2.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsFinderImageBackView f321217d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(SnsFinderImageBackView snsFinderImageBackView) {
        super(0);
        this.f321217d = snsFinderImageBackView;
    }

    @Override // di5.a
    public Object invoke() {
        this.f321217d.getThumbView().setVisibility(0);
        return oh5.f0.f319900a;
    }
}
