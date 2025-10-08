package nt0;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.b14;
import wq4.c14;

/* loaded from: classes7.dex */
public class r1 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder("checkGetChatroomMemberDetail ");
        c14 c14Var = s1.f314449b;
        sb6.append(c14Var.f396075d.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", sb6.toString(), null);
        if (c14Var.f396075d.isEmpty()) {
            byte[] bArrJ = com.tencent.mm.sdk.platformtools.r4.H("getChatroomMemberDetail_" + rg0.m.i()).j("detail");
            if (bArrJ == null) {
                return;
            }
            c14 c14Var2 = new c14();
            try {
                c14Var2.parseFrom(bArrJ);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomMembersLogic", "checkGetChatroomMemberDetail " + e16.getMessage(), null);
            }
            s1.f314449b.f396075d.addAll(c14Var2.f396075d);
        }
        c14 c14Var3 = s1.f314449b;
        if (c14Var3.f396075d.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", "getChatroomMemberDetails is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", "start Conversation:" + c14Var3.f396075d.size(), null);
        ArrayList arrayList = new ArrayList();
        Iterator it = c14Var3.f396075d.iterator();
        while (it.hasNext()) {
            b14 b14Var = (b14) it.next();
            if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p(b14Var.f395247d) != null) {
                ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(b14Var.f395247d).f(b14Var.f395247d, b14Var.f395248e).b();
                arrayList.add(b14Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", "checkGetChatroomMemberDetail " + b14Var.f395247d + " " + b14Var.f395248e, null);
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            s1.f314449b.f396075d.remove((b14) it5.next());
        }
        StringBuilder sb7 = new StringBuilder("delete ");
        sb7.append(arrayList.size());
        sb7.append(" ");
        c14 c14Var4 = s1.f314449b;
        sb7.append(c14Var4.f396075d.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", sb7.toString(), null);
        try {
            com.tencent.mm.sdk.platformtools.r4.H("getChatroomMemberDetail_" + rg0.m.i()).D("detail", c14Var4.toByteArray());
        } catch (IOException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomMembersLogic", "checkGetChatroomMemberDetail " + e17.getMessage(), null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", "end Conversation", null);
        arrayList.clear();
        Iterator it6 = s1.f314449b.f396075d.iterator();
        while (it6.hasNext()) {
            b14 b14Var2 = (b14) it6.next();
            ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(b14Var2.f395247d).f(b14Var2.f395247d, b14Var2.f395248e).b();
            arrayList.add(b14Var2);
        }
        Iterator it7 = arrayList.iterator();
        while (it7.hasNext()) {
            s1.f314449b.f396075d.remove((b14) it7.next());
        }
        StringBuilder sb8 = new StringBuilder("delete ");
        sb8.append(arrayList.size());
        sb8.append(" ");
        c14 c14Var5 = s1.f314449b;
        sb8.append(c14Var5.f396075d.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomMembersLogic", sb8.toString(), null);
        try {
            com.tencent.mm.sdk.platformtools.r4.H("getChatroomMemberDetail_" + rg0.m.i()).D("detail", c14Var5.toByteArray());
        } catch (IOException e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomMembersLogic", "checkGetChatroomMemberDetail " + e18.getMessage(), null);
        }
    }
}
