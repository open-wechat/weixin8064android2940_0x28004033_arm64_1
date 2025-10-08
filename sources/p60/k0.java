package p60;

import com.tencent.mm.autogen.events.OpenImUrlNotifyEvent;
import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;

/* loaded from: classes11.dex */
public class k0 implements j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof ox0.a0) {
            OpenImUrlNotifyEvent openImUrlNotifyEvent = new OpenImUrlNotifyEvent();
            ((ox0.a0) n1Var).getClass();
            openImUrlNotifyEvent.f51946g.getClass();
            openImUrlNotifyEvent.e();
        }
    }
}
