package vz4;

import android.app.Activity;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class c1 {
    public c1(kotlin.jvm.internal.i iVar) {
    }

    public static final void a(c1 c1Var, com.tencent.mm.ui.chatting.viewitems.a0 a0Var, nx4.c cVar, i8 i8Var, String str, tz4.w0 w0Var, boolean z16) {
        rn0.q qVarU;
        c1Var.getClass();
        String strX1 = i8Var.X1();
        w0Var.c(new z0(cVar, i8Var));
        if (strX1 != null) {
            qVarU = rn0.q.u(strX1);
            rn0.m0.a(strX1);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgRecordMvvm", "amessage, msgid:%s, user:%s", Long.valueOf(i8Var.getMsgId()), str);
            qVarU = null;
        }
        if (qVarU == null) {
            return;
        }
        int i16 = vr.u1.f385576e1;
        bv4.m mVarC = bv4.n0.c(vr.u1.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        vr.u1 u1Var = (vr.u1) mVarC;
        Activity activityG = cVar.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        qn4.c cVar2 = new qn4.c();
        String strX12 = i8Var.X1();
        if (strX12 == null) {
            strX12 = "";
        }
        cVar2.fromXml(strX12);
        w0Var.c(new b1(i8Var, cVar, ((pz4.q) u1Var).aa(activityG, cVar2), a0Var));
    }
}
