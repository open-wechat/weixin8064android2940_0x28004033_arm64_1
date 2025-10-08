package uq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b7;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import oh5.f0;
import vj.l6;
import vj.q7;

/* loaded from: classes13.dex */
public final class f implements a {
    @Override // uq.a
    public void a(rq.f timer, q7 dispatcher, rq.e task) {
        o.g(timer, "timer");
        o.g(dispatcher, "dispatcher");
        o.g(task, "task");
        l6 l6Var = task.f347741b;
        if (l6Var.field_status == -1) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(l6Var);
            new rq.c(linkedList, dispatcher, new e(timer, task)).b();
        }
    }

    @Override // uq.a
    public void b(rq.f timer, q7 dispatcher, b7 storage, l6 newFunctionMsgItem, l6 l6Var, long j16) {
        o.g(timer, "timer");
        o.g(dispatcher, "dispatcher");
        o.g(storage, "storage");
        o.g(newFunctionMsgItem, "newFunctionMsgItem");
        newFunctionMsgItem.field_needShow = false;
        f0 f0Var = null;
        if (l6Var != null) {
            if (l6Var.field_version < newFunctionMsgItem.field_version) {
                m2.j("FunctionMsg.OpNoShowExecutor", "[OpNoShowExecutor] op update but no show, update the exist one, preVersion: %s oldFunctionMsgItem:%s", Long.valueOf(l6Var.field_preVersion), l6Var);
                long j17 = l6Var.field_version;
                l6Var.field_preVersion = j17;
                newFunctionMsgItem.field_preVersion = j17;
                l6Var.field_actionTime = newFunctionMsgItem.field_actionTime;
                String str = newFunctionMsgItem.field_custombuff;
                if (!x8.K0(str)) {
                    l6Var.field_custombuff = str;
                }
                String str2 = l6Var.field_functionmsgid;
                o.f(str2, "getFunctionMsgId(...)");
                storage.G0(str2, newFunctionMsgItem);
                timer.a(2, newFunctionMsgItem, this);
            } else {
                m2.s("FunctionMsg.OpNoShowExecutor", "[OpNoShowExecutor] op update but no show! but version is smaller", null);
            }
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            m2.j("FunctionMsg.OpNoShowExecutor", "[OpNoShowExecutor] op update but no show, insert a new one! %s", newFunctionMsgItem);
            storage.insert(newFunctionMsgItem);
            timer.a(2, newFunctionMsgItem, this);
        }
    }
}
