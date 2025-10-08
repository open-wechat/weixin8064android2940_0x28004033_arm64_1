package qi0;

import com.tencent.mm.live.core.mini.AbsLiveMiniView;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import zh1.d0;

/* loaded from: classes13.dex */
public final class j extends d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f337199a;

    public j(n nVar) {
        this.f337199a = nVar;
    }

    @Override // zh1.d0, zh1.c0
    public void C0(BallInfo ballInfo) {
        m2.j("MicroMsg.LiveCoreMini", "onFloatBallDeleteButtonClick ballInfo: " + ballInfo, null);
        AbsLiveMiniView absLiveMiniView = this.f337199a.f337209e;
        if (absLiveMiniView != null) {
            absLiveMiniView.d();
        }
    }

    @Override // zh1.d0, zh1.c0
    public void K0(BallInfo ballInfo) {
        BallInfo.BallButtonInfo ballButtonInfo;
        BallInfo.BallButtonInfo ballButtonInfo2;
        n nVar = this.f337199a;
        b bVarH = nVar.f337205a.h();
        StringBuilder sb6 = new StringBuilder("onFloatBallPlayButtonClick ballInfo: ");
        sb6.append((ballInfo == null || (ballButtonInfo2 = ballInfo.f87642o) == null) ? null : Boolean.valueOf(ballButtonInfo2.f87657d));
        sb6.append(" player: ");
        sb6.append(bVarH);
        m2.j("MicroMsg.LiveCoreMini", sb6.toString(), null);
        boolean z16 = false;
        if ((ballInfo == null || (ballButtonInfo = ballInfo.f87642o) == null || ballButtonInfo.f87657d) ? false : true) {
            if (bVarH != null) {
                bVarH.P0();
            }
            AbsLiveMiniView absLiveMiniView = nVar.f337209e;
            if (absLiveMiniView != null) {
                absLiveMiniView.e(false);
                return;
            }
            return;
        }
        if (bVarH != null && !bVarH.isPlaying()) {
            z16 = true;
        }
        if (z16) {
            if (bVarH != null) {
                bVarH.c1();
            }
            AbsLiveMiniView absLiveMiniView2 = nVar.f337209e;
            if (absLiveMiniView2 != null) {
                absLiveMiniView2.e(true);
            }
        }
    }

    @Override // zh1.d0, zh1.c0
    public void M0(BallInfo ballInfo) {
        m2.j("MicroMsg.LiveCoreMini", "onFloatBallInfoAdded ballInfo: " + ballInfo, null);
    }

    @Override // zh1.d0, zh1.c0
    public void k(BallInfo ballInfo, int i16, int i17, int i18, int i19) {
        m2.j("MicroMsg.LiveCoreMini", "onFloatBallCollapseStateChanged ballInfo: " + ballInfo + " oldCollapseState: " + i16 + " newCollapseState: " + i17 + " collapseReason: " + i18 + " expandReason: " + i19, null);
    }

    @Override // zh1.d0, zh1.c0
    public void v0(BallInfo ballInfo, BallInfo ballInfo2) {
        m2.j("MicroMsg.LiveCoreMini", "onFloatBallInfoReplaced replacedBallInfo: " + ballInfo + " targetBallInfo: " + ballInfo2, null);
        AbsLiveMiniView absLiveMiniView = this.f337199a.f337209e;
        if (absLiveMiniView != null) {
            absLiveMiniView.d();
        }
    }

    @Override // zh1.d0, zh1.c0
    public void w0(BallInfo ballInfo) {
        m2.j("MicroMsg.LiveCoreMini", "onFloatBallInfoRemoved ballInfo: " + ballInfo, null);
    }
}
