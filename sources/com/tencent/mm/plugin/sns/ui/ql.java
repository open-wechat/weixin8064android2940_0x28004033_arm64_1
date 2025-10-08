package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.autogen.events.SnsVideoMenuEvent;
import com.tencent.mm.autogen.mmdata.rpt.MsgFullScreenOperateReportStruct;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class ql implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsOnlineVideoActivity f160384d;

    public ql(SnsOnlineVideoActivity snsOnlineVideoActivity) {
        this.f160384d = snsOnlineVideoActivity;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$17");
        int itemId = menuItem.getItemId();
        SnsOnlineVideoActivity snsOnlineVideoActivity = this.f160384d;
        if (itemId == 1003) {
            int i17 = SnsOnlineVideoActivity.f157536t1;
            SnsMethodCalculate.markStartTimeMs("access$2502", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            snsOnlineVideoActivity.f157559w = true;
            SnsMethodCalculate.markEndTimeMs("access$2502", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            SnsVideoMenuEvent snsVideoMenuEvent = new SnsVideoMenuEvent();
            dl.fx fxVar = snsVideoMenuEvent.f52191g;
            fxVar.f212870a = 1;
            fxVar.f212874e = 4097;
            fxVar.f212873d = SnsOnlineVideoActivity.O6(snsOnlineVideoActivity);
            snsVideoMenuEvent.e();
            com.tencent.mm.plugin.sns.model.q7.f154857a.c(SnsOnlineVideoActivity.M6(snsOnlineVideoActivity), 1);
            SnsMethodCalculate.markStartTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFullScreenMediaReporter", "reportMediaOperate >> 2 5", null);
            MsgFullScreenOperateReportStruct msgFullScreenOperateReportStruct = new MsgFullScreenOperateReportStruct();
            msgFullScreenOperateReportStruct.f56364e = 2;
            msgFullScreenOperateReportStruct.f56363d = 5;
            msgFullScreenOperateReportStruct.f56365f = 3L;
            msgFullScreenOperateReportStruct.k();
            SnsMethodCalculate.markEndTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
        } else if (itemId == 1004) {
            Intent intent = new Intent();
            SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(SnsOnlineVideoActivity.O6(snsOnlineVideoActivity));
            if (snsInfoJ1 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsOnlineVideoActivity", "expose id " + snsInfoJ1.getSnsId(), null);
            }
            intent.putExtra("k_expose_msg_id", snsInfoJ1 == null ? 0 : snsInfoJ1.getSnsId());
            intent.putExtra("k_username", snsInfoJ1 == null ? "" : snsInfoJ1.field_userName);
            intent.putExtra("showShare", false);
            intent.putExtra("rawUrl", String.format(com.tencent.mm.ui.p2.f196340a, 33));
            oq4.l.j(snsOnlineVideoActivity, "webview", ".ui.tools.WebViewUI", intent, null);
        } else if (itemId == 1006) {
            SnsVideoMenuEvent snsVideoMenuEvent2 = new SnsVideoMenuEvent();
            dl.fx fxVar2 = snsVideoMenuEvent2.f52191g;
            fxVar2.f212870a = 2;
            fxVar2.f212871b = 17;
            int i18 = SnsOnlineVideoActivity.f157536t1;
            SnsMethodCalculate.markStartTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            int i19 = snsOnlineVideoActivity.f157542i;
            SnsMethodCalculate.markEndTimeMs("access$3500", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
            fxVar2.f212872c = i19 == 0;
            fxVar2.f212873d = SnsOnlineVideoActivity.O6(snsOnlineVideoActivity);
            snsVideoMenuEvent2.e();
            SnsMethodCalculate.markStartTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFullScreenMediaReporter", "reportMediaOperate >> 2 8", null);
            MsgFullScreenOperateReportStruct msgFullScreenOperateReportStruct2 = new MsgFullScreenOperateReportStruct();
            msgFullScreenOperateReportStruct2.f56364e = 2;
            msgFullScreenOperateReportStruct2.f56363d = 8;
            msgFullScreenOperateReportStruct2.f56365f = 3L;
            msgFullScreenOperateReportStruct2.k();
            SnsMethodCalculate.markEndTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
        } else if (itemId == 1008) {
            SnsInfo snsInfoJ12 = com.tencent.mm.plugin.sns.model.l4.ic().J1(SnsOnlineVideoActivity.O6(snsOnlineVideoActivity));
            if (snsInfoJ12 == null) {
                SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$17");
                return;
            }
            Intent intent2 = new Intent();
            if (snsInfoJ12.getTimeLine().ContentObj.f408747e == 15 && ((q84) snsInfoJ12.getTimeLine().ContentObj.f408750h.get(0)) == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsOnlineVideoActivity", "send sight fail, mediaObj is null", null);
                SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$17");
                return;
            } else {
                intent2.putExtra("exdevice_open_scene_type", 2);
                intent2.putExtra("sns_local_id", SnsOnlineVideoActivity.O6(snsOnlineVideoActivity));
                intent2.putExtra("sns_send_data_ui_activity", true);
                oq4.l.u(snsOnlineVideoActivity, ".ui.chatting.ChattingSendDataToDeviceUI", intent2, null);
            }
        } else if (itemId == 1013) {
            SnsVideoMenuEvent snsVideoMenuEvent3 = new SnsVideoMenuEvent();
            dl.fx fxVar3 = snsVideoMenuEvent3.f52191g;
            fxVar3.f212870a = 3;
            fxVar3.f212873d = SnsOnlineVideoActivity.O6(snsOnlineVideoActivity);
            snsVideoMenuEvent3.e();
            SnsMethodCalculate.markStartTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsFullScreenMediaReporter", "reportMediaOperate >> 2 6", null);
            MsgFullScreenOperateReportStruct msgFullScreenOperateReportStruct3 = new MsgFullScreenOperateReportStruct();
            msgFullScreenOperateReportStruct3.f56364e = 2;
            msgFullScreenOperateReportStruct3.f56363d = 6;
            msgFullScreenOperateReportStruct3.f56365f = 3L;
            msgFullScreenOperateReportStruct3.k();
            SnsMethodCalculate.markEndTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$17");
    }
}
