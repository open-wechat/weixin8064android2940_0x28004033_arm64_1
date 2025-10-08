package nx0;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.m7;
import com.tencent.mm.storage.o7;
import com.tencent.mm.storage.p3;
import ox0.t1;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class u0 implements m7 {
    @Override // com.tencent.mm.storage.m7
    public void c(p3 p3Var, o7 o7Var) {
        if (p3Var == null) {
            return;
        }
        String strL1 = p3Var.l1();
        if (!d3.g4(strL1)) {
            if (d3.f4(strL1)) {
                m2.j("MicroMsg.OpenIMKefuConversationExtension", "openImKeService is created", null);
            }
        } else {
            m2.j("MicroMsg.OpenIMKefuConversationExtension", "onMsgChangeNotify conversation is openim kefu username: %s", strL1);
            p3Var.W1("opencustomerservicemsg");
            ((u1) ((i3) j1.s(i3.class))).ga().Y(p3Var, strL1);
            ((t1) ((mx0.y) bv4.n0.c(mx0.y.class))).ya(p3Var);
        }
    }
}
