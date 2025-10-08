package fv0;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import ct4.f0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nt0.g9;
import r53.i3;
import rg0.j1;
import sn0.g0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lfv0/k;", "Lct4/f0;", "Lfv0/i;", "Lft4/b;", "Lct4/r;", "pipeline", "<init>", "(Lct4/r;)V", "plugin-messenger-foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class k extends f0<i, ft4.b> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @Override // ct4.f0
    public Object i(ct4.z zVar, ft4.b bVar, Continuation continuation) {
        i iVar = (i) bVar;
        long j16 = iVar.f233772b;
        i8 i8VarN = g0.U0.n(iVar.f233773c, j16);
        if (i8VarN == null) {
            m2.e("MicroMsg.SendMsgPPC.SendMsgInsertStgPPC", "resend msg , msg is null localid:%d", new Long(j16));
            return new ct4.v(null, 1, null);
        }
        if (i8VarN.S0() != 5) {
            m2.s("MicroMsg.SendMsgPPC.SendMsgInsertStgPPC", "msg:%d status:%d should not be resend !", new Long(i8VarN.getMsgId()), new Integer(i8VarN.S0()));
        }
        i8VarN.C1(1);
        long jO = g9.o(i8VarN.V0());
        if (jO == i8VarN.getCreateTime()) {
            jO++;
        }
        i8VarN.h1(jO);
        ((u1) ((i3) j1.s(i3.class))).Ka().vb(j16, i8VarN, true);
        return new j(j16);
    }
}
