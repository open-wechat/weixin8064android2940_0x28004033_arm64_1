package wt1;

import com.tencent.mm.autogen.events.CheckResUpdatePreOperationEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;

/* loaded from: classes6.dex */
public class y extends com.tencent.mm.sdk.event.n {
    public y() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        z7 z7Var;
        CheckResUpdatePreOperationEvent checkResUpdatePreOperationEvent = (CheckResUpdatePreOperationEvent) iEvent;
        dl.u2 u2Var = checkResUpdatePreOperationEvent.f51402g;
        if (u2Var.f214200a == 37) {
            if (u2Var.f214201b == 5 && u2Var.f214202c == 2) {
                cu1.j jVarE = cu1.j.e();
                jVarE.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiResUpdateMgr", "delete emoji egg!", null);
                try {
                    String strC = cu1.j.c();
                    z7 z7VarA = strC == null ? null : z7.a(strC);
                    if (z7VarA == null) {
                        z7Var = new z7(null, null, e8.k("egg", false, false), null, null);
                    } else {
                        z7Var = new z7(z7VarA.f199963d, z7VarA.f199964e, e8.k(z7VarA.f199965f + "/egg", false, false), z7VarA.f199966g, z7VarA.f199967h);
                    }
                    w6.f(z7Var.toString());
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.emoji.EmojiResUpdateMgr", e16, "", new Object[0]);
                }
                synchronized (jVarE) {
                    jVarE.f206133b = null;
                }
            }
            dl.u2 u2Var2 = checkResUpdatePreOperationEvent.f51402g;
            if (u2Var2.f214202c == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiResUpdateOperationListener", "cache res type:%d subType:%d", Integer.valueOf(u2Var2.f214200a), Integer.valueOf(u2Var2.f214201b));
            }
        }
        return false;
    }
}
