package com.tencent.mm.ui.chatting;

import android.view.View;
import com.tencent.mm.ui.chatting.viewitems.gt;

/* loaded from: classes7.dex */
public class v5 extends q5 {
    @Override // com.tencent.mm.ui.chatting.q5
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        gt gtVar = (gt) view.getTag();
        int i16 = gtVar.f191154l;
        if (i16 != 0) {
            vj.v vVar = new vj.v();
            String strV = cVar.v();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            vVar.f383026r = strV;
            String str = gtVar.f191164v;
            if (str == null) {
                str = "";
            }
            vVar.f383027s = str;
            vVar.f383014f = com.tencent.mm.sdk.platformtools.x8.q1(Integer.valueOf(i16));
            String str2 = gtVar.f191155m;
            if (str2 == null) {
                str2 = "";
            }
            vVar.f383017i = str2;
            String str3 = gtVar.f191156n;
            vVar.f383023o = str3 != null ? str3 : "";
            vVar.f383170a = 22;
            vVar.f383022n = true;
            vVar.f383171b = true;
            vVar.f383030v = true;
            com.tencent.mm.feature.emoji.api.q6 q6Var = (com.tencent.mm.feature.emoji.api.q6) bv4.n0.c(com.tencent.mm.feature.emoji.api.q6.class);
            if (q6Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.DesignerClickListener", "emoticon page service not found", null);
            } else {
                ((com.tencent.mm.feature.emoji.v3) q6Var).aa(cVar.g(), vVar);
            }
        }
    }
}
