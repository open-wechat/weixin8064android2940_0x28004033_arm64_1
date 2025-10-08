package us0;

import com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC;

/* loaded from: classes3.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MaasFakeVideoPlayUIC f375326d;

    public p(MaasFakeVideoPlayUIC maasFakeVideoPlayUIC) {
        this.f375326d = maasFakeVideoPlayUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MaasFakeVideoPlayUIC maasFakeVideoPlayUIC = this.f375326d;
        if (maasFakeVideoPlayUIC.getActivity().isFinishing() || maasFakeVideoPlayUIC.getActivity().isDestroyed()) {
            return;
        }
        maasFakeVideoPlayUIC.getActivity().finish();
    }
}
