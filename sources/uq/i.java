package uq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.b7;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import nt0.kc;
import vj.l6;
import vj.q7;

/* loaded from: classes13.dex */
public final class i implements a {
    @Override // uq.a
    public void a(rq.f timer, q7 dispatcher, rq.e task) {
        o.g(timer, "timer");
        o.g(dispatcher, "dispatcher");
        o.g(task, "task");
        l6 l6Var = task.f347741b;
        int i16 = l6Var.field_status;
        if (i16 == -1) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(l6Var);
            new rq.c(linkedList, dispatcher, new h(timer, task, l6Var, dispatcher)).b();
        } else if (i16 == 2 || i16 == -2) {
            m2.j("FunctionMsg.OpUpdateExecutor", "[onTaskExpired] id" + l6Var.field_functionmsgid + " actionTime:" + l6Var.field_actionTime, null);
            if (l6Var.field_actionTime > kc.a() / 1000) {
                timer.a(l6Var.field_opCode, l6Var, task.f347742c);
            } else {
                ((hp.e) dispatcher).a(l6Var.field_functionmsgid, l6Var, l6Var.field_addMsg, l6Var.y0());
            }
        }
    }

    @Override // uq.a
    public void b(rq.f timer, q7 dispatcher, b7 storage, l6 newFunctionMsgItem, l6 l6Var, long j16) {
        o.g(timer, "timer");
        o.g(dispatcher, "dispatcher");
        o.g(storage, "storage");
        o.g(newFunctionMsgItem, "newFunctionMsgItem");
        newFunctionMsgItem.field_needShow = true;
        if (l6Var == null) {
            m2.j("FunctionMsg.OpUpdateExecutor", "[OpUpdateExecutor] op update, insert a new one! " + newFunctionMsgItem, null);
            try {
                storage.insert(newFunctionMsgItem);
            } catch (Exception unused) {
            }
            timer.a(0, newFunctionMsgItem, this);
            return;
        }
        long j17 = l6Var.field_version;
        long j18 = newFunctionMsgItem.field_version;
        if (j17 >= j18) {
            if (j17 >= j18) {
                m2.e("FunctionMsg.OpUpdateExecutor", "[OpUpdateExecutor], id:%s old:new [%s:%s]", l6Var.field_functionmsgid, Long.valueOf(j17), Long.valueOf(newFunctionMsgItem.field_version));
                return;
            }
            return;
        }
        m2.j("FunctionMsg.OpUpdateExecutor", "[OpUpdateExecutor] op update, update the exist one! [%s:%s]", newFunctionMsgItem, l6Var);
        long j19 = l6Var.field_version;
        l6Var.field_preVersion = j19;
        newFunctionMsgItem.field_preVersion = j19;
        String str = l6Var.field_functionmsgid;
        o.f(str, "getFunctionMsgId(...)");
        storage.G0(str, newFunctionMsgItem);
        timer.a(0, newFunctionMsgItem, this);
    }
}
