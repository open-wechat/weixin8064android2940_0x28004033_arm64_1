package fv0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import dv0.t1;

/* loaded from: classes7.dex */
public final class r extends ct4.f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @Override // ct4.f, ct4.t
    public void c() {
        super.c();
    }

    @dt4.a
    public final ft4.b handleMsgCommonFillMsgActionDone(ct4.z state, f action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        return new g(action.f233769b);
    }

    @dt4.a
    public final ft4.b handleMsgInsertInitStgActionDone(ct4.z state, h action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        return new l(action.f233771b);
    }

    @dt4.a
    public final ft4.b handleResendMsgInfoDealActionDone(ct4.z state, j action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        return new l(action.f233774b);
    }

    @dt4.a
    public final ft4.b handleSendMsgInitAction(ct4.z state, p action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        if (m().f216436g != 0 && m().f216436g != -1) {
            m2.j("MicroMsg.SendMsgMainFlowPPC", "handleSendMsgInitAction resend", null);
            state.l("PPCKey_LocalMsgId", Long.valueOf(m().f216436g));
            state.l("PPCKey_IsResend", Boolean.TRUE);
            return new i(m().f216436g, m().f216431b);
        }
        if (m().f216433d.length() == 0) {
            m2.j("MicroMsg.SendMsgMainFlowPPC", "handleSendMsgInitAction content.isEmpty", null);
            return new l(0L);
        }
        m2.j("MicroMsg.SendMsgMainFlowPPC", "handleSendMsgInitAction content.isNotEmpty", null);
        return new e(new i8());
    }

    @Override // ct4.f
    public ft4.b l(ct4.z state) {
        kotlin.jvm.internal.o.g(state, "state");
        return new p();
    }

    public final t1 m() {
        Object objD = h().d("PPCKey_Params");
        kotlin.jvm.internal.o.d(objD);
        return (t1) objD;
    }

    @dt4.a
    public final ft4.b success(ct4.z state, m action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        ct4.z zVar = new ct4.z();
        zVar.l("PPCKey_LocalMsgId", Long.valueOf(action.f233776b));
        return new ct4.a0(zVar);
    }
}
