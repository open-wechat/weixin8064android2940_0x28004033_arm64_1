package o84;

import bv4.n0;
import com.tencent.mm.plugin.ting.playapp.finderaudio.FinderAudioFloatBallView;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import kotlin.jvm.internal.q;
import oh5.f0;
import qa0.t;
import s74.m0;

/* loaded from: classes9.dex */
public final class g extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAudioFloatBallView f317330d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(FinderAudioFloatBallView finderAudioFloatBallView) {
        super(0);
        this.f317330d = finderAudioFloatBallView;
    }

    @Override // di5.a
    public Object invoke() {
        MMRoundCornerImageView mMRoundCornerImageView = this.f317330d.f164757d;
        if (mMRoundCornerImageView != null) {
            mMRoundCornerImageView.setImageResource(((m0) ((t) n0.c(t.class))).ya());
        }
        return f0.f319900a;
    }
}
