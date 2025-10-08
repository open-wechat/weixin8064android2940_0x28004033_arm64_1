package d74;

import android.os.SystemClock;
import com.tencent.mm.plugin.thumbplayer.view.MMMvVideoLayout;
import com.tencent.mm.plugin.thumbplayer.view.MMThumbPlayerTextureView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ MMMvVideoLayout f208599d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(MMMvVideoLayout mMMvVideoLayout) {
        super(1);
        this.f208599d = mMMvVideoLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        MMMvVideoLayout mMMvVideoLayout = this.f208599d;
        MMThumbPlayerTextureView mMThumbPlayerTextureView = mMMvVideoLayout.textureView;
        if (mMThumbPlayerTextureView != null) {
            mMThumbPlayerTextureView.setAlpha(1.0f);
        }
        boolean pauseVideoOnPlay = mMMvVideoLayout.getPauseVideoOnPlay();
        String str = mMMvVideoLayout.f164517d;
        if (pauseVideoOnPlay) {
            m2.j(str, "pauseVideoOnPlay, timestamp:" + jLongValue, null);
            t tVar = mMMvVideoLayout.mvMusicProxy;
            if (tVar != null) {
                mMMvVideoLayout.lastPauseMvPosition = tVar.getCurrentPosition();
                y64.v vVar = mMMvVideoLayout.currentPlayer;
                if (vVar != null) {
                    y64.b.h(vVar, false, false, 3, null);
                }
                m2.j(str, "removeCompleteTimer", null);
                y64.v vVar2 = mMMvVideoLayout.currentPlayer;
                if (vVar2 != null) {
                    y64.b.b(vVar2, null, 0L, 2, null);
                }
                q3 q3Var = mMMvVideoLayout.playTimer;
                if (q3Var != null) {
                    q3Var.removeCallbacksAndMessages(null);
                }
            }
            m2.j(str, "pause lastPauseMvPosition:" + mMMvVideoLayout.lastPauseMvPosition, null);
            mMMvVideoLayout.setPauseVideoOnPlay(false);
        }
        if (!mMMvVideoLayout.getLogFrameRender()) {
            m2.j(str, "first frame render", null);
            mMMvVideoLayout.setLogFrameRender(true);
        }
        if (mMMvVideoLayout.A > 0) {
            StringBuilder sb6 = new StringBuilder("first frame render cost:");
            long j16 = mMMvVideoLayout.A;
            boolean z16 = x8.f182599a;
            sb6.append(SystemClock.elapsedRealtime() - j16);
            m2.j(str, sb6.toString(), null);
            mMMvVideoLayout.A = -1L;
        }
        return oh5.f0.f319900a;
    }
}
