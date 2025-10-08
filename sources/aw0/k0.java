package aw0;

import com.tencent.mm.modelvideo.MMVideoView;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes4.dex */
public class k0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMVideoView f9800d;

    public k0(MMVideoView mMVideoView) {
        this.f9800d = mMVideoView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        boolean zB0;
        int i16 = MMVideoView.G1;
        MMVideoView mMVideoView = this.f9800d;
        if (mMVideoView.f179449q == null) {
            return false;
        }
        boolean zIsPlaying = mMVideoView.isPlaying();
        if (zIsPlaying) {
            mMVideoView.A();
        }
        try {
            int currentPosition = mMVideoView.f179449q.getCurrentPosition() / 1000;
            com.tencent.mm.sdk.platformtools.m2.j(mMVideoView.f179439d, "onTimerExpired, updateUI, playSec is " + currentPosition, null);
            mMVideoView.W(currentPosition);
            zB0 = mMVideoView.b0(currentPosition);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(mMVideoView.f179440e, "%s online video timer check error [%s] ", mMVideoView.N(), e16.toString());
            zB0 = false;
        }
        String str = mMVideoView.f179440e;
        mMVideoView.N();
        return mMVideoView.P() ? zB0 && zIsPlaying && mMVideoView.s() : zB0 && zIsPlaying;
    }
}
