package com.tencent.mm.ui.chatting;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.MessageScheduleReportStruct;
import java.io.IOException;
import wq4.jc5;
import wq4.qf4;

/* loaded from: classes7.dex */
public class tc implements com.tencent.mm.ui.chatting.view.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f190217a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextPreviewUI f190218b;

    public tc(TextPreviewUI textPreviewUI, com.tencent.mm.storage.i8 i8Var) {
        this.f190218b = textPreviewUI;
        this.f190217a = i8Var;
    }

    @Override // com.tencent.mm.ui.chatting.view.k
    public void a(long j16) {
        long jC = j16 - nt0.kc.c();
        TextPreviewUI textPreviewUI = this.f190218b;
        if (jC < 300000) {
            AppCompatActivity context = textPreviewUI.getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = textPreviewUI.getResources().getString(R.string.lxc);
            b4Var.b(R.raw.icons_filled_info);
            b4Var.c();
            return;
        }
        textPreviewUI.C.hide();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(795L, 1L, 1L, false);
        boolean zS = com.tencent.mm.sdk.platformtools.w4.s(textPreviewUI.getContext());
        com.tencent.mm.storage.i8 i8Var = this.f190217a;
        if (!zS) {
            tw4.e1.r(textPreviewUI.getContext(), textPreviewUI.getString(R.string.f46471wu), textPreviewUI.getString(R.string.hy5));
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
            qf4Var.f408239d = textPreviewUI.Q6(i8Var);
            jc5Var.f402274h = new com.tencent.mm.protobuf.g(qf4Var.toByteArray());
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TextPreviewUI", "[onOk] %s", e16.toString());
        }
        com.tencent.mm.modelsimple.f1 f1Var = new com.tencent.mm.modelsimple.f1(1, jc5Var);
        nt0.n8.e().g(f1Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextPreviewUI", "doScene NetSceneSetMsgRemind, timestamp:%s, %d", Long.valueOf(j16), Integer.valueOf(f1Var.hashCode()));
    }

    @Override // com.tencent.mm.ui.chatting.view.k
    public void onCancel() {
        this.f190218b.C.hide();
    }
}
