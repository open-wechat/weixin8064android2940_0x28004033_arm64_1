package uh3;

import com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout;
import com.tencent.mm.plugin.recordvideo.activity.FinderRedPacketCoverEditUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class f implements com.tencent.mm.plugin.mmsight.segment.h {

    /* renamed from: d */
    public final /* synthetic */ FinderRedPacketCoverEditUI f373008d;

    public f(FinderRedPacketCoverEditUI finderRedPacketCoverEditUI) {
        this.f373008d = finderRedPacketCoverEditUI;
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void e(boolean z16, float f16, float f17) {
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void k(boolean z16, float f16, float f17) {
        m2.j("FinderRedPacketCoverEditUI", "attachThumbSeekBar onDown left:" + z16 + " start:" + f16 + " end:" + f17, null);
        a aVar = this.f373008d.f146406n;
        if (aVar != null) {
            aVar.q();
        }
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void n(boolean z16, float f16, float f17) {
        FinderRedPacketCoverEditUI finderRedPacketCoverEditUI = this.f373008d;
        a aVar = finderRedPacketCoverEditUI.f146406n;
        if (aVar != null) {
            long durationMs = aVar.getDurationMs();
            a aVar2 = finderRedPacketCoverEditUI.f146406n;
            if (aVar2 != null) {
                MMVideoFrameLayout.r(aVar2, null, 0L, 3, null);
            }
            finderRedPacketCoverEditUI.f146409q = Math.round(r0 * f16);
            long jRound = Math.round(durationMs * f17);
            finderRedPacketCoverEditUI.f146410r = jRound;
            a aVar3 = finderRedPacketCoverEditUI.f146406n;
            if (aVar3 != null) {
                aVar3.u(finderRedPacketCoverEditUI.f146409q, jRound);
            }
            a aVar4 = finderRedPacketCoverEditUI.f146406n;
            if (aVar4 != null) {
                aVar4.getPlayer().seekTo(finderRedPacketCoverEditUI.f146409q);
            }
            m2.j("FinderRedPacketCoverEditUI", "attachThumbSeekBar onUp start:" + f16 + " end:" + f17 + " loopStart:" + finderRedPacketCoverEditUI.f146409q + " loopEnd:" + finderRedPacketCoverEditUI.f146410r, null);
        }
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void t(float f16, float f17) {
        FinderRedPacketCoverEditUI finderRedPacketCoverEditUI = this.f373008d;
        a aVar = finderRedPacketCoverEditUI.f146406n;
        if (aVar != null) {
            float durationMs = aVar.getDurationMs();
            finderRedPacketCoverEditUI.f146409q = Math.round(durationMs * f16);
            long jRound = Math.round(durationMs * f17);
            finderRedPacketCoverEditUI.f146410r = jRound;
            a aVar2 = finderRedPacketCoverEditUI.f146406n;
            if (aVar2 != null) {
                aVar2.u(finderRedPacketCoverEditUI.f146409q, jRound);
            }
            a aVar3 = finderRedPacketCoverEditUI.f146406n;
            if (aVar3 != null) {
                aVar3.getPlayer().seekTo(finderRedPacketCoverEditUI.f146409q);
            }
            m2.j("FinderRedPacketCoverEditUI", "attachThumbSeekBar onRecyclerChanged start:" + f16 + " end:" + f17 + " loopStart:" + finderRedPacketCoverEditUI.f146409q + " loopEnd:" + finderRedPacketCoverEditUI.f146410r, null);
        }
    }
}
