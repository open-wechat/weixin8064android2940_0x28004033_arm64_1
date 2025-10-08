package com.tencent.mm.plugin.shake.ui;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.d4;
import nt0.k2;
import nt0.w1;
import vr.v1;
import wq4.bm0;
import wq4.em0;
import wq4.tl0;

/* loaded from: classes9.dex */
public class m1 implements tw4.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TVInfoUI f152557a;

    public m1(TVInfoUI tVInfoUI) {
        this.f152557a = tVInfoUI;
    }

    @Override // tw4.d1
    public void a(int i16, int i17) {
        TVInfoUI tVInfoUI = this.f152557a;
        if (i17 == -1) {
            tw4.e1.c(tVInfoUI.getContext(), tVInfoUI.getContext().getString(R.string.f46340t2), null, null, tVInfoUI.getContext().getString(R.string.f46338t0), new l1(this));
            return;
        }
        if (i17 == 0) {
            if (tVInfoUI.f152477m == null) {
                m2.s("MicroMsg.TVInfoUI", "shareToFriend, but tv is null", null);
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10987, 4, "", "", "");
            String strC = lq3.j.c(tVInfoUI.getContext(), tVInfoUI.f152477m);
            Intent intent = new Intent();
            intent.putExtra("Retr_Msg_content", strC);
            intent.putExtra("Retr_Msg_Type", 2);
            lq3.h hVar = tVInfoUI.f152480p;
            if (hVar != null && tVInfoUI.f152481q) {
                intent.putExtra("Retr_Msg_thumb_path", hVar.l());
            }
            intent.putExtra("Retr_go_to_chattingUI", false);
            intent.putExtra("Retr_show_success_tips", true);
            ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.s(intent, tVInfoUI);
            return;
        }
        if (i17 == 1) {
            if (tVInfoUI.f152477m == null) {
                m2.s("MicroMsg.TVInfoUI", "shareToTimeLine, but tv is null", null);
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10987, 3, "", "", "");
            Intent intent2 = new Intent();
            if (x8.K0(tVInfoUI.f152477m.field_topic)) {
                intent2.putExtra("KContentObjDesc", tVInfoUI.f152477m.field_subtitle);
            } else {
                intent2.putExtra("KContentObjDesc", tVInfoUI.f152477m.field_topic);
            }
            intent2.putExtra("Ksnsupload_title", tVInfoUI.f152477m.field_title);
            intent2.putExtra("Ksnsupload_link", tVInfoUI.f152477m.field_shareurl);
            intent2.putExtra("Ksnsupload_appname", tVInfoUI.getString(R.string.f48724ib3));
            if (jq3.z.e()) {
                intent2.putExtra("Ksnsupload_appid", "wxaf060266bfa9a35c");
            }
            intent2.putExtra("Ksnsupload_imgurl", tVInfoUI.f152477m.field_thumburl);
            lq3.h hVar2 = tVInfoUI.f152480p;
            if (hVar2 != null && tVInfoUI.f152481q) {
                intent2.putExtra("KsnsUpload_imgPath", hVar2.l());
            }
            intent2.putExtra("Ksnsupload_type", 5);
            intent2.putExtra("KUploadProduct_UserData", lq3.j.a(tVInfoUI.f152477m));
            String strA = k2.a("shake_tv");
            k2.d().c(strA, true).i("prePublishId", "shake_tv");
            intent2.putExtra("reportSessionId", strA);
            oq4.l.j(tVInfoUI, "sns", ".ui.SnsUploadUI", intent2, null);
            return;
        }
        if (i17 != 2) {
            return;
        }
        if (tVInfoUI.f152477m == null) {
            m2.s("MicroMsg.TVInfoUI", "do favorite, but tv is null", null);
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10987, 5, "", "", "");
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        em0 em0Var = new em0();
        bm0Var.e(w1.s());
        bm0Var.j(w1.s());
        bm0Var.g(8);
        boolean z16 = x8.f182599a;
        bm0Var.c(System.currentTimeMillis());
        if (jq3.z.e()) {
            bm0Var.b("wxaf060266bfa9a35c");
        }
        em0Var.g(tVInfoUI.f152477m.field_title);
        if (x8.K0(tVInfoUI.f152477m.field_topic)) {
            em0Var.d(tVInfoUI.f152477m.field_subtitle);
        } else {
            em0Var.d(tVInfoUI.f152477m.field_topic);
        }
        em0Var.e(lq3.j.a(tVInfoUI.f152477m));
        em0Var.f(tVInfoUI.f152477m.field_thumburl);
        lq3.i iVar = tVInfoUI.f152477m;
        String str = iVar.field_title;
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212560d = str;
        d4Var.f212561e = iVar.field_topic;
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 15;
        tl0Var.o(bm0Var);
        tl0Var.r(em0Var);
        d4Var.f212569m = 12;
        d4Var.f212565i = tVInfoUI;
        doFavoriteEvent.e();
    }
}
