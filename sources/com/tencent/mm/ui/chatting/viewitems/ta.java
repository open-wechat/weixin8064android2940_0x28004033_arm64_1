package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.widget.ImageView;

/* loaded from: classes7.dex */
public abstract class ta {
    public static void a(ImageView imageView, String str) {
        if (imageView == null) {
            return;
        }
        aw2.v vVar = new aw2.v();
        vVar.f10142a = true;
        vVar.f10143b = true;
        vVar.f10148g = 0.1f;
        aw2.y.a().e(imageView, str, vVar.a(), null);
    }

    public static void b(nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        com.tencent.mm.sdk.platformtools.m2.j("ChattingItemAppMsgGameNameCard", "onChattingItemClicked", null);
        if (qVarU != null) {
            lv2.a aVar = (lv2.a) qVarU.x(lv2.a.class);
            if (aVar == null || com.tencent.mm.sdk.platformtools.x8.K0(aVar.f300863g)) {
                if (aVar == null || com.tencent.mm.sdk.platformtools.x8.K0(aVar.f300862f)) {
                    return;
                }
                Intent intent = new Intent();
                intent.putExtra("rawUrl", aVar.f300862f);
                oq4.l.j(cVar.g(), "webview", ".ui.tools.WebViewUI", intent, null);
                return;
            }
            i40.d0 d0Var = new i40.d0();
            d0Var.f266620a = aVar.f300863g;
            d0Var.f266621b = aVar.f300864h;
            d0Var.f266622c = aVar.f300865i;
            d0Var.f266625f = aVar.f300866j;
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).de(cVar.g(), d0Var, new pa(d0Var, aVar, cVar));
        }
    }
}
