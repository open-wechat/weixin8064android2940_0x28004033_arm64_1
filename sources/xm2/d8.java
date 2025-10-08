package xm2;

import com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class d8 implements vp2.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f424868d;

    public d8(FinderVideoLayout finderVideoLayout) {
        this.f424868d = finderVideoLayout;
    }

    @Override // vp2.b
    public void X3(boolean z16) {
        FinderVideoLayout finderVideoLayout = this.f424868d;
        com.tencent.mm.sdk.platformtools.m2.j(finderVideoLayout.getFTPPTag(), "onHeadsetStateChange on:" + z16 + " isVideoPlaying:" + finderVideoLayout.K(), null);
        if (z16 || !finderVideoLayout.K()) {
            return;
        }
        if (finderVideoLayout.getLongVideoSeekBar() != null) {
            finderVideoLayout.b0(false);
            FinderLongVideoPlayerSeekBar longVideoSeekBar = finderVideoLayout.getLongVideoSeekBar();
            kotlin.jvm.internal.o.d(longVideoSeekBar);
            longVideoSeekBar.setIsPlay(false);
            return;
        }
        finderVideoLayout.L(true, true);
        n9 seekBarLayout = finderVideoLayout.getSeekBarLayout();
        if (seekBarLayout != null) {
            n9.j(seekBarLayout, null, false, 3, null);
        }
        n9 seekBarLayout2 = finderVideoLayout.getSeekBarLayout();
        if (seekBarLayout2 != null) {
            seekBarLayout2.p(true);
        }
    }
}
