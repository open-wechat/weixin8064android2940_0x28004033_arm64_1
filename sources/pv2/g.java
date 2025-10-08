package pv2;

import com.tencent.mm.network.r0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class g extends r0 {
    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        m2.j("MicroMsg.GameWeakNetReceiver.MMReceiver", "mmNetEventReceiver.onNetworkChange(status:" + i16 + ')', null);
        i iVar = i.f331122a;
        i.f331126e = i16;
        i.a(i.f331122a);
    }
}
