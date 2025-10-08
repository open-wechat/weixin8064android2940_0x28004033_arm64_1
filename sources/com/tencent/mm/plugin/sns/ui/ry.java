package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.os.SystemClock;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class ry implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sy f160532a;

    public ry(sy syVar) {
        this.f160532a = syVar;
    }

    @Override // tw4.c1
    public void l(int i16) {
        String str;
        String str2;
        String str3;
        String str4;
        int i17;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$3$1");
        sy syVar = this.f160532a;
        if (i16 == 0) {
            str = "onClick";
            str2 = "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$3$1";
            Intent intent = new Intent();
            intent.putExtra("Select_Conv_Type", 3);
            intent.putExtra("select_is_ret", true);
            intent.putExtra("mutil_select_is_ret", true);
            VideoAdPlayerUI videoAdPlayerUI = syVar.f160628d;
            int i18 = VideoAdPlayerUI.U;
            SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            String str5 = videoAdPlayerUI.f157940s;
            SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            intent.putExtra("ad_video_title", str5);
            intent.putExtra("Retr_Msg_Type", 2);
            oq4.l.v(syVar.f160628d, ".ui.transmit.SelectConversationUI", intent, 4097);
        } else if (i16 == 1) {
            str = "onClick";
            str2 = "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$3$1";
            VideoAdPlayerUI videoAdPlayerUI2 = syVar.f160628d;
            int i19 = VideoAdPlayerUI.U;
            SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            videoAdPlayerUI2.getClass();
            SnsMethodCalculate.markStartTimeMs("shareSns", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            Intent intent2 = new Intent();
            intent2.putExtra("Ksnsupload_link", videoAdPlayerUI2.f157934m);
            intent2.putExtra("Ksnsupload_type", 11);
            intent2.putExtra("Ksnsupload_title", videoAdPlayerUI2.f157940s);
            intent2.putExtra("Ksnsupload_imgurl", videoAdPlayerUI2.f157936o);
            intent2.putExtra("KSnsStreamVideoTotalTime", videoAdPlayerUI2.K.A);
            intent2.putExtra("KSnsStreamVideoWroding", videoAdPlayerUI2.f157941t);
            intent2.putExtra("KSnsStreamVideoWebUrl", videoAdPlayerUI2.f157942u);
            intent2.putExtra("KSnsStreamVideoAduxInfo", videoAdPlayerUI2.f157943v);
            intent2.putExtra("KSnsStreamVideoPublishId", videoAdPlayerUI2.f157944w);
            intent2.putExtra("need_result", true);
            intent2.putExtra("key_snsad_statextstr", videoAdPlayerUI2.f157928J);
            int i26 = videoAdPlayerUI2.f157946y;
            String str6 = "sns_";
            if (i26 == mt3.o1.Sight.f306781d || i26 == mt3.o1.AdUrl.f306781d) {
                str6 = "sns_" + videoAdPlayerUI2.B;
            } else if (i26 == mt3.o1.Chat.f306781d || i26 == mt3.o1.TalkChat.f306781d) {
                str6 = "msg_" + videoAdPlayerUI2.C;
            } else if (i26 == mt3.o1.Fav.f306781d) {
                str6 = "fav_" + nt0.w1.s() + "_" + videoAdPlayerUI2.D;
            }
            String strA = nt0.k2.a(str6);
            nt0.k2.d().c(strA, true).i("prePublishId", str6);
            intent2.putExtra("reportSessionId", strA);
            oq4.l.n(videoAdPlayerUI2, "sns", ".ui.SnsUploadUI", intent2, 4098);
            if (videoAdPlayerUI2.M != 0) {
                nt3.b bVar = videoAdPlayerUI2.f157931g.f306647i;
                int iElapsedRealtime = bVar.f314649c;
                if (videoAdPlayerUI2.Q) {
                    long j16 = bVar.f314653g;
                    if (j16 != 0) {
                        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        iElapsedRealtime += (int) ((SystemClock.elapsedRealtime() - j16) / 1000);
                    }
                }
                com.tencent.mm.modelstat.u uVar = new com.tencent.mm.modelstat.u(13228, "1,4," + iElapsedRealtime + "," + videoAdPlayerUI2.N + "," + videoAdPlayerUI2.P + "," + com.tencent.mm.sdk.platformtools.x8.i1() + "," + videoAdPlayerUI2.L + "," + videoAdPlayerUI2.f157939r, (int) com.tencent.mm.sdk.platformtools.x8.i1());
                rg0.j1.i();
                rg0.j1.n().f345592b.g(uVar);
            }
            SnsMethodCalculate.markEndTimeMs("shareSns", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        } else {
            if (i16 != 2) {
                str3 = "onClick";
                str4 = "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$3$1";
                SnsMethodCalculate.markEndTimeMs(str3, str4);
            }
            VideoAdPlayerUI videoAdPlayerUI3 = syVar.f160628d;
            int i27 = VideoAdPlayerUI.U;
            SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            videoAdPlayerUI3.getClass();
            SnsMethodCalculate.markStartTimeMs("favVideo", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            vz1.d4 d4Var = (vz1.d4) bv4.n0.c(vz1.d4.class);
            q84 q84Var = videoAdPlayerUI3.K;
            str = "onClick";
            str2 = "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI$3$1";
            ((com.tencent.mm.pluginsdk.model.y1) d4Var).aa(doFavoriteEvent, 0, q84Var.A, videoAdPlayerUI3.f157940s, "", q84Var.f408126x, videoAdPlayerUI3.f157941t, videoAdPlayerUI3.f157942u, videoAdPlayerUI3.f157936o, videoAdPlayerUI3.f157933i, videoAdPlayerUI3.f157947z, videoAdPlayerUI3.f157943v, videoAdPlayerUI3.f157944w, videoAdPlayerUI3.f157928J);
            dl.d4 d4Var2 = doFavoriteEvent.f51437g;
            d4Var2.f212565i = videoAdPlayerUI3;
            d4Var2.f212569m = 24;
            doFavoriteEvent.e();
            if (doFavoriteEvent.f51438h.f212683a == 0 && (i17 = videoAdPlayerUI3.f157946y) != 0) {
                mt3.s1.e(mt3.p1.Fav, videoAdPlayerUI3.f157944w, videoAdPlayerUI3.f157943v, videoAdPlayerUI3.f157945x, i17, videoAdPlayerUI3.f157947z, videoAdPlayerUI3.A, videoAdPlayerUI3.B, videoAdPlayerUI3.C, videoAdPlayerUI3.D, videoAdPlayerUI3.E, 0);
            }
            if (videoAdPlayerUI3.f157938q) {
                pw3.x0.x0(new SnsAdClick(0, 6, videoAdPlayerUI3.T.field_snsId, 11, 0));
            }
            if (videoAdPlayerUI3.M != 0) {
                nt3.b bVar2 = videoAdPlayerUI3.f157931g.f306647i;
                int iElapsedRealtime2 = bVar2.f314649c;
                if (videoAdPlayerUI3.Q) {
                    long j17 = bVar2.f314653g;
                    if (j17 != 0) {
                        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                        iElapsedRealtime2 += (int) ((SystemClock.elapsedRealtime() - j17) / 1000);
                    }
                }
                com.tencent.mm.modelstat.u uVar2 = new com.tencent.mm.modelstat.u(13228, "1,5," + iElapsedRealtime2 + "," + videoAdPlayerUI3.N + "," + videoAdPlayerUI3.P + "," + com.tencent.mm.sdk.platformtools.x8.i1() + "," + videoAdPlayerUI3.L + "," + videoAdPlayerUI3.f157939r, (int) com.tencent.mm.sdk.platformtools.x8.i1());
                rg0.j1.i();
                rg0.j1.n().f345592b.g(uVar2);
            }
            SnsMethodCalculate.markEndTimeMs("favVideo", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
            SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.VideoAdPlayerUI");
        }
        str3 = str;
        str4 = str2;
        SnsMethodCalculate.markEndTimeMs(str3, str4);
    }
}
