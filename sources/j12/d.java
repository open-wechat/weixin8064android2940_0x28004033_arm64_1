package j12;

import ah0.v;
import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.b1;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.z;
import ds.i0;
import dz0.qa;
import dz0.w6;
import f12.a1;
import java.util.Iterator;
import java.util.LinkedList;
import md2.k4;
import oh5.f0;
import org.json.JSONObject;
import pp2.f5;
import pp2.y7;
import rd5.t0;
import wq4.ic2;
import wq4.k91;
import wq4.mo3;
import wq4.qy4;
import wq4.ry4;
import wq4.tz4;

/* loaded from: classes9.dex */
public final class d implements p12.a {
    @Override // p12.a
    public int a() {
        return 7289;
    }

    @Override // p12.a
    public void b(int i16, int i17, String str, mo3 mo3Var, JSONObject reportExt) {
        boolean z16;
        Object next;
        f0 f0Var;
        String username;
        ic2 resp = (ic2) mo3Var;
        kotlin.jvm.internal.o.g(resp, "resp");
        kotlin.jvm.internal.o.g(reportExt, "reportExt");
        if (i16 == 0 && i17 == 0) {
            qa qaVar = (qa) n0.c(qa.class);
            LinkedList list = resp.getList(15);
            ((a1) qaVar).getClass();
            k4.f304092a.T2(list);
            LinkedList list2 = resp.getList(15);
            kotlin.jvm.internal.o.f(list2, "getAlias_info(...)");
            Iterator it = list2.iterator();
            while (true) {
                z16 = false;
                if (it.hasNext()) {
                    next = it.next();
                    if (((k91) next).getInteger(2) == 2) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            k91 k91Var = (k91) next;
            if (k91Var != null) {
                ((w6) ((f5) n0.c(f5.class))).Vf(k91Var, true, "UserPrepare");
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                if (resp.getList(15) != null && (!r11.isEmpty())) {
                    z16 = true;
                }
                if (z16) {
                    bv4.m mVarC = n0.c(f5.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    f5.Ne((f5) mVarC, "UserPrepare", null, 2, null);
                }
            }
            k12.b.f285577e.u1().d().set(20, resp.getString(21));
            LinkedList<tz4> list3 = resp.getList(20);
            kotlin.jvm.internal.o.f(list3, "getFinder_list(...)");
            for (tz4 tz4Var : list3) {
                FinderContact finderContact = (FinderContact) tz4Var.getCustom(1);
                if (finderContact == null || (username = finderContact.getUsername()) == null) {
                    username = "";
                }
                k12.b.f285577e.w3(username, new q12.i(tz4Var.getInteger(11), tz4Var.getString(12), false, 4, null));
                ((b1) ((w6) n0.c(w6.class)).ke().U()).h(username, y7.f329630i);
            }
            ((t0) t0.f344539d).a(c.f275993d);
        }
    }

    @Override // p12.a
    public void c(int i16, int i17, String str, mo3 mo3Var, JSONObject reportExt) {
        ic2 resp = (ic2) mo3Var;
        kotlin.jvm.internal.o.g(resp, "resp");
        kotlin.jvm.internal.o.g(reportExt, "reportExt");
        if (i16 == 0 && i17 == 0) {
            LinkedList<tz4> list = resp.getList(20);
            kotlin.jvm.internal.o.f(list, "getFinder_list(...)");
            for (tz4 tz4Var : list) {
                ((f5) n0.c(f5.class)).getClass();
                ry4 ry4Var = (ry4) tz4Var.getCustom(6);
                String str2 = z.f182616a;
                if (ry4Var != null) {
                    LinkedList list2 = ry4Var.getList(0);
                    kotlin.jvm.internal.o.f(list2, "getSheets(...)");
                    v.c0(list2, b32.b1.f11534d);
                    LinkedList<qy4> list3 = ry4Var.getList(0);
                    kotlin.jvm.internal.o.f(list3, "getSheets(...)");
                    for (qy4 qy4Var : list3) {
                        ((cs.c) ((i0) n0.c(i0.class))).sa(qy4Var.getString(4), qy4Var.getString(9), null);
                    }
                }
                tz4Var.set(6, ry4Var);
            }
        }
    }
}
