package e45;

import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import dz0.a8;
import java.util.LinkedList;
import pp2.i9;
import wq4.qm2;

/* loaded from: classes7.dex */
public final class h {
    public h(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(String user, String msgContent, Boolean bool, long j16, String str, String str2) {
        qm2 qm2Var;
        kotlin.jvm.internal.o.g(user, "user");
        kotlin.jvm.internal.o.g(msgContent, "msgContent");
        int i16 = (j16 > 0L ? 1 : (j16 == 0L ? 0 : -1));
        if (msgContent.length() > 0) {
            m2.j("MicroMsg.ForwardFinderFeedUIC", "transfer finder feed to %s", user);
            rn0.q qVarU = rn0.q.u(msgContent);
            if (qVarU != null) {
                pp2.i iVar = (pp2.i) qVarU.x(pp2.i.class);
                if (iVar != null) {
                    if (((qm2) iVar.f329481b.getCustom(30)) == null) {
                        iVar.f329481b.set(30, new qm2());
                    }
                    if (bool != null && (qm2Var = (qm2) iVar.f329481b.getCustom(30)) != null) {
                        qm2Var.set(0, Boolean.valueOf(bool.booleanValue()));
                    }
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(new Pair(iVar.f329481b.getString(0), iVar.f329481b.getString(8)));
                    ((a8) ((i9) bv4.n0.c(i9.class))).Ra(linkedList, false);
                }
                MsgRetransmitUI.G6(user, (Long) com.tencent.mm.pluginsdk.model.app.t0.L(qVarU, "", "", user, "", null, null, "", "", new g73.a(j16, str), str2).second);
                return true;
            }
        }
        return false;
    }
}
