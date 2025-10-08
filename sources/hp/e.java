package hp;

import com.tencent.mm.modelbase.l0;
import com.tencent.mm.modelbase.m0;
import com.tencent.mm.modelbase.n0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.s0;
import com.tencent.mm.modelbase.t0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b7;
import java.util.Iterator;
import java.util.List;
import nt0.kc;
import vj.l6;
import vj.q7;
import wq4.b4;
import wq4.xn;
import yy0.j1;

/* loaded from: classes13.dex */
public class e implements q7 {
    public void a(String str, l6 l6Var, b4 b4Var, List list) {
        n0 n0VarA;
        try {
            b(b4Var);
            xn xnVar = l6Var.field_businessInfo;
            if (xnVar != null && (n0VarA = l0.a(xnVar.f414488d)) != null) {
                n0VarA.b(l6Var.field_businessInfo);
            }
            m0 m0Var = new m0();
            m0Var.f66597a = l6Var.field_businessInfo;
            m0Var.f66598b = l6Var.field_functionmsgid;
            long jA = l6Var.field_actionTime;
            if (jA == 0) {
                jA = kc.a() / 1000;
            }
            b4Var.f395291o = (int) jA;
            l6Var.field_status = 100;
            l6Var.field_addMsg = b4Var;
            b7.f183256d.G0(str, l6Var);
            m2.j("FunctionMsg.FunctionMsgDispatcher", "[onFunctionMsgAdd] item:%s CreateTime:%s", l6Var, Integer.valueOf(b4Var.f395291o));
            if (list == null || list.size() <= 0) {
                t0 t0VarA = s0.a(Integer.valueOf(b4Var.f395286g));
                if (t0VarA != null) {
                    t0VarA.v5(new p0(b4Var, true, (Object) m0Var));
                    return;
                }
                return;
            }
            m2.j("FunctionMsg.FunctionMsgDispatcher", "[onFunctionMsgAdd] addMsgList.size:%s ", Integer.valueOf(list.size()));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b4 b4Var2 = (b4) it.next();
                if (b4Var2.f395291o <= 0) {
                    long jA2 = l6Var.field_actionTime;
                    if (jA2 == 0) {
                        jA2 = kc.a() / 1000;
                    }
                    b4Var2.f395291o = (int) jA2;
                }
                s0.a(Integer.valueOf(b4Var2.f395286g)).v5(new p0(b4Var2, true, (Object) m0Var));
            }
        } catch (Exception e16) {
            m2.n("FunctionMsg.FunctionMsgDispatcher", e16, "", new Object[0]);
        }
    }

    public b4 b(b4 b4Var) {
        if (b4Var == null) {
            return null;
        }
        Object[] objArr = new Object[3];
        objArr[0] = b4Var.f395284e;
        objArr[1] = Integer.valueOf(b4Var.f395286g);
        objArr[2] = Boolean.valueOf(b4Var.f395287h == null);
        m2.j("FunctionMsg.FunctionMsgDispatcher", "processAddMsg, fromUser: %s, msgType: %s, content==null: %s", objArr);
        String strG = j1.g(b4Var.f395284e);
        boolean z16 = x8.f182599a;
        if (strG == null) {
            strG = "";
        }
        if ("readerapp".equals(strG)) {
            b4Var.f395284e = j1.i("newsapp");
            b4Var.f395286g = 12399999;
        }
        if (!"blogapp".equals(strG) && !"newsapp".equals(strG)) {
            return b4Var;
        }
        b4Var.f395286g = 12399999;
        return b4Var;
    }
}
