package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.ui.MMActivity;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class m3 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f176220d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f176221e;

    /* renamed from: f */
    public final /* synthetic */ String f176222f;

    /* renamed from: g */
    public final /* synthetic */ String f176223g;

    /* renamed from: h */
    public final /* synthetic */ WebViewUI f176224h;

    public m3(int i16, gj4.j jVar, kotlin.jvm.internal.h0 h0Var, int i17, String str, String str2, WebViewUI webViewUI, int i18) {
        this.f176220d = jVar;
        this.f176221e = h0Var;
        this.f176222f = str;
        this.f176223g = str2;
        this.f176224h = webViewUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        com.tencent.mm.plugin.webview.ui.tools.widget.b7 b7Var;
        com.tencent.mm.plugin.webview.ui.tools.widget.b7 b7Var2;
        com.tencent.mm.plugin.webview.ui.tools.widget.b7 b7Var3;
        com.tencent.mm.plugin.webview.ui.tools.widget.b7 b7Var4;
        int itemId = menuItem.getItemId();
        kotlin.jvm.internal.h0 h0Var = this.f176221e;
        String str = this.f176222f;
        String str2 = this.f176223g;
        gj4.j jVar = this.f176220d;
        if (itemId == 2147483646) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "itemIDShareToFriend onClick", null);
            Context context = jVar.f247396a;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            Intent intent = new Intent();
            intent.putExtra("Retr_File_Name", str);
            ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
            intent.putExtra("Retr_Msg_content", str);
            intent.putExtra("Retr_Compress_Type", 1);
            intent.putExtra("Retr_Msg_Type", 0);
            intent.putExtra("Retr_show_success_tips", true);
            intent.putExtra("img_source_url", ((xt.a) ((yt.h2) bv4.n0.c(yt.h2.class))).aa(str2));
            oq4.l.w((MMActivity) context, ".ui.transmit.MsgRetransmitUI", intent, n4.f176255e, new k3(str2, jVar));
            if (!n4.f176261n || (b7Var4 = (com.tencent.mm.plugin.webview.ui.tools.widget.b7) h0Var.f292782d) == null) {
                return;
            }
            b7Var4.c();
            return;
        }
        if (itemId != 2147483645) {
            if (itemId == 2147483644) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "itemIDShareToBiz onClick", null);
                HashMap map = new HashMap();
                map.put("biz", bu0.v0.f17959c);
                gj4.g gVar = jVar.f247399d;
                kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
                ((gj4.m) gVar).n("menu:publish", map);
                if (!n4.f176261n || (b7Var2 = (com.tencent.mm.plugin.webview.ui.tools.widget.b7) h0Var.f292782d) == null) {
                    return;
                }
                b7Var2.c();
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "else value", null);
            HashMap map2 = new HashMap();
            map2.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, menuItem.getTitle());
            map2.put(gl.d4.COL_ID, Integer.valueOf(menuItem.getItemId()));
            gj4.g gVar2 = jVar.f247399d;
            kotlin.jvm.internal.o.e(gVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
            ((gj4.m) gVar2).n("onShareCustomMenuItemClick", map2);
            if (!n4.f176261n || (b7Var = (com.tencent.mm.plugin.webview.ui.tools.widget.b7) h0Var.f292782d) == null) {
                return;
            }
            b7Var.c();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleMPPageAction", "itemIDShareToSns onClick", null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return;
        }
        String str3 = "biz_excerpt" + nt0.w1.s() + '_' + str;
        String strA = nt0.k2.a(str3);
        nt0.i2 i2VarC = nt0.k2.d().c(strA, true);
        i2VarC.i("prePublishId", str3);
        Intent intent2 = new Intent();
        intent2.putExtra("reportSessionId", strA);
        intent2.putExtra("Ksnsupload_type", 36);
        intent2.putExtra("sns_kemdia_path", str);
        intent2.putExtra("sns_exceprt_url", str2);
        intent2.putExtra("KBlockAdd", true);
        intent2.putExtra("need_result", true);
        intent2.putExtra("need_ban_back_tips", true);
        intent2.putExtra("need_ban_pic_touch", true);
        intent2.putExtra("k_need_delete", false);
        intent2.putExtra("need_result", false);
        intent2.putExtra("sns_upload_is_show_dialog", true);
        oq4.l.w(this.f176224h, ".plugin.sns.ui.SnsUploadUI", intent2, n4.f176255e, new l3(str2, i2VarC, jVar));
        if (!n4.f176261n || (b7Var3 = (com.tencent.mm.plugin.webview.ui.tools.widget.b7) h0Var.f292782d) == null) {
            return;
        }
        b7Var3.c();
    }
}
