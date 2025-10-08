package com.tencent.mm.network;

import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class w2 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ x2 f68036d;

    public w2(x2 x2Var) {
        this.f68036d = x2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        x2 x2Var = this.f68036d;
        int iBeginBroadcast = x2Var.f68042g.beginBroadcast();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetworkEvent", "listeners ct : %d", Integer.valueOf(iBeginBroadcast));
        while (true) {
            iBeginBroadcast--;
            if (iBeginBroadcast < 0) {
                x2Var.f68042g.finishBroadcast();
                return false;
            }
            try {
                ((s0) x2Var.f68042g.getBroadcastItem(iBeginBroadcast)).onNetworkChange(x2Var.f68040e);
            } catch (RemoteException e16) {
                boolean z16 = x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetworkEvent", "exception:%s", c4.c(e16));
            }
        }
    }
}
