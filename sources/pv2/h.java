package pv2;

import com.tencent.mm.network.a0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class h extends a0 {
    @Override // com.tencent.mm.network.b0
    public void Cd(boolean z16, int i16) {
        m2.j("MicroMsg.GameWeakNetReceiver.MMReceiver", "mmNetReceiver.onReceiveWeakNet(weak:" + z16 + ", rtt:" + i16 + ')', null);
        i iVar = i.f331122a;
        i.f331125d = z16;
        i.a(i.f331122a);
    }
}
