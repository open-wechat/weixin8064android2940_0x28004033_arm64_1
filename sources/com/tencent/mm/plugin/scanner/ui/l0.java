package com.tencent.mm.plugin.scanner.ui;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.app.p7;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.bm0;
import wq4.sl0;
import wq4.tl0;

/* loaded from: classes13.dex */
public class l0 implements tw4.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProductUI f150242a;

    public l0(ProductUI productUI) {
        this.f150242a = productUI;
    }

    @Override // tw4.d1
    public void a(int i16, int i17) throws ClassNotFoundException {
        ProductUI productUI = this.f150242a;
        go3.e3 e3Var = productUI.f149974r;
        if (e3Var == null) {
            return;
        }
        if (i17 == -1) {
            tw4.e1.c(productUI.getContext(), productUI.getContext().getString(R.string.f46340t2), null, null, productUI.getContext().getString(R.string.f46338t0), new k0(this));
            return;
        }
        if (i17 == 0) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(11446, e3Var.field_productid, 2);
            if (productUI.f149979w == 3) {
                zz.y yVar = (zz.y) bv4.n0.c(zz.y.class);
                long longExtra = productUI.getIntent().getLongExtra("key_favorite_local_id", -1L);
                ((yz.w) yVar).getClass();
                vz1.f2.d(longExtra, 1, 0, -1);
                g0Var.c(10651, 10, 0, 0);
            }
            Intent intent = new Intent();
            intent.putExtra("KContentObjDesc", productUI.f149974r.field_subtitle);
            intent.putExtra("Ksnsupload_title", productUI.f149974r.field_title);
            intent.putExtra("Ksnsupload_link", productUI.f149974r.field_shareurl);
            intent.putExtra("Ksnsupload_appname", go3.h3.b(productUI, productUI.f149974r.field_type));
            intent.putExtra("Ksnsupload_appid", com.tencent.mm.plugin.scanner.model.p0.a(productUI.f149974r.field_functionType));
            intent.putExtra("Ksnsupload_imgurl", productUI.f149974r.field_thumburl);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.scanner.ProductUI", "product.field_thumburl : " + productUI.f149974r.field_thumburl, null);
            y0 y0Var = productUI.A;
            if (y0Var != null) {
                intent.putExtra("KsnsUpload_imgPath", y0Var.l());
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.ProductUI", "imgGetStrategy is null", null);
            }
            intent.putExtra("Ksnsupload_type", 3);
            intent.putExtra("KUploadProduct_UserData", go3.h3.a(productUI.f149974r));
            intent.putExtra("KUploadProduct_subType", productUI.f149974r.field_type);
            String strA = nt0.k2.a("scan_product");
            nt0.k2.d().c(strA, true).i("prePublishId", "scan_product");
            intent.putExtra("reportSessionId", strA);
            oq4.l.j(productUI, "sns", ".ui.SnsUploadUI", intent, null);
            return;
        }
        if (i17 == 1) {
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.c(11446, e3Var.field_productid, 1);
            String strC = com.tencent.mm.plugin.scanner.model.p0.c(productUI.getContext(), productUI.f149974r);
            Intent intent2 = new Intent();
            intent2.putExtra("Retr_Msg_content", strC);
            intent2.putExtra("Retr_Msg_Type", 2);
            y0 y0Var2 = productUI.A;
            if (y0Var2 != null) {
                intent2.putExtra("Retr_Msg_thumb_path", y0Var2.l());
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.ProductUI", "imgGetStrategy is null", null);
            }
            intent2.putExtra("Retr_go_to_chattingUI", false);
            intent2.putExtra("Retr_show_success_tips", true);
            ((p7) com.tencent.mm.plugin.scanner.h1.a()).s(intent2, productUI);
            if (productUI.f149979w == 3) {
                g0Var2.c(10651, 10, 1, 0);
                return;
            }
            return;
        }
        if (i17 != 2) {
            if (i17 != 3) {
                if (i17 != 4) {
                    return;
                }
                Intent intent3 = new Intent();
                intent3.putExtra("rawUrl", productUI.f149974r.field_exposeurl);
                oq4.l.j(productUI.getContext(), "webview", ".ui.tools.WebViewUI", intent3, null);
                return;
            }
            Intent intent4 = new Intent();
            intent4.putExtra("key_fav_scene", 2);
            intent4.putExtra("key_fav_item_id", productUI.getIntent().getLongExtra("key_favorite_local_id", -1L));
            zz.u uVar = (zz.u) bv4.n0.c(zz.u.class);
            AppCompatActivity context = productUI.getContext();
            ((yz.q) uVar).getClass();
            vz1.o1.C0(context, ".ui.FavTagEditUI", intent4, null);
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11446, e3Var.field_productid, 3);
        if (productUI.f149974r == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.scanner.ProductUI", "do favorite, but product is null", null);
            return;
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        sl0 sl0Var = new sl0();
        bm0Var.e(nt0.w1.s());
        bm0Var.j(nt0.w1.s());
        bm0Var.g(8);
        boolean z16 = x8.f182599a;
        bm0Var.c(System.currentTimeMillis());
        bm0Var.b(com.tencent.mm.plugin.scanner.model.p0.a(productUI.f149974r.field_functionType));
        sl0Var.g(productUI.f149974r.field_title);
        sl0Var.d(productUI.f149974r.field_subtitle);
        sl0Var.i(productUI.f149974r.field_type);
        sl0Var.e(go3.h3.a(productUI.f149974r));
        sl0Var.f(productUI.f149974r.field_thumburl);
        go3.e3 e3Var2 = productUI.f149974r;
        String str = e3Var2.field_title;
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212560d = str;
        d4Var.f212561e = e3Var2.field_subtitle;
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 10;
        tl0Var.o(bm0Var);
        tl0Var.m(sl0Var);
        d4Var.f212569m = 11;
        d4Var.f212565i = productUI;
        doFavoriteEvent.e();
    }
}
