package com.tencent.mm.plugin.product.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ba;
import dl.d4;
import nt0.w1;
import wq4.bm0;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class m implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f144510a;

    public m(n nVar) {
        this.f144510a = nVar;
    }

    @Override // tw4.c1
    public void l(int i16) {
        n nVar = this.f144510a;
        if (i16 == 0) {
            MallGalleryUI mallGalleryUI = nVar.f144513d;
            mallGalleryUI.getClass();
            Intent intent = new Intent();
            intent.putExtra("Retr_Msg_content", "");
            intent.putExtra("Retr_Msg_Type", 0);
            if (x8.K0(mallGalleryUI.K6())) {
                m2.e("MicroMsg.MallGalleryUI", "url is null or nil", null);
                return;
            }
            intent.putExtra("Retr_File_Name", mallGalleryUI.K6());
            intent.putExtra("Retr_go_to_chattingUI", false);
            intent.putExtra("Retr_show_success_tips", true);
            oq4.l.u(mallGalleryUI, ".ui.transmit.MsgRetransmitUI", intent, null);
            return;
        }
        if (i16 == 1) {
            MallGalleryUI mallGalleryUI2 = nVar.f144513d;
            String strK6 = mallGalleryUI2.K6();
            if (x8.K0(strK6)) {
                m2.s("MicroMsg.MallGalleryUI", "save error.", null);
                return;
            } else {
                ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
                g7.a(strK6, mallGalleryUI2);
                return;
            }
        }
        if (i16 != 2) {
            return;
        }
        MallGalleryUI mallGalleryUI3 = nVar.f144513d;
        String strK62 = mallGalleryUI3.K6();
        if (x8.K0(strK62)) {
            m2.s("MicroMsg.MallGalleryUI", "file path invalid", null);
            return;
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        boolean zK0 = x8.K0(strK62);
        d4 d4Var = doFavoriteEvent.f51437g;
        if (zK0) {
            m2.s("MicroMsg.GetFavDataSource", "fill favorite event fail, event is null or image path is empty", null);
            d4Var.f212568l = R.string.cac;
        } else {
            m2.j("MicroMsg.GetFavDataSource", "do fill event info(fav simple image), path %s sourceType %d", strK62, 9);
            tl0 tl0Var = new tl0();
            bm0 bm0Var = new bm0();
            zk0 zk0Var = new zk0();
            zk0Var.k0(2);
            zk0Var.V = strK62;
            zk0Var.h0(rj.k.g((zk0Var.toString() + 2 + System.currentTimeMillis()).getBytes()));
            FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
            ba baVar = favoriteOperationEvent.f51591g;
            baVar.f212390a = 27;
            baVar.f212395f = zk0Var;
            favoriteOperationEvent.e();
            String str = favoriteOperationEvent.f51592h.f212475d;
            com.tencent.mm.sdk.platformtools.x.u(strK62, 150, 150, Bitmap.CompressFormat.JPEG, 90, str, true);
            zk0Var.W = str;
            bm0Var.e(w1.s());
            bm0Var.j(w1.s());
            bm0Var.g(9);
            bm0Var.c(System.currentTimeMillis());
            tl0Var.o(bm0Var);
            tl0Var.f410838f.add(zk0Var);
            d4Var.f212560d = zk0Var.f416077d;
            d4Var.f212557a = tl0Var;
            d4Var.f212559c = 2;
        }
        d4Var.f212569m = 4;
        d4Var.f212565i = mallGalleryUI3;
        doFavoriteEvent.e();
    }
}
