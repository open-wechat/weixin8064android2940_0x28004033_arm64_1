package oq3;

import com.tencent.mm.plugin.sight.decode.ui.VideoPlayView;
import com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.py;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.q84;

/* loaded from: classes4.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f321442d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f321443e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f321444f;

    public q(s sVar, int i16, int i17) {
        this.f321444f = sVar;
        this.f321442d = i16;
        this.f321443e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder("play time ");
        int i16 = this.f321442d;
        sb6.append(i16);
        sb6.append(" video time ");
        int i17 = this.f321443e;
        sb6.append(i17);
        m2.j("MicroMsg.VideoPlayView", sb6.toString(), null);
        s sVar = this.f321444f;
        if (i17 > 0) {
            VideoPlayView videoPlayView = sVar.f321446d;
            videoPlayView.f152772x = i17;
            if (videoPlayView.f152762n != null && videoPlayView.f152757f) {
                videoPlayView.f152757f = false;
            }
            py pyVar = (py) videoPlayView.f152759h;
            pyVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onPlayInfo", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$1");
            VideoAdPlayerUI videoAdPlayerUI = pyVar.f160307a;
            if (VideoAdPlayerUI.M6(videoAdPlayerUI) == 0) {
                SnsMethodCalculate.markStartTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                videoAdPlayerUI.f157939r = i17;
                SnsMethodCalculate.markEndTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                q84 q84Var = videoAdPlayerUI.K;
                SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
                q84Var.A = i17;
            }
            SnsMethodCalculate.markEndTimeMs("onPlayInfo", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$1");
        }
        d dVar = sVar.f321446d.f152762n;
        if (dVar != null) {
            if (dVar.getVideoTotalTime() != i17) {
                sVar.f321446d.f152762n.setVideoTotalTime(i17);
            }
            sVar.f321446d.f152762n.a(i16);
            sVar.f321446d.f152762n.setIsPlay(true);
        }
        if (sVar.f321446d.f152758g.getVisibility() == 0) {
            sVar.f321446d.f152758g.setVisibility(8);
        }
        sVar.f321446d.f152763o = i16;
    }
}
