package oo2;

import com.tencent.mm.plugin.finder.view.snscover.SnsFinderImageBackView;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes4.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsFinderImageBackView f321218d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderObject f321219e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(SnsFinderImageBackView snsFinderImageBackView, FinderObject finderObject) {
        super(0);
        this.f321218d = snsFinderImageBackView;
        this.f321219e = finderObject;
    }

    @Override // di5.a
    public Object invoke() {
        this.f321218d.resetBanner(this.f321219e);
        return oh5.f0.f319900a;
    }
}
