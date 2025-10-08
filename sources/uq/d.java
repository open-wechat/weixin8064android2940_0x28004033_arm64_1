package uq;

import com.tencent.mm.modelbase.r0;
import com.tencent.mm.modelbase.s0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.b7;
import kotlin.jvm.internal.o;
import oh5.f0;
import vj.l6;
import vj.q7;
import wq4.b4;

/* loaded from: classes13.dex */
public final class d implements a {
    @Override // uq.a
    public void a(rq.f timer, q7 dispatcher, rq.e task) {
        o.g(timer, "timer");
        o.g(dispatcher, "dispatcher");
        o.g(task, "task");
        StringBuilder sb6 = new StringBuilder("[onTaskExpired] delete ");
        l6 l6Var = task.f347741b;
        sb6.append(l6Var.field_functionmsgid);
        m2.j("FunctionMsg.OpDeleteExecutor", sb6.toString(), null);
        String str = l6Var.field_functionmsgid;
        b4 b4Var = l6Var.field_addMsg;
        hp.e eVar = (hp.e) dispatcher;
        m2.j("FunctionMsg.FunctionMsgDispatcher", "[onFunctionMsgDelete] item:%s", l6Var);
        try {
            eVar.b(b4Var);
            b4Var.f395291o = (int) l6Var.field_actionTime;
            l6Var.field_addMsg = b4Var;
            l6Var.field_status = 100;
            b7.f183256d.G0(str, l6Var);
            s0.a(Integer.valueOf(b4Var.f395286g)).S6(new r0(b4Var, str, l6Var));
        } catch (Exception e16) {
            m2.n("FunctionMsg.FunctionMsgDispatcher", e16, "", new Object[0]);
        }
    }

    @Override // uq.a
    public void b(rq.f timer, q7 dispatcher, b7 storage, l6 newFunctionMsgItem, l6 l6Var, long j16) {
        f0 f0Var;
        o.g(timer, "timer");
        o.g(dispatcher, "dispatcher");
        o.g(storage, "storage");
        o.g(newFunctionMsgItem, "newFunctionMsgItem");
        m2.j("FunctionMsg.OpDeleteExecutor", "[OpDeleteExecutor] op delete! id:" + newFunctionMsgItem, null);
        if (l6Var != null) {
            m2.j("FunctionMsg.OpDeleteExecutor", "[OpDeleteExecutor] op delete, newFunctionMsgItem.version: %s, functionMsgItem.version: %s, %s", Long.valueOf(newFunctionMsgItem.field_version), Long.valueOf(l6Var.field_version), l6Var);
            long j17 = newFunctionMsgItem.field_version;
            if (j17 == l6Var.field_version || j17 == 0) {
                l6Var.field_actionTime = newFunctionMsgItem.field_actionTime;
                storage.delete(l6Var, new String[0]);
                l6Var.field_businessInfo = newFunctionMsgItem.field_businessInfo;
                timer.a(1, l6Var, this);
            }
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j("FunctionMsg.OpDeleteExecutor", "[OpDeleteExecutor] op delete, the origin one not exist! " + newFunctionMsgItem, null);
            timer.a(1, newFunctionMsgItem, this);
        }
    }
}
