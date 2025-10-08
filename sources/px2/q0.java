package px2;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.handoff.model.HandOff;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lpx2/q0;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/ball/model/BallInfo;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-handoff_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class q0 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        int i16;
        BallInfo ballInfo = (BallInfo) obj;
        kotlin.jvm.internal.o.g(ballInfo, "ballInfo");
        l0 l0Var = l0.f331752d;
        l0Var.getClass();
        HandOff handOffGa = l0.ga(ballInfo);
        if (handOffGa != null) {
            handOffGa.setHandOffType(1);
            int i17 = ballInfo.f87634d;
            if (i17 != 1) {
                i16 = 2;
                if (i17 != 2 && i17 != 50) {
                    i16 = 1;
                }
            } else {
                i16 = 3;
            }
            handOffGa.setKey(HandOff.Companion.a(i16, 1));
            l0Var.qb(handOffGa);
        }
    }
}
