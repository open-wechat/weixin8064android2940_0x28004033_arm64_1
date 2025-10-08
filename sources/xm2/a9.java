package xm2;

import com.tencent.mm.plugin.finder.video.FinderVideoView;

/* loaded from: classes4.dex */
public final class a9 implements com.tencent.mm.pluginsdk.ui.i1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoView f424820d;

    public a9(FinderVideoView finderVideoView) {
        this.f424820d = finderVideoView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.i1
    public void idkeyStat(long j16, long j17, long j18, boolean z16) {
        ha mediaInfo = this.f424820d.getMediaInfo();
        if ((mediaInfo != null ? mediaInfo.f424938d : null) != null) {
            if (j17 < 200) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1302L, j17, j18, z16);
            }
            if (120 <= j17 && j17 < 140) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.idkeyStat(1302L, 200L, j18, z16);
                if (120 <= j17 && j17 < 125) {
                    g0Var.idkeyStat(1302L, 201L, j18, z16);
                }
                if (125 <= j17 && j17 < 130) {
                    g0Var.idkeyStat(1302L, 202L, j18, z16);
                }
                if (130 <= j17 && j17 < 135) {
                    g0Var.idkeyStat(1302L, 203L, j18, z16);
                }
                if (135 <= j17 && j17 < 140) {
                    g0Var.idkeyStat(1302L, 204L, j18, z16);
                }
            }
            if (141 <= j17 && j17 < 161) {
                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var2.idkeyStat(1302L, 210L, j18, z16);
                if (141 <= j17 && j17 < 146) {
                    g0Var2.idkeyStat(1302L, 211L, j18, z16);
                }
                if (146 <= j17 && j17 < 151) {
                    g0Var2.idkeyStat(1302L, 212L, j18, z16);
                }
                if (151 <= j17 && j17 < 156) {
                    g0Var2.idkeyStat(1302L, 213L, j18, z16);
                }
                if (156 <= j17 && j17 < 161) {
                    g0Var2.idkeyStat(1302L, 214L, j18, z16);
                }
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.i1
    public void kvStat(int i16, String str) {
    }
}
