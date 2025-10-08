package b92;

import com.tencent.mm.plugin.finder.live.mic.voiceroom.wave.RipperAnimateView;

/* loaded from: classes14.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k1 f13297d;

    /* renamed from: e */
    public final /* synthetic */ boolean f13298e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(k1 k1Var, boolean z16) {
        super(0);
        this.f13297d = k1Var;
        this.f13298e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f13298e;
        Boolean boolValueOf = Boolean.valueOf(z16);
        k1 k1Var = this.f13297d;
        k1Var.f13320j = boolValueOf;
        RipperAnimateView ripperAnimateView = k1Var.f13319i;
        if (z16) {
            ripperAnimateView.d();
        } else {
            kotlin.jvm.internal.o.f(ripperAnimateView, "access$getWaveAnim$p(...)");
            int i16 = RipperAnimateView.f105836o;
            ripperAnimateView.e(false);
        }
        return oh5.f0.f319900a;
    }
}
