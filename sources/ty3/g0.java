package ty3;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.autogen.events.SnsVideoMenuEvent;
import com.tencent.mm.autogen.mmdata.rpt.MsgFullScreenOperateReportStruct;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.q7;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.p2;
import dl.fx;
import java.util.Arrays;
import tw4.t4;
import wq4.q84;

/* loaded from: classes4.dex */
public final class g0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f368159d;

    public g0(j0 j0Var) {
        this.f368159d = j0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC$menuItemSelectedListener$1");
        int itemId = menuItem.getItemId();
        j0 j0Var = this.f368159d;
        if (itemId == 1003) {
            SnsInfo snsInfoJ1 = l4.ic().J1(j0.B3(j0Var));
            if (snsInfoJ1 == null) {
                SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC$menuItemSelectedListener$1");
                return;
            }
            SnsVideoMenuEvent snsVideoMenuEvent = new SnsVideoMenuEvent();
            fx fxVar = snsVideoMenuEvent.f52191g;
            fxVar.f212870a = 1;
            fxVar.f212874e = 4097;
            fxVar.f212873d = j0.B3(j0Var);
            snsVideoMenuEvent.e();
            q7.f154857a.c(snsInfoJ1, 1);
            SnsMethodCalculate.markStartTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
            m2.j("MicroMsg.SnsFullScreenMediaReporter", "reportMediaOperate >> 2 5", null);
            MsgFullScreenOperateReportStruct msgFullScreenOperateReportStruct = new MsgFullScreenOperateReportStruct();
            msgFullScreenOperateReportStruct.f56364e = (long) 2;
            msgFullScreenOperateReportStruct.f56363d = (long) 5;
            msgFullScreenOperateReportStruct.f56365f = 3L;
            msgFullScreenOperateReportStruct.k();
            SnsMethodCalculate.markEndTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
        } else if (itemId == 1004) {
            Intent intent = new Intent();
            SnsInfo snsInfoJ12 = l4.ic().J1(j0.B3(j0Var));
            if (snsInfoJ12 == null) {
                SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC$menuItemSelectedListener$1");
                return;
            }
            m2.j("MicroMsg.SnsOnlineVideoActivity", "expose id " + snsInfoJ12.getSnsId(), null);
            intent.putExtra("k_expose_msg_id", snsInfoJ12.getSnsId());
            intent.putExtra("k_username", snsInfoJ12.field_userName);
            intent.putExtra("showShare", false);
            String KExposeH5Url = p2.f196340a;
            kotlin.jvm.internal.o.f(KExposeH5Url, "KExposeH5Url");
            String str = String.format(KExposeH5Url, Arrays.copyOf(new Object[]{33}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
            intent.putExtra("rawUrl", str);
            oq4.l.j(j0Var.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        } else if (itemId == 1006) {
            SnsVideoMenuEvent snsVideoMenuEvent2 = new SnsVideoMenuEvent();
            fx fxVar2 = snsVideoMenuEvent2.f52191g;
            fxVar2.f212870a = 2;
            fxVar2.f212871b = 17;
            SnsMethodCalculate.markStartTimeMs("access$getScene$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
            int i17 = j0Var.f368173e;
            SnsMethodCalculate.markEndTimeMs("access$getScene$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
            fxVar2.f212872c = i17 == 0;
            fxVar2.f212873d = j0.B3(j0Var);
            snsVideoMenuEvent2.e();
            SnsMethodCalculate.markStartTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
            m2.j("MicroMsg.SnsFullScreenMediaReporter", "reportMediaOperate >> 2 8", null);
            MsgFullScreenOperateReportStruct msgFullScreenOperateReportStruct2 = new MsgFullScreenOperateReportStruct();
            msgFullScreenOperateReportStruct2.f56364e = (long) 2;
            msgFullScreenOperateReportStruct2.f56363d = (long) 8;
            msgFullScreenOperateReportStruct2.f56365f = 3L;
            msgFullScreenOperateReportStruct2.k();
            SnsMethodCalculate.markEndTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
        } else if (itemId == 1008) {
            SnsInfo snsInfoJ13 = l4.ic().J1(j0.B3(j0Var));
            if (snsInfoJ13 == null) {
                SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC$menuItemSelectedListener$1");
                return;
            }
            Intent intent2 = new Intent();
            if (snsInfoJ13.getTimeLine().ContentObj.f408747e == 15 && ((q84) snsInfoJ13.getTimeLine().ContentObj.f408750h.get(0)) == null) {
                m2.s("MicroMsg.SnsOnlineVideoActivity", "send sight fail, mediaObj is null", null);
                SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC$menuItemSelectedListener$1");
                return;
            } else {
                intent2.putExtra("exdevice_open_scene_type", 2);
                intent2.putExtra("sns_local_id", j0.B3(j0Var));
                intent2.putExtra("sns_send_data_ui_activity", true);
                oq4.l.u(j0Var.getContext(), ".ui.chatting.ChattingSendDataToDeviceUI", intent2, null);
            }
        } else if (itemId == 1013) {
            SnsVideoMenuEvent snsVideoMenuEvent3 = new SnsVideoMenuEvent();
            fx fxVar3 = snsVideoMenuEvent3.f52191g;
            fxVar3.f212870a = 3;
            fxVar3.f212873d = j0.B3(j0Var);
            snsVideoMenuEvent3.e();
            SnsMethodCalculate.markStartTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
            m2.j("MicroMsg.SnsFullScreenMediaReporter", "reportMediaOperate >> 2 6", null);
            MsgFullScreenOperateReportStruct msgFullScreenOperateReportStruct3 = new MsgFullScreenOperateReportStruct();
            msgFullScreenOperateReportStruct3.f56364e = (long) 2;
            msgFullScreenOperateReportStruct3.f56363d = (long) 6;
            msgFullScreenOperateReportStruct3.f56365f = 3L;
            msgFullScreenOperateReportStruct3.k();
            SnsMethodCalculate.markEndTimeMs("reportMediaOperate", "com.tencent.mm.plugin.sns.report.SnsFullScreenMediaReporter");
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC$menuItemSelectedListener$1");
    }
}
