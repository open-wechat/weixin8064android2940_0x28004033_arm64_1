package xz0;

import com.tencent.mm.autogen.events.GetMFriendEvent;
import com.tencent.mm.sdk.event.IEvent;
import rg0.j1;
import rz0.g1;
import wq4.a93;

/* loaded from: classes7.dex */
public class g0 extends com.tencent.mm.sdk.event.n {
    public g0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        GetMFriendEvent getMFriendEvent = (GetMFriendEvent) iEvent;
        if (!(getMFriendEvent instanceof GetMFriendEvent)) {
            return false;
        }
        int i16 = getMFriendEvent.f51750g.f212799a;
        g1 g1Var = new g1();
        ((a93) g1Var.f350930d.f66620a.f66594a).f394555m = i16;
        j1.d().g(g1Var);
        return false;
    }
}
