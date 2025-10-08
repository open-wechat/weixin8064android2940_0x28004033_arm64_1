package ut;

import com.tencent.mm.sdk.platformtools.da;
import java.util.Map;
import nt0.ac;

/* loaded from: classes6.dex */
public class u2 implements ac {
    @Override // nt0.ac
    public void D0(com.tencent.mm.modelbase.p0 p0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupCore.MsgSynchronize", "appMsgListener onreceive appmsg", null);
        Map mapC = da.c(yy0.j1.g(p0Var.f66635a.f395287h), "appmsg", null);
        if (((String) mapC.get(".appmsg.action")).equals("phone")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BackupCore.MsgSynchronize", "this appmsg is from phone, ignore.", null);
            return;
        }
        rg0.j1.e().j(new t2(this, (String) mapC.get(".appmsg.messageaction"), (String) mapC.get(".appmsg.extinfo"), ((String) mapC.get(".appmsg.appattach.aeskey")).getBytes()));
    }

    @Override // nt0.ac
    public void U0(com.tencent.mm.modelbase.r0 r0Var) {
    }
}
