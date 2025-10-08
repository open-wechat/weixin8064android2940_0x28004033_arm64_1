package jp4;

import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public class v extends ct4.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f281901d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f281902e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ct4.r pipeline) {
        super(pipeline);
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
    }

    @Override // ct4.f, ct4.t
    public void c() {
        super.c();
        b(new u(this));
    }

    @dt4.a
    public ft4.b handleRealTimeUploadFinishDoneAction(ct4.z state, e action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        return new y(action.f281850b);
    }

    @dt4.a
    public ft4.b handleSendFileAppMsgForCdnDoneAction(ct4.z state, j action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        int i16 = action.f281859b;
        int i17 = action.f281860c;
        i8 i8Var = action.f281861d;
        if (i16 == 0 && i17 == 0) {
            return new y(i8Var);
        }
        if (i16 != 4 || i17 != 102) {
            gp4.a.b(gp4.a.a(state), ms.a.c(i17, i16, "", 222));
            return new x();
        }
        com.tencent.mm.pluginsdk.model.app.d dVarR0 = l5.aa().R0(i8Var != null ? i8Var.getMsgId() : 0L, i8Var != null ? i8Var.V0() : null);
        StringBuilder sb6 = new StringBuilder("getFileSendStatus: isSend = true, stack = ");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        m2.j("MicroMsg.FilePreviewUtil", sb6.toString(), null);
        dVarR0.field_status = 101;
        gp4.a.c(state, dVarR0, true);
        bn4.b bVar = (bn4.b) state.i("file_app_msg");
        int i18 = bVar.f17155e + 8;
        bn4.a aVar = (bn4.a) bVar.getCustom(i18);
        if (aVar != null) {
            aVar.set(aVar.f437857d + 3, "");
        }
        bn4.a aVar2 = (bn4.a) bVar.getCustom(i18);
        if (aVar2 != null) {
            aVar2.set(aVar2.f437857d + 2, "");
        }
        gp4.a.d(state, bVar);
        qn4.c cVar = new qn4.c();
        cVar.r(bVar);
        if (i8Var != null) {
            i8Var.g1(cVar.toXml());
        }
        gp4.a.e(state, i8Var, true);
        return dVarR0.field_totalLen <= 26214400 ? new d0(i8Var, dVarR0, false) : new t(i8Var, false);
    }

    @dt4.a
    public ft4.b handleSendFileCheckBigDoneAction(ct4.z state, q action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        return new d0(action.f281886b, action.f281887c, action.f281888d);
    }

    @dt4.a
    public ft4.b handleSendSecondFileMsgCancelAction(ct4.z state, w action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        m2.s("MicroMsg.SendFilePPC.SendFileMsgSecondFlowPPC", "cancel upload, code:1, msgId:" + action.f281903b, null);
        return new ct4.v(null, 1, null);
    }

    @dt4.a
    public ft4.b handleSendSecondFileMsgError(ct4.z state, x action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        return new ct4.v(null, 1, null);
    }

    @Override // ct4.f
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
        return dVarR0.field_totalLen <= 26214400 ? new d0(i8VarA, dVarR0, true) : new t(i8VarA, true);
    }

    public final void m(ct4.z state) {
        kotlin.jvm.internal.o.g(state, "state");
        m2.j("MicroMsg.SendFilePPC.SendFileMsgSecondFlowPPC", "handleRealTimeUploadEnd sendMsg:" + this.f281901d + " cdnUpload:" + this.f281902e, null);
        if (this.f281901d && this.f281902e) {
            a(new h(gp4.a.a(state), 0));
        }
    }

    @dt4.a
    public ft4.b success(ct4.z state, y action) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        ct4.z zVar = new ct4.z();
        zVar.l("file_msg_info", action.f281904b);
        return new ct4.a0(zVar);
    }
}
