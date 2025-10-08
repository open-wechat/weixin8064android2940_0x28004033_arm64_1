package com.tencent.mm.modelbase;

import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.BroadcastEvent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class z2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f66749d;

    public z2(String str) {
        this.f66749d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        a3 a3Var;
        String str = this.f66749d;
        if (x8.K0(str) || (a3Var = b3.f66489h) == null) {
            return;
        }
        ((n7) a3Var).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "summerdiz onOldDisaster errStr[%s]", str);
        BroadcastEvent broadcastEvent = new BroadcastEvent();
        dl.e1 e1Var = broadcastEvent.f51360g;
        e1Var.f212672a = 4;
        e1Var.f212673b = str;
        broadcastEvent.e();
    }
}
