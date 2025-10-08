package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.SnsFavFeedForDataReportEvent;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class kn implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsSightPlayerUI f159668d;

    public kn(SnsSightPlayerUI snsSightPlayerUI) {
        this.f159668d = snsSightPlayerUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$14");
        int itemId = menuItem.getItemId();
        SnsSightPlayerUI snsSightPlayerUI = this.f159668d;
        if (itemId == 1) {
            Intent intent = new Intent();
            SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(SnsSightPlayerUI.U6(snsSightPlayerUI));
            if (snsInfoJ1 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSightPlayerUI", "expose id " + snsInfoJ1.getSnsId(), null);
            }
            intent.putExtra("k_expose_msg_id", snsInfoJ1 == null ? 0 : snsInfoJ1.getSnsId());
            intent.putExtra("k_username", snsInfoJ1 == null ? "" : snsInfoJ1.field_userName);
            intent.putExtra("showShare", false);
            intent.putExtra("rawUrl", String.format(com.tencent.mm.ui.p2.f196340a, 33));
            oq4.l.j(snsSightPlayerUI, "webview", ".ui.tools.WebViewUI", intent, null);
        } else if (itemId == 2) {
            SnsInfo snsInfoJ12 = com.tencent.mm.plugin.sns.model.l4.ic().J1(SnsSightPlayerUI.U6(snsSightPlayerUI));
            if (snsInfoJ12 == null) {
                SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$14");
                return;
            }
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            dy3.a.e(doFavoriteEvent, snsInfoJ12);
            dl.d4 d4Var = doFavoriteEvent.f51437g;
            d4Var.f212565i = snsSightPlayerUI;
            d4Var.f212569m = 17;
            doFavoriteEvent.e();
            SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
            boolean z16 = snsSightPlayerUI.f157592i;
            SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
            if (z16) {
                pw3.x0.x0(new SnsAdClick(SnsSightPlayerUI.L6(snsSightPlayerUI), 5, snsInfoJ12.field_snsId, 11, 0));
                mt3.s1.d(mt3.q1.Sight, mt3.p1.Fav, mt3.r1.Full, 0, snsInfoJ12, SnsSightPlayerUI.L6(snsSightPlayerUI));
            }
            if (SnsSightPlayerUI.L6(snsSightPlayerUI) == 0) {
                SnsFavFeedForDataReportEvent snsFavFeedForDataReportEvent = new SnsFavFeedForDataReportEvent();
                String localid = snsInfoJ12.getLocalid();
                dl.mv mvVar = snsFavFeedForDataReportEvent.f52146g;
                mvVar.f213617b = localid;
                mvVar.f213616a = pw3.x0.V(snsInfoJ12);
                snsFavFeedForDataReportEvent.e();
            }
        } else if (itemId == 3) {
            int i17 = SnsSightPlayerUI.Z;
            SnsMethodCalculate.markStartTimeMs("access$2502", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
            snsSightPlayerUI.f157599s = true;
            SnsMethodCalculate.markEndTimeMs("access$2502", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI");
            Intent intent2 = new Intent();
            intent2.putExtra("Select_Conv_Type", 3);
            intent2.putExtra("select_is_ret", true);
            intent2.putExtra("mutil_select_is_ret", true);
            intent2.putExtra("image_path", SnsSightPlayerUI.T6(snsSightPlayerUI));
            intent2.putExtra("Retr_Msg_Type", 11);
            oq4.l.v(snsSightPlayerUI, ".ui.transmit.SelectConversationUI", intent2, 4097);
        } else if (itemId == 4) {
            SnsInfo snsInfoJ13 = com.tencent.mm.plugin.sns.model.l4.ic().J1(SnsSightPlayerUI.U6(snsSightPlayerUI));
            if (snsInfoJ13 == null) {
                SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$14");
                return;
            }
            Intent intent3 = new Intent();
            if (snsInfoJ13.getTimeLine().ContentObj.f408747e == 15 && ((q84) snsInfoJ13.getTimeLine().ContentObj.f408750h.get(0)) == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsSightPlayerUI", "send sight fail, mediaObj is null", null);
                SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$14");
                return;
            } else {
                intent3.putExtra("exdevice_open_scene_type", 2);
                intent3.putExtra("sns_local_id", SnsSightPlayerUI.U6(snsSightPlayerUI));
                intent3.putExtra("sns_send_data_ui_activity", true);
                oq4.l.u(snsSightPlayerUI, ".ui.chatting.ChattingSendDataToDeviceUI", intent3, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$14");
    }
}
