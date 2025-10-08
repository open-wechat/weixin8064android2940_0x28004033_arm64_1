package ww;

import com.tencent.mm.autogen.mmdata.rpt.MsgRefactorReportStruct;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class i1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f417700d;

    /* renamed from: e */
    public final /* synthetic */ j1 f417701e;

    /* renamed from: f */
    public final /* synthetic */ i8 f417702f;

    /* renamed from: g */
    public final /* synthetic */ String f417703g;

    public i1(String str, j1 j1Var, i8 i8Var, String str2) {
        this.f417700d = str;
        this.f417701e = j1Var;
        this.f417702f = i8Var;
        this.f417703g = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f417700d;
        if (this.f417701e.f417704d.add(z2.a(str))) {
            MsgRefactorReportStruct msgRefactorReportStruct = new MsgRefactorReportStruct();
            msgRefactorReportStruct.p("msg_check_talker");
            msgRefactorReportStruct.s(str);
            i8 i8Var = this.f417702f;
            msgRefactorReportStruct.f56375h = msgRefactorReportStruct.b("msgTalker", i8Var.V0(), true);
            msgRefactorReportStruct.f56374g = i8Var.getType();
            msgRefactorReportStruct.f56376i = i8Var.getMsgId();
            msgRefactorReportStruct.f56377j = i8Var.P0();
            msgRefactorReportStruct.r(this.f417703g);
            msgRefactorReportStruct.f56379l = msgRefactorReportStruct.b("str2", v55.n.a(i8Var).name(), true);
            msgRefactorReportStruct.f56380m = msgRefactorReportStruct.b("str3", String.valueOf(i8Var.getCreateTime()), true);
            msgRefactorReportStruct.q(com.tencent.mm.sdk.platformtools.z.f182620e);
            msgRefactorReportStruct.k();
        }
    }
}
