package va2;

import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;

/* loaded from: classes14.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ k0 f380576d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(k0 k0Var) {
        super(1);
        this.f380576d = k0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        k0 k0Var = this.f380576d;
        if (k0Var.getPluginAbility().Y().G() == null || k0Var.getCurWidgetMode() != be2.a.f14711r) {
            RipperAnimateView ripperAnimateView = k0Var.K;
            if (ripperAnimateView != null) {
                ripperAnimateView.setColor(iIntValue);
            }
        } else {
            RipperAnimateView ripperAnimateView2 = k0Var.K;
            if (ripperAnimateView2 != null) {
                ripperAnimateView2.setColor(k0Var.M);
            }
        }
        return oh5.f0.f319900a;
    }
}
