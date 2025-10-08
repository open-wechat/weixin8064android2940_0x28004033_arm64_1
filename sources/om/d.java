package om;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import gl.o9;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import lt4.i0;
import r53.a4;
import r53.i3;
import yy0.j1;

/* loaded from: classes7.dex */
public class d implements a4 {
    @Override // r53.a4
    public q0 B6(String str, Map map, p0 p0Var) {
        new LinkedList();
        new LinkedList();
        new LinkedList();
        try {
        } catch (Exception e16) {
            m2.n("MicroMsg.DisableChatroomAccessVerifyNewXmlMsg", e16, "", new Object[0]);
        }
        if (map == null) {
            m2.e("MicroMsg.DisableChatroomAccessVerifyNewXmlMsg", "[parseXml] values == null ", null);
        } else {
            String strG = j1.g(p0Var.f66635a.f395284e);
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.DisableChatroomAccessVerifyNewXmlMsg", "[parseXml] type:%s, values size:%s", "", Integer.valueOf(map.size()));
            String str2 = (String) map.get(".sysmsg.confirm_username");
            long jU = x8.U((String) map.get(".sysmsg.newmsgid"), 0L);
            m2.j("MicroMsg.DisableChatroomAccessVerifyNewXmlMsg", "[parseXml] mConfirmUsername:%s, mDisableMsgId:%s username:%s", str2, Long.valueOf(jU), strG);
            if (!x8.K0(strG)) {
                i8 i8VarH2 = ((u1) ((i3) rg0.j1.s(i3.class))).Ka().H2(strG, jU);
                if (i8VarH2.getMsgId() > 0 && !x8.K0(i8VarH2.V0())) {
                    i8VarH2.t1(i8VarH2.F | 128);
                    ((u1) ((i3) rg0.j1.s(i3.class))).Ka().Db(i8VarH2.P0(), i8VarH2);
                }
                i0 i0Var = o9.f251533o;
                LinkedList linkedList = new LinkedList();
                LinkedList linkedList2 = new LinkedList();
                LinkedList linkedList3 = new LinkedList();
                lt4.a aVar = o9.f251535q;
                lt4.u uVar = new lt4.u(aVar.j(strG));
                uVar.f(o9.f251536r.i(Long.valueOf(jU)));
                i0 i0Var2 = o9.f251533o;
                lt4.d0 d0VarG = i0Var2.g(linkedList);
                d0VarG.f300465d = uVar;
                d0VarG.f300467f = linkedList2;
                d0VarG.f300468g = linkedList3;
                o9 o9Var = (o9) d0VarG.a().o(rg0.j1.u().f345459f, o9.class);
                if (o9Var != null) {
                    o9Var.field_state = 1;
                    o9Var.updateToDB(rg0.j1.u().f345459f, true);
                    LinkedList linkedList4 = new LinkedList();
                    LinkedList linkedList5 = new LinkedList();
                    LinkedList linkedList6 = new LinkedList();
                    lt4.u uVar2 = new lt4.u(aVar.j(strG));
                    uVar2.f(o9.f251538t.i(0).d(o9.f251537s.i(0)));
                    linkedList5.add(o9.f251539u.u());
                    lt4.d0 d0VarG2 = i0Var2.g(linkedList4);
                    d0VarG2.f300465d = uVar2;
                    d0VarG2.f300467f = linkedList5;
                    d0VarG2.f300468g = linkedList6;
                    List listK = d0VarG2.a().k(rg0.j1.u().f345459f, o9.class);
                    p3 p3VarP = ((u1) ((i3) rg0.j1.s(i3.class))).ga().p(strG);
                    p3VarP.c2(((ArrayList) listK).size());
                    ((u1) ((i3) rg0.j1.s(i3.class))).ga().Y(p3VarP, strG);
                }
                return null;
            }
            m2.e("MicroMsg.DisableChatroomAccessVerifyNewXmlMsg", "[handle] username is null!", null);
        }
        return null;
    }
}
