package s24;

import com.tencent.mm.autogen.events.ResendVoiceRemindMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import nt0.n8;
import sn0.g0;

/* loaded from: classes7.dex */
public class q extends com.tencent.mm.sdk.event.n {
    public q() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        q24.q qVarC;
        i8 i8VarCh = g0.ch(((ResendVoiceRemindMsgEvent) iEvent).f52055g.f214674a.V0(), (int) r7.getMsgId());
        if (i8VarCh != null && i8VarCh.getMsgId() != 0 && i8VarCh.I0() != null && !x8.K0(i8VarCh.I0()) && (qVarC = q24.r.c(i8VarCh.I0())) != null && !x8.K0(qVarC.field_filename)) {
            qVarC.field_status = 3;
            qVarC.field_offset = 0;
            qVarC.field_createtime = System.currentTimeMillis() / 1000;
            qVarC.field_lastmodifytime = System.currentTimeMillis() / 1000;
            qVarC.U = 16840;
            q24.r.f(qVarC);
            if (qVarC.field_msglocalid == 0 || x8.K0(qVarC.field_user)) {
                m2.e("MicroMsg.VoiceRemindLogic", " failed msg id:" + qVarC.field_msglocalid + " user:" + qVarC.field_user, null);
            } else {
                i8VarCh.C1(1);
                ((k8) n8.b().v()).vb(i8VarCh.getMsgId(), i8VarCh, true);
                q24.l.da().c();
            }
        }
        return false;
    }
}
