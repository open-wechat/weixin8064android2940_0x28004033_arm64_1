package n84;

import bv4.n0;
import com.tencent.mm.plugin.ting.playapp.custom.TingCustomFlotBallView;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import oh5.f0;
import s74.m0;

/* loaded from: classes9.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TingCustomFlotBallView f309412d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(TingCustomFlotBallView tingCustomFlotBallView) {
        super(0);
        this.f309412d = tingCustomFlotBallView;
    }

    @Override // di5.a
    public Object invoke() {
        MMRoundCornerImageView mMRoundCornerImageView = this.f309412d.f164751d;
        if (mMRoundCornerImageView != null) {
            mMRoundCornerImageView.setImageResource(((m0) ((qa0.t) n0.c(qa0.t.class))).ya());
        }
        return f0.f319900a;
    }
}
