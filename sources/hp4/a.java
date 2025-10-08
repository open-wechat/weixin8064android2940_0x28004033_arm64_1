package hp4;

import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import ct4.a0;
import ct4.r;
import ct4.v;
import ct4.z;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a extends ct4.f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(r pipeline) {
        super(pipeline);
        o.g(pipeline, "pipeline");
    }

    @dt4.a
    public final ft4.b handleFileMsgProcessError(z state, f action) {
        o.g(state, "state");
        o.g(action, "action");
        return new v(null, 1, null);
    }

    @Override // ct4.f
    public ft4.b l(z state) {
        o.g(state, "state");
        i8 i8Var = (i8) state.i("file_msg_info");
        h().l("file_app_attach_info", l5.aa().R0(i8Var.getMsgId(), i8Var.V0()));
        m2.j("MicroMsg.SendFilePPC.SendFileMsgFirstFlowPPC", "send SendFileUploadStartAction", null);
        return new e(i8Var);
    }

    @dt4.a
    public final ft4.b success(z state, d action) {
        o.g(state, "state");
        o.g(action, "action");
        m2.j("MicroMsg.SendFilePPC.SendFileMsgFirstFlowPPC", "SendFileMsgFirstFlowPPC success", null);
        z zVar = new z();
        zVar.l("file_msg_info", action.f264313b);
        return new a0(zVar);
    }
}
