package xd4;

import com.tencent.mm.autogen.events.VoipCSNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import rg0.j1;
import wq4.dp6;
import wq4.wo6;

/* loaded from: classes10.dex */
public class k extends n {
    public k() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        VoipCSNotifyEvent voipCSNotifyEvent = (VoipCSNotifyEvent) iEvent;
        if ((voipCSNotifyEvent instanceof VoipCSNotifyEvent) && j1.a()) {
            com.tencent.mm.plugin.voip_cs.model.l lVarFa = com.tencent.mm.plugin.voip_cs.model.g.fa();
            byte[] bArr = voipCSNotifyEvent.f52281g.f214038a;
            lVarFa.getClass();
            if (bArr != null && bArr.length != 0) {
                int length = bArr.length - 1;
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArr, 1, bArr2, 0, length);
                wo6 wo6Var = new wo6();
                try {
                    wo6Var.parseFrom(bArr2);
                    m2.j("MicroMsg.voipcs.VoipCSService", "notify status = " + wo6Var.f413592h + ",notifySeq = " + lVarFa.f167201e, null);
                    dp6 dp6Var = new dp6();
                    dp6Var.f397483d = wo6Var.f413588d;
                    dp6Var.f397484e = wo6Var.f413589e;
                    dp6Var.f397485f = wo6Var.f413590f;
                    dp6Var.f397487h = wo6Var.f413592h;
                    dp6Var.f397488i = wo6Var.f413593i;
                    dp6Var.f397489m = wo6Var.f413594m;
                    dp6Var.f397486g = wo6Var.f413591g;
                    lVarFa.a(dp6Var);
                } catch (IOException e16) {
                    m2.e("MicroMsg.voipcs.VoipCSService", "csNotify.parseFrom content error!", e16);
                }
            }
        }
        return false;
    }
}
