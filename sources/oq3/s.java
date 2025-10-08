package oq3;

import com.tencent.mm.plugin.sight.decode.ui.VideoPlayView;
import com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.py;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes4.dex */
public class s implements r3 {

    /* renamed from: d */
    public final /* synthetic */ VideoPlayView f321446d;

    public s(VideoPlayView videoPlayView) {
        this.f321446d = videoPlayView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
        VideoPlayView videoPlayView = this.f321446d;
        videoPlayView.f152755d = i16;
        videoPlayView.f152756e = i17;
        if (videoPlayView.B) {
            videoPlayView.f152767s.post(new r(this));
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        boolean z16 = x8.f182599a;
        c4.b(true);
        VideoPlayView videoPlayView = this.f321446d;
        if (videoPlayView.A) {
            videoPlayView.f152762n.setIsPlay(false);
            videoPlayView.e((int) videoPlayView.f152763o);
            videoPlayView.g();
            a0 a0Var = videoPlayView.f152759h;
            if (a0Var != null) {
                SnsMethodCalculate.markStartTimeMs("onPlayDownloadedPartComplete", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$1");
                m2.j("MicroMsg.VideoPlayerUI", "onPlayDownloadedPartComplete", null);
                VideoAdPlayerUI videoAdPlayerUI = ((py) a0Var).f160307a;
                VideoAdPlayerUI.L6(videoAdPlayerUI, false);
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                VideoPlayView videoPlayView2 = videoAdPlayerUI.f157930f;
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                videoPlayView2.f152758g.setVisibility(0);
                SnsMethodCalculate.markEndTimeMs("onPlayDownloadedPartComplete", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$1");
                return;
            }
            return;
        }
        videoPlayView.f152763o = 0.0d;
        videoPlayView.f(0.0d);
        videoPlayView.f152762n.setIsPlay(false);
        videoPlayView.e(0);
        videoPlayView.g();
        if (System.currentTimeMillis() - videoPlayView.C < 2000) {
            m2.j("MicroMsg.VideoPlayView", "Too short onCompletion", null);
            return;
        }
        videoPlayView.C = System.currentTimeMillis();
        a0 a0Var2 = videoPlayView.f152759h;
        if (a0Var2 != null) {
            SnsMethodCalculate.markStartTimeMs("onPlayCompletion", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$1");
            m2.j("MicroMsg.VideoPlayerUI", "onPlayCompletion", null);
            VideoAdPlayerUI videoAdPlayerUI2 = ((py) a0Var2).f160307a;
            VideoAdPlayerUI.K6(videoAdPlayerUI2).f306647i.f314648b++;
            VideoAdPlayerUI.L6(videoAdPlayerUI2, false);
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            int i16 = videoAdPlayerUI2.M;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            if (i16 != 0) {
                StringBuilder sb6 = new StringBuilder("1,2,");
                sb6.append(VideoAdPlayerUI.M6(videoAdPlayerUI2));
                sb6.append(",");
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                String str = videoAdPlayerUI2.N;
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                sb6.append(str);
                sb6.append(",");
                SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                String str2 = videoAdPlayerUI2.P;
                SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                sb6.append(str2);
                sb6.append(",");
                sb6.append(x8.i1());
                sb6.append(",");
                SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                String str3 = videoAdPlayerUI2.L;
                SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                sb6.append(str3);
                sb6.append(",");
                sb6.append(VideoAdPlayerUI.M6(videoAdPlayerUI2));
                com.tencent.mm.modelstat.u uVar = new com.tencent.mm.modelstat.u(13227, sb6.toString(), (int) x8.i1());
                j1.i();
                j1.n().f345592b.g(uVar);
            }
            SnsMethodCalculate.markEndTimeMs("onPlayCompletion", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$1");
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        m2.e("MicroMsg.VideoPlayView", "on play video error, what %d extra %d", Integer.valueOf(i16), Integer.valueOf(i17));
        this.f321446d.f152761m.stop();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        eo.k.b();
        int i16 = VideoPlayView.H;
        this.f321446d.h(true);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        x3.h(new q(this, i16, i17));
        return 0;
    }
}
