package uq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b7;
import kotlin.jvm.internal.o;
import nt0.kc;
import vj.l6;
import vj.q7;
import wq4.b4;

/* loaded from: classes13.dex */
public final class g implements a {
    @Override // uq.a
    public void a(rq.f timer, q7 dispatcher, rq.e task) {
        o.g(timer, "timer");
        o.g(dispatcher, "dispatcher");
        o.g(task, "task");
        l6 l6Var = task.f347741b;
        ((hp.e) dispatcher).a(l6Var.field_functionmsgid, l6Var, l6Var.field_addMsg, l6Var.y0());
    }

    @Override // uq.a
    public void b(rq.f timer, q7 dispatcher, b7 storage, l6 newFunctionMsgItem, l6 l6Var, long j16) {
        o.g(timer, "timer");
        o.g(dispatcher, "dispatcher");
        o.g(storage, "storage");
        o.g(newFunctionMsgItem, "newFunctionMsgItem");
        m2.j("FunctionMsg.OpShowExecutor", "[OpShowExecutor] op show, old functionMsgItem:" + l6Var, null);
        newFunctionMsgItem.field_needShow = true;
        if (l6Var != null) {
            StringBuilder sb6 = new StringBuilder("[OpShowExecutor] op show!,");
            sb6.append(newFunctionMsgItem.field_version);
            sb6.append(", ");
            sb6.append(l6Var.field_version);
            sb6.append(',');
            sb6.append(l6Var.field_addMsg == null);
            m2.j("FunctionMsg.OpShowExecutor", sb6.toString(), null);
            l6Var.field_needShow = true;
            if (l6Var.field_addMsg != null && l6Var.field_status == 2) {
                m2.j("FunctionMsg.OpShowExecutor", "show, update create time to: %s", Long.valueOf(j16));
                b4 b4Var = l6Var.field_addMsg;
                if (b4Var != null) {
                    b4Var.f395291o = (int) (kc.a() / 1000);
                }
            }
            l6Var.field_actionTime = newFunctionMsgItem.field_actionTime;
            String str = newFunctionMsgItem.field_custombuff;
            if (!x8.K0(str)) {
                l6Var.field_custombuff = str;
            }
            String str2 = l6Var.field_functionmsgid;
            o.f(str2, "getFunctionMsgId(...)");
            storage.G0(str2, l6Var);
            timer.a(3, l6Var, this);
        }
    }
}
