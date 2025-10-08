package tv2;

import com.tencent.mm.plugin.game.media.preview.GameVideoView;
import com.tencent.mm.pluginsdk.ui.i1;

/* loaded from: classes4.dex */
public class f0 implements i1 {
    public f0(GameVideoView gameVideoView) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.i1
    public void idkeyStat(long j16, long j17, long j18, boolean z16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(j16, j17, j18, z16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.i1
    public void kvStat(int i16, String str) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(i16, str);
    }
}
