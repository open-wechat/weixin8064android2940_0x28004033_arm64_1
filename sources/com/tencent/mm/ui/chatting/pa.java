package com.tencent.mm.ui.chatting;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.MessageScheduleReportStruct;
import java.io.IOException;
import wq4.jc5;
import wq4.qf4;

/* loaded from: classes7.dex */
public class pa implements com.tencent.mm.ui.chatting.view.k {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.chatting.view.u f189845a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189846b;

    /* renamed from: c */
    public final /* synthetic */ na f189847c;

    public pa(na naVar, com.tencent.mm.ui.chatting.view.u uVar, com.tencent.mm.storage.i8 i8Var) {
        this.f189847c = naVar;
        this.f189845a = uVar;
        this.f189846b = i8Var;
    }

    @Override // com.tencent.mm.ui.chatting.view.k
    public void a(long j16) {
        long jC = j16 - nt0.kc.c();
        na naVar = this.f189847c;
        if (jC < 300000) {
            Activity activityG = naVar.f189784a.g();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(activityG);
            b4Var.f198353c = naVar.f189784a.q().getString(R.string.lxc);
            b4Var.b(R.raw.icons_filled_info);
            b4Var.c();
            return;
        }
        this.f189845a.hide();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(795L, 1L, 1L, false);
        boolean zS = com.tencent.mm.sdk.platformtools.w4.s(naVar.f189784a.g());
        com.tencent.mm.storage.i8 i8Var = this.f189846b;
        if (!zS) {
            tw4.e1.r(naVar.f189784a.g(), naVar.f189784a.q().getString(R.string.wu), naVar.f189784a.q().getString(R.string.hy5));
            String strV0 = i8Var.V0();
            MessageScheduleReportStruct messageScheduleReportStruct = new MessageScheduleReportStruct();
            messageScheduleReportStruct.f56289d = 2L;
            if (com.tencent.mm.storage.d3.E4(strV0)) {
                messageScheduleReportStruct.f56290e = 2L;
            } else {
                messageScheduleReportStruct.f56290e = 1L;
            }
            messageScheduleReportStruct.k();
            return;
        }
        jc5 jc5Var = new jc5();
        jc5Var.f402272f = (int) (j16 / 1000);
        jc5Var.f402271e = 1;
        jc5Var.f402273g = 1;
        try {
            qf4 qf4Var = new qf4();
            qf4Var.f408241f = i8Var.V0();
            qf4Var.f408242g = i8Var.P0();
            qf4Var.f408239d = naVar.c(i8Var);
            jc5Var.f402274h = new com.tencent.mm.protobuf.g(qf4Var.toByteArray());
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMChattingSpanClickCallback", "[onOk] %s", e16.toString());
        }
        com.tencent.mm.modelsimple.f1 f1Var = new com.tencent.mm.modelsimple.f1(1, jc5Var);
        nt0.n8.e().g(f1Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMChattingSpanClickCallback", "doScene NetSceneSetMsgRemind, timestamp:%s, %d", Long.valueOf(j16), Integer.valueOf(f1Var.hashCode()));
    }

    @Override // com.tencent.mm.ui.chatting.view.k
    public void onCancel() {
        this.f189845a.hide();
    }
}
