package us0;

import com.tencent.maas.instamovie.MJMoviePlayer;
import com.tencent.mm.mj_template.sns.backgroundwork.ui.MaasFakeVideoPlayUIC;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class t implements MJMoviePlayer.OnPlaybackDidFinish {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MaasFakeVideoPlayUIC f375333a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ls0.a0 f375334b;

    public t(MaasFakeVideoPlayUIC maasFakeVideoPlayUIC, ls0.a0 a0Var) {
        this.f375333a = maasFakeVideoPlayUIC;
        this.f375334b = a0Var;
    }

    @Override // com.tencent.maas.instamovie.MJMoviePlayer.OnPlaybackDidFinish
    public final void onFinished() {
        String str = this.f375333a.f65712d;
        StringBuilder sb6 = new StringBuilder("playbackDidFinishCallback: curState=");
        ls0.a0 a0Var = this.f375334b;
        sb6.append(a0Var.f299417a.getCurrentState());
        m2.j(str, sb6.toString(), null);
        kotlinx.coroutines.l.d(a0Var.f299418b, null, null, new ls0.s(a0Var, null), 3, null);
    }
}
