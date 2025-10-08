package ef2;

import com.tencent.mm.plugin.finder.megavideo.ui.FinderMegaVideoMiniView;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.pluginsdk.ui.k1;
import pp2.k4;
import wq4.cf2;
import wq4.q04;
import xm2.m4;

/* loaded from: classes2.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q04 f220867d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f220868e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderMegaVideoMiniView f220869f;

    public i(q04 q04Var, FinderThumbPlayerProxy finderThumbPlayerProxy, FinderMegaVideoMiniView finderMegaVideoMiniView) {
        this.f220867d = q04Var;
        this.f220868e = finderThumbPlayerProxy;
        this.f220869f = finderMegaVideoMiniView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q04 q04Var = this.f220867d;
        cf2 cf2Var = (cf2) q04Var.getCustom(45);
        boolean z16 = false;
        if (cf2Var != null && cf2Var.getBoolean(1)) {
            z16 = true;
        }
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f220868e;
        if (z16) {
            finderThumbPlayerProxy.setScalingInfo(new m4((cf2) q04Var.getCustom(45), k1.CROP));
        }
        finderThumbPlayerProxy.setVideoViewCallback(this.f220869f.getVideoViewCallback());
        k4.o(finderThumbPlayerProxy, null, 1, null);
    }
}
