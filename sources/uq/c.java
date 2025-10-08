package uq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b7;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import nt0.kc;
import oh5.f0;
import vj.l6;
import vj.q7;

/* loaded from: classes13.dex */
public final class c implements a {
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
            new rq.c(linkedList, dispatcher, new b(timer, task, l6Var, dispatcher)).b();
        } else if (i16 == 2 || i16 == -2) {
            m2.j("FunctionMsg.OpDelayExecutor", "[onTaskExpired] id" + l6Var.field_functionmsgid + " actionTime:" + l6Var.field_actionTime, null);
            if (l6Var.field_actionTime > kc.a() / 1000) {
                timer.a(l6Var.field_opCode, l6Var, task.f347742c);
            } else {
                ((hp.e) dispatcher).a(l6Var.field_functionmsgid, l6Var, l6Var.field_addMsg, l6Var.y0());
            }
        }
    }

    @Override // uq.a
    public void b(rq.f timer, q7 dispatcher, b7 storage, l6 newFunctionMsgItem, l6 l6Var, long j16) {
        f0 f0Var;
        o.g(timer, "timer");
        o.g(dispatcher, "dispatcher");
        o.g(storage, "storage");
        o.g(newFunctionMsgItem, "newFunctionMsgItem");
        if (l6Var != null) {
            newFunctionMsgItem.field_needShow = true;
            l6Var.field_preVersion = l6Var.field_version;
            l6Var.field_version = newFunctionMsgItem.field_version;
            long j17 = newFunctionMsgItem.field_actionTime;
            if (0 < j17) {
                l6Var.field_actionTime = j17 + newFunctionMsgItem.field_delayTime;
            } else {
                l6Var.field_actionTime += newFunctionMsgItem.field_delayTime;
            }
            String str = newFunctionMsgItem.field_custombuff;
            if (!x8.K0(str)) {
                l6Var.field_custombuff = str;
            }
            String str2 = l6Var.field_functionmsgid;
            o.f(str2, "getFunctionMsgId(...)");
            storage.G0(str2, l6Var);
            m2.j("FunctionMsg.OpDelayExecutor", "[OpDelayExecutor], functionMsgId: " + newFunctionMsgItem.field_functionmsgid + ", op delay! update the exist one, new ActionTime:" + newFunctionMsgItem.field_actionTime + " new delay:" + newFunctionMsgItem.field_delayTime + " reslt:" + l6Var, null);
            timer.a(101, l6Var, this);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j("FunctionMsg.OpDelayExecutor", "[OpDelayExecutor] op delay, oldFunctionMsgItem is null! newFunctionMsgItem: " + newFunctionMsgItem, null);
        }
    }
}
