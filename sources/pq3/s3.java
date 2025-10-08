package pq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView;

/* loaded from: classes4.dex */
public final class s3 implements a3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u3 f330064a;

    public s3(u3 u3Var) {
        this.f330064a = u3Var;
    }

    @Override // pq3.a3
    public void a(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("enableDrag", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$init$5");
        HeroSeekBarView heroSeekBarViewA = u3.a(this.f330064a);
        if (heroSeekBarViewA != null) {
            heroSeekBarViewA.setEnableDrag(z16);
        }
        SnsMethodCalculate.markEndTimeMs("enableDrag", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$init$5");
    }

    @Override // pq3.a3
    public void reset() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$init$5");
        HeroSeekBarView heroSeekBarViewA = u3.a(this.f330064a);
        if (heroSeekBarViewA != null) {
            kotlinx.coroutines.l.d(heroSeekBarViewA.scope, null, null, new eq4.n0(heroSeekBarViewA, null), 3, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HeroSeekBarView", "reset", null);
        }
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$init$5");
    }

    @Override // pq3.a3
    public void startPlay() {
        SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$init$5");
        u3 u3Var = this.f330064a;
        HeroSeekBarView heroSeekBarViewA = u3.a(u3Var);
        if (heroSeekBarViewA != null) {
            SnsMethodCalculate.markStartTimeMs("access$getVideoView$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
            com.tencent.mm.pluginsdk.ui.tools.w3 w3Var = u3Var.f330085g;
            SnsMethodCalculate.markEndTimeMs("access$getVideoView$p", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper");
            heroSeekBarViewA.setTotalTimeMs(w3Var != null ? w3Var.getDuration() : 0L);
        }
        SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.SnsOnlineSeekBarHelper$init$5");
    }
}
