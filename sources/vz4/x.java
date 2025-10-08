package vz4;

import com.tencent.mm.autogen.mmdata.rpt.SendFileActionReportStruct;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rn0.q f387789d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f387790e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f387791f;

    public x(rn0.q qVar, i8 i8Var, int i16) {
        this.f387789d = qVar;
        this.f387790e = i8Var;
        this.f387791f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i8 i8Var = this.f387790e;
        rn0.q qVarU = this.f387789d;
        if (qVarU == null) {
            qVarU = rn0.q.u(i8Var.j());
        }
        SendFileActionReportStruct sendFileActionReportStruct = new SendFileActionReportStruct();
        sendFileActionReportStruct.f57262d = this.f387791f;
        sendFileActionReportStruct.f57263e = qVarU != null ? qVarU.f347447l : 0L;
        String str = qVarU != null ? qVarU.f347455n : null;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        sendFileActionReportStruct.f57264f = sendFileActionReportStruct.b("FileExt", lowerCase, true);
        sendFileActionReportStruct.f57265g = sendFileActionReportStruct.b("ChatName", i8Var.V0(), true);
        tn0.b bVar = qVarU != null ? (tn0.b) qVarU.x(tn0.b.class) : null;
        sendFileActionReportStruct.f57266h = sendFileActionReportStruct.b("MsgSvrId", String.valueOf(bVar != null ? Long.valueOf(bVar.f365970b) : null), true);
        sendFileActionReportStruct.f57267i = 1L;
        sendFileActionReportStruct.k();
    }
}
