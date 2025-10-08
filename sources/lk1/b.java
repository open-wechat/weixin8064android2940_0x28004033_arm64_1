package lk1;

import bu0.x2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.u0;
import com.tencent.mm.storage.y0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import oh5.g;
import oh5.n;
import wq4.m66;
import wq4.v95;

/* loaded from: classes12.dex */
public abstract class b {
    public static final LinkedList a(long j16) {
        g gVar = u0.f183807a;
        int iN = ((r4) ((n) u0.f183807a).getValue()).n("RecycleCardMaxMsgCount", 10);
        if (iN < 2) {
            iN = 2;
        }
        if (iN > 50) {
            iN = 50;
        }
        List listM1 = x2.Ra().m1(620757041, iN);
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM1) {
            if (((y0) obj).field_msgId != j16) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            y0 y0Var = (y0) it.next();
            v95 v95Var = new v95();
            m66 m66VarD0 = y0Var.D0();
            v95Var.f412358d = m66VarD0 != null ? m66VarD0.f404714s : null;
            long j17 = y0Var.field_msgId;
            v95Var.f412359e = j17;
            v95Var.f412362h = String.valueOf(j17);
            linkedList.add(v95Var);
        }
        return linkedList;
    }
}
