package wr;

import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.ResendMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.chatting.fb;
import nt0.g9;
import nt0.n8;
import tw4.u7;

/* loaded from: classes7.dex */
public class o4 extends com.tencent.mm.sdk.event.n {
    public o4() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws Throwable {
        n7 n7Var = n7.f50963f;
        i8 i8Var = ((ResendMsgEvent) iEvent).f52051g.f214287a;
        if (i8Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "resend msg, type:%d", Integer.valueOf(i8Var.getType()));
            if (i8Var.e3()) {
                fb.e(i8Var);
            } else if (i8Var.L2()) {
                fb.d(i8Var);
            } else if (i8Var.F2()) {
                fb.c(i8Var);
            } else if (i8Var.a3()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ResendMsgLogic", "resendTextMsg, msgId:%d", Long.valueOf(i8Var.getMsgId()));
                fb.f(i8Var);
            } else if (i8Var.O2()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ResendMsgLogic", "resendLocation, msgId:%d", Long.valueOf(i8Var.getMsgId()));
                fb.f(i8Var);
            } else if (i8Var.p2()) {
                fb.a(i8Var);
            } else if (i8Var.n2()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ResendMsgLogic", "resendAppMsg, msgId:%d", Long.valueOf(i8Var.getMsgId()));
                String strJ = i8Var.j();
                int iJ0 = i8Var.J0();
                String strV0 = i8Var.V0();
                ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
                if (nt0.s1.x(strV0, false) && strJ != null && iJ0 == 0) {
                    strJ = g9.u(strJ);
                }
                rn0.q qVarU = rn0.q.u(strJ);
                if ((qVarU == null || 19 != qVarU.f347435i) && (qVarU == null || 24 != qVarU.f347435i)) {
                    long jO = g9.o(i8Var.V0());
                    if (jO == i8Var.getCreateTime()) {
                        jO++;
                    }
                    i8Var.h1(jO);
                    ((k8) n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
                    if (qVarU != null && 6 == qVarU.f347435i && ((gs.g) ((hs.z) bv4.n0.c(hs.z.class))).Fa()) {
                        b45.z.f12482a.b(i8Var, "file_resend_from_event");
                    } else {
                        com.tencent.mm.pluginsdk.model.app.t0.z(i8Var);
                        g9.f(i8Var.getMsgId(), i8Var.V0());
                    }
                } else {
                    b45.o2.f12231a.a(i8Var.V0(), i8Var, true);
                }
            } else if (i8Var.H2()) {
                fb.b(i8Var);
            } else if (i8Var.isVideo() || i8Var.X2()) {
                long jO2 = g9.o(i8Var.V0());
                if (jO2 == i8Var.getCreateTime()) {
                    jO2++;
                }
                i8Var.h1(jO2);
                ((k8) n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
                ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
                aw0.t2 t2VarG = aw0.m2.ya().g(i8Var.I0());
                if (t2VarG != null) {
                    t2VarG.f9973j = i8Var.getCreateTime();
                    t2VarG.U = 128;
                    ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
                    aw0.m2.ya().A(t2VarG);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ResendMsgLogic", "resendVideoMsg, msgId:%d, msgtime: %d, infotime:%d", Long.valueOf(i8Var.getMsgId()), Long.valueOf(i8Var.getCreateTime()), Long.valueOf(t2VarG.f9973j));
                }
                if (n8.b().F()) {
                    aw0.b3.D(i8Var.I0());
                } else {
                    u7.l(com.tencent.mm.sdk.platformtools.a3.f181960a);
                }
            } else {
                i8Var.C1(5);
                ((k8) n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WorkerProfile", "resendMsg, unknown msg type", null);
            }
        }
        return false;
    }
}
