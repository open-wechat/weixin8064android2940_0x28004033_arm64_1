package s94;

import b93.v;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import wq4.eg4;
import wq4.ja6;
import wq4.la6;
import wq4.ma6;

/* loaded from: classes14.dex */
public final class a extends v {
    public final void c0(ja6 topStoryVideoContext, ma6 currentVideoInfo) {
        o.g(topStoryVideoContext, "topStoryVideoContext");
        o.g(currentVideoInfo, "currentVideoInfo");
        m2.j("MicroMsg.TopStoryMultiTaskHelper", "updateFloatBallData contextId:%s videoId:%s", topStoryVideoContext.f402230r, currentVideoInfo.f404806h);
        la6 la6Var = new la6();
        la6Var.f403910d = topStoryVideoContext.f402219d;
        la6Var.f403911e = topStoryVideoContext.f402220e;
        if (x8.K0(topStoryVideoContext.f402225m)) {
            la6Var.f403912f = topStoryVideoContext.f402221f;
        } else {
            la6Var.f403912f = topStoryVideoContext.f402225m;
        }
        la6Var.f403913g = topStoryVideoContext.f402222g;
        la6Var.f403914h = topStoryVideoContext.f402228p;
        la6Var.f403916m = topStoryVideoContext.f402230r;
        la6Var.f403918o = topStoryVideoContext.A;
        la6Var.f403917n = topStoryVideoContext.f402231s;
        la6Var.f403915i = topStoryVideoContext.f402223h;
        la6Var.f403919p = topStoryVideoContext.f402224i;
        la6Var.f403920q = topStoryVideoContext.f402226n;
        la6Var.f403922s = currentVideoInfo.W;
        la6Var.f403921r.add(currentVideoInfo);
        try {
            MultiTaskInfo multiTaskInfo = this.f13397a;
            eg4 eg4VarE0 = multiTaskInfo != null ? multiTaskInfo.E0() : null;
            if (eg4VarE0 != null) {
                eg4VarE0.set(1, currentVideoInfo.f404802d);
            }
            MultiTaskInfo multiTaskInfo2 = this.f13397a;
            if (multiTaskInfo2 != null) {
                multiTaskInfo2.field_data = la6Var.toByteArray();
            }
            J();
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStoryMultiTaskHelper", e16, "updateFloatBallData exception:%s", e16);
        }
    }

    @Override // b93.b
    public boolean x() {
        return true;
    }

    @Override // b93.v, b93.b
    public void y(int i16, String str) {
        super.y(i16, str);
    }
}
