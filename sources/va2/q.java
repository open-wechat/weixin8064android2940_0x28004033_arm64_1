package va2;

import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;

/* loaded from: classes14.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t f380605d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar) {
        super(1);
        this.f380605d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        t tVar = this.f380605d;
        if (tVar.getPluginAbility().Y().G() == null || tVar.getCurWidgetMode() != be2.a.f14711r) {
            RipperAnimateView waveView = tVar.getWaveView();
            if (waveView != null) {
                waveView.setColor(iIntValue);
            }
        } else {
            RipperAnimateView waveView2 = tVar.getWaveView();
            if (waveView2 != null) {
                waveView2.setColor(tVar.D);
            }
        }
        return oh5.f0.f319900a;
    }
}
