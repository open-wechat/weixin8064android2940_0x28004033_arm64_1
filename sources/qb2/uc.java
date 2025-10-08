package qb2;

import java.util.LinkedList;
import wq4.id1;
import wq4.jd1;
import wq4.ku1;
import wq4.tf1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class uc {
    public uc(kotlin.jvm.internal.i iVar) {
    }

    public final vc a(id1 notificationInfo, Long l16) {
        LinkedList list;
        kotlin.jvm.internal.o.g(notificationInfo, "notificationInfo");
        ku1 ku1Var = new ku1();
        boolean z16 = true;
        ku1Var.set(3, Integer.valueOf(notificationInfo.getInteger(3) == 106 ? 1 : 10001));
        String string = notificationInfo.getString(1);
        if (string == null) {
            string = "";
        }
        ku1Var.set(2, string);
        ku1Var.set(5, Long.valueOf(l16 != null ? l16.longValue() : 0L));
        String string2 = notificationInfo.getString(5);
        if (string2 != null && string2.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            th1 th1Var = new th1();
            th1Var.set(11, new LinkedList());
            ku1Var.set(8, th1Var);
            th1 th1Var2 = (th1) ku1Var.getCustom(8);
            if (th1Var2 != null && (list = th1Var2.getList(11)) != null) {
                tf1 tf1Var = new tf1();
                tf1Var.set(0, -10002);
                tf1Var.set(4, notificationInfo.getString(5));
                list.add(tf1Var);
            }
        }
        vc vcVar = new vc(ku1Var);
        vcVar.f335037h = notificationInfo.getString(2);
        jd1 jd1Var = (jd1) notificationInfo.getCustom(6);
        vcVar.f335038i = jd1Var;
        if (jd1Var != null) {
            StringBuilder sb6 = new StringBuilder("notification msg_jump_info:");
            jd1 jd1Var2 = vcVar.f335038i;
            sb6.append(jd1Var2 != null ? jd1Var2.toJSON() : null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTextMsg", sb6.toString(), null);
        }
        vcVar.f335032c = notificationInfo.getInteger(3);
        return vcVar;
    }
}
