package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.MessageScheduleReportStruct;
import com.tencent.mm.repairer.config.chatting.RepairerConfigMsgRemindRemake;
import com.tencent.mm.ui.AllRemindMsgUI;
import com.tencent.mm.ui.LauncherUI;

@ym.c(exportInterface = hx4.x0.class)
/* loaded from: classes7.dex */
public class ge extends a implements hx4.x0, com.tencent.mm.modelbase.u0 {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.chatting.view.l f187435e = null;

    /* renamed from: f, reason: collision with root package name */
    public String f187436f = "";

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        nt0.n8.e().a(525, this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        nt0.n8.e().s(525, this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        nt0.n8.e().s(525, this);
        com.tencent.mm.ui.chatting.view.l lVar = this.f187435e;
        if (lVar != null) {
            lVar.hide();
        }
    }

    public final String i0(com.tencent.mm.storage.i8 i8Var) {
        int iT;
        rn0.q qVarU;
        int i16;
        if (i8Var.a3() || i8Var.t2()) {
            String strJ = i8Var.j();
            return (com.tencent.mm.storage.d3.E4(i8Var.V0()) && i8Var.J0() == 0 && (iT = nt0.g9.t(strJ)) != -1) ? strJ.substring(iT + 1).trim() : strJ;
        }
        if ((i8Var.J2() || i8Var.T2()) && (qVarU = rn0.q.u(i8Var.X1())) != null && ((i16 = qVarU.f347435i) == 53 || i16 == 57)) {
            return qVarU.f347423f;
        }
        String strK6 = AllRemindMsgUI.K6(this.f186947d.g(), this.f186947d.v(), i8Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.MsgRemindComponent", "[getRemindTitle] msgId:%s type:%s title:%s", Long.valueOf(i8Var.getMsgId()), Integer.valueOf(i8Var.getType()), strK6);
        return strK6;
    }

    public final void j0(com.tencent.mm.storage.i8 i8Var) {
        String strI0 = (i8Var.a3() || i8Var.t2() || i8Var.T2() || i8Var.J2()) ? i0(i8Var) : "";
        if (qy1.d.g().c(new RepairerConfigMsgRemindRemake()) == 1) {
            this.f187435e = new com.tencent.mm.ui.chatting.view.h0(this.f186947d.g(), strI0, this.f187436f);
        } else {
            this.f187435e = new com.tencent.mm.ui.chatting.view.u(this.f186947d.g(), strI0);
        }
        this.f187435e.b(new fe(this, i8Var));
        this.f187435e.show();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(795L, 0L, 1L, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.MsgRemindComponent", "performScheduleRemindMenu", null);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.ui.chatting.view.l lVar;
        com.tencent.mm.ui.chatting.view.l lVar2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.MsgRemindComponent", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " sceneType:" + n1Var.getType(), null);
        this.f186947d.b();
        nx4.c cVar = this.f186947d;
        if (!cVar.f315261i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.MsgRemindComponent", "onSceneEnd fragment not foreground, return", null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.U0(cVar.g())) {
            Activity activityG = this.f186947d.g();
            if (com.tencent.mm.ui.ic.a(activityG, i16, i17, str, 7) || com.tencent.mm.plugin.account.ui.d.a(activityG, i16, i17, new Intent().setClass(activityG, LauncherUI.class).putExtra("Intro_Switch", true).putExtra("animation_pop_in", true).addFlags(67108864), str)) {
                return;
            }
            if (i16 == 0 && i17 == 0) {
                if (n1Var.getType() != 525) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.MsgRemindComponent", "set msg remind!", null);
                Activity activityG2 = this.f186947d.g();
                int i18 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(activityG2);
                b4Var.f198353c = this.f186947d.q().getString(R.string.fw5);
                b4Var.b(R.raw.check_mark_regular);
                b4Var.c();
                if ((qy1.d.g().c(new RepairerConfigMsgRemindRemake()) == 1) && (lVar2 = this.f187435e) != null) {
                    lVar2.a(true);
                    return;
                }
                String str2 = this.f187436f;
                MessageScheduleReportStruct messageScheduleReportStruct = new MessageScheduleReportStruct();
                messageScheduleReportStruct.f56289d = 1L;
                if (com.tencent.mm.storage.d3.E4(str2)) {
                    messageScheduleReportStruct.f56290e = 2L;
                } else {
                    messageScheduleReportStruct.f56290e = 1L;
                }
                messageScheduleReportStruct.k();
                return;
            }
            if (n1Var.getType() == 525) {
                Object[] objArr = new Object[4];
                objArr[0] = 525;
                objArr[1] = Integer.valueOf(i17);
                objArr[2] = Integer.valueOf(i16);
                objArr[3] = str == null ? "" : str;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.MsgRemindComponent", "[setMsgRemind] scene type:%s errCode:%s, errType:%s, errMsg:%s", objArr);
                tw4.e1.r(this.f186947d.g(), com.tencent.mm.sdk.platformtools.x8.K0(str) ? this.f186947d.q().getString(R.string.f48612hy4) : str, this.f186947d.q().getString(R.string.hy5));
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(795L, 4L, 1L, false);
                if ((qy1.d.g().c(new RepairerConfigMsgRemindRemake()) == 1) && (lVar = this.f187435e) != null) {
                    lVar.a(false);
                    return;
                }
                String str3 = this.f187436f;
                MessageScheduleReportStruct messageScheduleReportStruct2 = new MessageScheduleReportStruct();
                messageScheduleReportStruct2.f56289d = 2L;
                if (com.tencent.mm.storage.d3.E4(str3)) {
                    messageScheduleReportStruct2.f56290e = 2L;
                } else {
                    messageScheduleReportStruct2.f56290e = 1L;
                }
                messageScheduleReportStruct2.k();
            }
        }
    }
}
