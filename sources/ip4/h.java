package ip4;

import com.tencent.mm.sdk.platformtools.m2;
import ct4.a0;
import ct4.r;
import ct4.v;
import ct4.z;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class h extends ct4.f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(r pipeline) {
        super(pipeline);
        o.g(pipeline, "pipeline");
    }

    @dt4.a
    public final ft4.b handleFileMsgProcessError(z state, a action) {
        o.g(state, "state");
        o.g(action, "action");
        m2.e("MicroMsg.SendFilePPC.SendMsgStartPPC", action.f271865b, null);
        return new v(null, 1, null);
    }

    @dt4.a
    public final ft4.b handleFillMsgEndAction(z state, b action) {
        o.g(state, "state");
        o.g(action, "action");
        return new g(action.f271866b);
    }

    @dt4.a
    public final ft4.b handlePreProcessEndAction(z state, i action) {
        o.g(state, "state");
        o.g(action, "action");
        return new d();
    }

    @Override // ct4.f
    public ft4.b l(z state) {
        o.g(state, "state");
        return new k();
    }

    @dt4.a
    public final ft4.b success(z state, e action) {
        o.g(state, "state");
        o.g(action, "action");
        z zVar = new z();
        zVar.l("file_msg_info", action.f271867b);
        return new a0(zVar);
    }
}
