package wr;

import android.os.Process;
import com.tencent.mm.app.n7;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.ui.nb;

/* loaded from: classes6.dex */
public class v5 extends com.tencent.mm.sdk.event.n {
    public v5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        n7 n7Var = n7.f50963f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "try to kill mm pid %d", Integer.valueOf(Process.myPid()));
        nb.i();
        gg5.h0.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        return true;
    }
}
