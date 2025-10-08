package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class vd implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ SnsAdStreamVideoPlayUI f160764d;

    public vd(SnsAdStreamVideoPlayUI snsAdStreamVideoPlayUI) {
        this.f160764d = snsAdStreamVideoPlayUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        String str;
        String str2;
        int i17;
        String str3 = "onMMMenuItemSelected";
        String str4 = "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$2";
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$2");
        int itemId = menuItem.getItemId();
        SnsAdStreamVideoPlayUI snsAdStreamVideoPlayUI = this.f160764d;
        switch (itemId) {
            case 1002:
                str = "onMMMenuItemSelected";
                str2 = "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$2";
                int i18 = SnsAdStreamVideoPlayUI.L;
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
                snsAdStreamVideoPlayUI.getClass();
                SnsMethodCalculate.markStartTimeMs("doTransmit", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
                Intent intent = new Intent();
                intent.putExtra("Select_Conv_Type", 3);
                intent.putExtra("select_is_ret", true);
                intent.putExtra("mutil_select_is_ret", true);
                intent.putExtra("ad_video_title", snsAdStreamVideoPlayUI.f157043r);
                intent.putExtra("Retr_Msg_Type", 2);
                oq4.l.v(snsAdStreamVideoPlayUI, ".ui.transmit.SelectConversationUI", intent, 999);
                SnsMethodCalculate.markEndTimeMs("doTransmit", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
                break;
            case 1003:
                str = "onMMMenuItemSelected";
                str2 = "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$2";
                int i19 = SnsAdStreamVideoPlayUI.L;
                SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
                snsAdStreamVideoPlayUI.getClass();
                SnsMethodCalculate.markStartTimeMs("shareToSns", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
                Intent intent2 = new Intent();
                intent2.putExtra("Ksnsupload_link", snsAdStreamVideoPlayUI.f157037i);
                intent2.putExtra("Ksnsupload_type", 11);
                intent2.putExtra("Ksnsupload_title", snsAdStreamVideoPlayUI.f157043r);
                intent2.putExtra("Ksnsupload_imgurl", snsAdStreamVideoPlayUI.f157038m);
                intent2.putExtra("KSnsStreamVideoTotalTime", snsAdStreamVideoPlayUI.K);
                intent2.putExtra("KSnsStreamVideoWroding", snsAdStreamVideoPlayUI.H);
                intent2.putExtra("KSnsStreamVideoWebUrl", snsAdStreamVideoPlayUI.I);
                intent2.putExtra("KSnsStreamVideoAduxInfo", snsAdStreamVideoPlayUI.f157046u);
                intent2.putExtra("KSnsStreamVideoPublishId", snsAdStreamVideoPlayUI.f157047v);
                intent2.putExtra("need_result", true);
                intent2.putExtra("key_snsad_statextstr", snsAdStreamVideoPlayUI.F);
                int i26 = snsAdStreamVideoPlayUI.f157049x;
                String str5 = "sns_";
                if (i26 == mt3.o1.Sight.f306781d || i26 == mt3.o1.AdUrl.f306781d) {
                    str5 = "sns_" + snsAdStreamVideoPlayUI.A;
                } else if (i26 == mt3.o1.Chat.f306781d || i26 == mt3.o1.TalkChat.f306781d) {
                    str5 = "msg_" + snsAdStreamVideoPlayUI.B;
                } else if (i26 == mt3.o1.Fav.f306781d) {
                    str5 = "fav_" + nt0.w1.s() + "_" + snsAdStreamVideoPlayUI.C;
                }
                String strA = nt0.k2.a(str5);
                nt0.k2.d().c(strA, true).i("prePublishId", str5);
                intent2.putExtra("reportSessionId", strA);
                intent2.setClass(snsAdStreamVideoPlayUI, SnsUploadUI.class);
                snsAdStreamVideoPlayUI.startActivityForResult(intent2, y61.f.CTRL_INDEX);
                SnsMethodCalculate.markEndTimeMs("shareToSns", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
                SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
                break;
            case 1004:
                int i27 = SnsAdStreamVideoPlayUI.L;
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
                snsAdStreamVideoPlayUI.getClass();
                SnsMethodCalculate.markStartTimeMs("doFavorite", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
                DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
                ((com.tencent.mm.pluginsdk.model.y1) ((vz1.d4) bv4.n0.c(vz1.d4.class))).aa(doFavoriteEvent, 0, snsAdStreamVideoPlayUI.K, snsAdStreamVideoPlayUI.f157043r, "", snsAdStreamVideoPlayUI.f157037i, snsAdStreamVideoPlayUI.H, snsAdStreamVideoPlayUI.I, snsAdStreamVideoPlayUI.f157038m, snsAdStreamVideoPlayUI.f157039n, snsAdStreamVideoPlayUI.f157050y, snsAdStreamVideoPlayUI.f157046u, snsAdStreamVideoPlayUI.f157047v, snsAdStreamVideoPlayUI.F);
                dl.d4 d4Var = doFavoriteEvent.f51437g;
                d4Var.f212565i = snsAdStreamVideoPlayUI;
                d4Var.f212569m = 24;
                doFavoriteEvent.e();
                if (doFavoriteEvent.f51438h.f212683a != 0 || (i17 = snsAdStreamVideoPlayUI.f157049x) == 0) {
                    str = "onMMMenuItemSelected";
                    str2 = "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$2";
                } else {
                    str = "onMMMenuItemSelected";
                    str2 = "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$2";
                    mt3.s1.e(mt3.p1.Fav, snsAdStreamVideoPlayUI.f157047v, snsAdStreamVideoPlayUI.f157046u, snsAdStreamVideoPlayUI.f157048w, i17, snsAdStreamVideoPlayUI.f157050y, snsAdStreamVideoPlayUI.f157051z, snsAdStreamVideoPlayUI.A, snsAdStreamVideoPlayUI.B, snsAdStreamVideoPlayUI.C, snsAdStreamVideoPlayUI.D, 0);
                }
                if (snsAdStreamVideoPlayUI.E) {
                    pw3.x0.x0(new SnsAdClick(0, 6, snsAdStreamVideoPlayUI.f157032J.field_snsId, 11, 0));
                }
                SnsMethodCalculate.markEndTimeMs("doFavorite", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
                break;
            default:
                SnsMethodCalculate.markEndTimeMs(str3, str4);
        }
        str3 = str;
        str4 = str2;
        SnsMethodCalculate.markEndTimeMs(str3, str4);
    }
}
