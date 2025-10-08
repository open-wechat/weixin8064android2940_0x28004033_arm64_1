package jp4;

import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class i extends v {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @Override // jp4.v
    @dt4.a
    public ft4.b handleRealTimeUploadFinishDoneAction(ct4.z state, e action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        return super.handleRealTimeUploadFinishDoneAction(state, action);
    }

    @Override // jp4.v
    @dt4.a
    public ft4.b handleSendFileAppMsgForCdnDoneAction(ct4.z state, j action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        return super.handleSendFileAppMsgForCdnDoneAction(state, action);
    }

    @Override // jp4.v
    @dt4.a
    public ft4.b handleSendFileCheckBigDoneAction(ct4.z state, q action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        return super.handleSendFileCheckBigDoneAction(state, action);
    }

    @Override // jp4.v
    @dt4.a
    public ft4.b handleSendSecondFileMsgCancelAction(ct4.z state, w action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        return super.handleSendSecondFileMsgCancelAction(state, action);
    }

    @Override // jp4.v
    @dt4.a
    public ft4.b handleSendSecondFileMsgError(ct4.z state, x action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        return super.handleSendSecondFileMsgError(state, action);
    }

    @Override // jp4.v, ct4.f
    public ft4.b l(ct4.z state) {
        kotlin.jvm.internal.o.g(state, "state");
        i8 i8VarA = gp4.a.a(state);
        com.tencent.mm.pluginsdk.model.app.d dVarR0 = l5.aa().R0(i8VarA.getMsgId(), i8VarA.V0());
        if (dVarR0 == null) {
            gp4.a.b(i8VarA, ms.a.d(-5));
            return new x();
        }
        gp4.a.c(state, dVarR0, false);
        bn4.b bVar = new bn4.b();
        String strJ = i8VarA.j();
        if (strJ == null) {
            strJ = "";
        }
        bVar.fromXml(strJ);
        gp4.a.d(state, bVar);
        if (state.e("file_is_real_time_upload", false)) {
            if (i8VarA.S0() == 2) {
                this.f281901d = true;
            } else if (i8VarA.S0() == 1) {
                a(new d(i8VarA));
            }
        }
        return new d0(i8VarA, dVarR0, true);
    }

    @Override // jp4.v
    @dt4.a
    public ft4.b success(ct4.z state, y action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        return super.success(state, action);
    }
}
