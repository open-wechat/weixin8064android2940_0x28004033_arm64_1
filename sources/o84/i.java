package o84;

import android.content.res.Resources;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.playapp.finderaudio.FinderAudioFloatBallView;
import ji1.e0;
import kotlin.jvm.internal.q;
import vt.p0;
import wt.k0;

/* loaded from: classes6.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderAudioFloatBallView f317332d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(FinderAudioFloatBallView finderAudioFloatBallView) {
        super(0);
        this.f317332d = finderAudioFloatBallView;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        k0 k0Var = (k0) n0.c(k0.class);
        int dimensionPixelSize = this.f317332d.getResources().getDimensionPixelSize(R.dimen.dr);
        ((p0) k0Var).getClass();
        return Integer.valueOf(e0.a(dimensionPixelSize));
    }
}
