package com.tencent.mm.plugin.product.ui;

import android.content.Intent;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import dl.d4;
import nt0.k2;
import nt0.w1;
import wq4.bm0;
import wq4.sl0;
import wq4.tl0;

/* loaded from: classes13.dex */
public class n1 implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o1 f144515a;

    public n1(o1 o1Var) {
        this.f144515a = o1Var;
    }

    @Override // tw4.c1
    public void l(int i16) {
        o1 o1Var = this.f144515a;
        if (i16 == 0) {
            w wVar = o1Var.f144519d.f144458x;
            nf3.j jVar = wVar.f144563g;
            String strP = jVar.p();
            Intent intent = new Intent();
            intent.putExtra("Retr_Msg_content", strP);
            intent.putExtra("Retr_Msg_Type", 2);
            if (!x8.K0(jVar.f310899b.a())) {
                intent.putExtra("Retr_Msg_thumb_path", jVar.k());
            }
            intent.putExtra("Retr_go_to_chattingUI", false);
            intent.putExtra("Retr_show_success_tips", true);
            intent.putExtra("Retr_Msg_Type", 2);
            oq4.l.u(wVar.f144560d, ".ui.transmit.MsgRetransmitUI", intent, null);
            if (w.f144559m == 4) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10651, 11, 1, 0);
                return;
            }
            return;
        }
        if (i16 == 1) {
            w wVar2 = o1Var.f144519d.f144458x;
            nf3.j jVar2 = wVar2.f144563g;
            nf3.t tVar = jVar2.f310899b;
            Intent intent2 = new Intent();
            intent2.putExtra("KContentObjDesc", jVar2.q());
            intent2.putExtra("Ksnsupload_title", tVar.f310949e.f319313d);
            intent2.putExtra("Ksnsupload_link", jVar2.l());
            intent2.putExtra("Ksnsupload_imgurl", jVar2.f310899b.a());
            if (!x8.K0(jVar2.f310899b.a())) {
                intent2.putExtra("KsnsUpload_imgPath", jVar2.k());
            }
            intent2.putExtra("Ksnsupload_type", 6);
            intent2.putExtra("KUploadProduct_UserData", jVar2.r(tVar));
            intent2.putExtra("KUploadProduct_subType", tVar.f310946b);
            String strA = k2.a("scan_product");
            k2.d().c(strA, true).i("prePublishId", "scan_product");
            intent2.putExtra("reportSessionId", strA);
            oq4.l.j(wVar2.f144560d, "sns", ".ui.SnsUploadUI", intent2, null);
            if (w.f144559m == 4) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10651, 11, 0, 0);
                return;
            }
            return;
        }
        if (i16 != 2) {
            if (i16 != 3) {
                return;
            }
            w wVar3 = o1Var.f144519d.f144458x;
            r1.c0(wVar3.f144560d, wVar3.f144563g.j());
            return;
        }
        w wVar4 = o1Var.f144519d.f144458x;
        nf3.j jVar3 = wVar4.f144563g;
        nf3.t tVar2 = jVar3.f310899b;
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        sl0 sl0Var = new sl0();
        bm0Var.e(w1.s());
        bm0Var.j(w1.s());
        bm0Var.g(11);
        boolean z16 = x8.f182599a;
        bm0Var.c(System.currentTimeMillis());
        sl0Var.g(tVar2.f310949e.f319313d);
        sl0Var.d(jVar3.q());
        sl0Var.i(tVar2.f310946b);
        sl0Var.e(jVar3.r(tVar2));
        sl0Var.f(tVar2.a());
        String str = tVar2.f310949e.f319313d;
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212560d = str;
        d4Var.f212561e = jVar3.q();
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 11;
        tl0Var.o(bm0Var);
        tl0Var.m(sl0Var);
        d4Var.f212565i = wVar4.f144560d;
        d4Var.f212569m = 5;
        doFavoriteEvent.e();
    }
}
