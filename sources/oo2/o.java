package oo2;

import com.tencent.mm.plugin.finder.view.snscover.SnsFinderImageBackView;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes4.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsFinderImageBackView f321214d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderObject f321215e;

    public o(SnsFinderImageBackView snsFinderImageBackView, FinderObject finderObject) {
        this.f321214d = snsFinderImageBackView;
        this.f321215e = finderObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsFinderImageBackView snsFinderImageBackView = this.f321214d;
        f fVar = snsFinderImageBackView.finderDetailLoader;
        FinderObject finderObject = this.f321215e;
        fVar.c(finderObject);
        snsFinderImageBackView.setupBannerInfo(finderObject);
        if (snsFinderImageBackView.enablePlay()) {
            snsFinderImageBackView.play();
        }
    }
}
