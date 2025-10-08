package xk4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import nt0.n8;
import nt0.w1;
import r53.d4;
import wk4.s0;
import wq4.b4;

/* loaded from: classes7.dex */
public class u implements d4 {
    @Override // r53.d4
    public void i(com.tencent.mm.protobuf.f fVar) {
        b4 b4Var = (b4) fVar;
        if (b4Var.f395286g == 51 || !w1.s().equals(b4Var.f395284e.f406577d)) {
            return;
        }
        i8 i8VarH2 = ((k8) n8.b().v()).H2(b4Var.f395285f.f406577d, b4Var.f395294r);
        if (i8VarH2.P0() == 0) {
            m2.j("WebWXSyncExtensionCallback", "[MicroMsg.MultiTerminalSyncMgr] msg not exit, svrID:%d", Long.valueOf(b4Var.f395294r));
        } else {
            m2.j("WebWXSyncExtensionCallback", "[MicroMsg.MultiTerminalSyncMgr] selfSend msg, svrID:%d, localId:%d", Long.valueOf(b4Var.f395294r), Long.valueOf(i8VarH2.getMsgId()));
            ((s0) n0.c(s0.class)).aa().a(i8VarH2.getMsgId(), i8VarH2.V0());
        }
    }

    @Override // r53.d4
    public /* bridge */ /* synthetic */ void u0(com.tencent.mm.protobuf.f fVar) {
    }
}
