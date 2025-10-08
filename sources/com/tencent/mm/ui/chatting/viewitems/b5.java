package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Intent;
import android.util.Base64;
import android.view.View;
import wq4.d96;
import wq4.l86;

/* loaded from: classes7.dex */
public abstract class b5 {
    public static void a(View view, rn0.q qVar, String str, boolean z16, y4 y4Var) {
        if (qVar != null) {
            rn0.b bVar = (rn0.b) qVar.x(rn0.b.class);
            String str2 = z16 ? bVar.f347203o : bVar.f347206r;
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "get background name: %s", str2);
                int identifier = view.getResources().getIdentifier(str2, "drawable", com.tencent.mm.sdk.platformtools.a3.f181961b);
                if (identifier > 0) {
                    view.setBackgroundResource(identifier);
                    return;
                }
            }
            String str3 = z16 ? bVar.f347204p : bVar.f347207s;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                return;
            }
            ((rd5.t0) rd5.t0.f344539d).D(new x4(str, str3, y4Var, z16, view));
        }
    }

    public static void b(String str, String str2, String str3, Activity activity) {
        try {
            l86 l86Var = new l86();
            l86Var.parseFrom(Base64.decode(str, 0));
            int i16 = l86Var.f403849d;
            if (i16 == 1) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", l86Var.f403850e);
                intent.putExtra("msgUsername", str2);
                intent.putExtra("geta8key_username", str3);
                ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).Ba(activity, intent);
            } else if (i16 == 2) {
                qb0.f0 f0Var = (qb0.f0) bv4.n0.c(qb0.f0.class);
                d96 d96Var = l86Var.f403851f;
                ((pb0.p3) f0Var).Fa(d96Var.f397241d, d96Var.f397242e, d96Var.f397243f, 1007);
            } else if (i16 == 3) {
                ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).Ca(activity, l86Var.f403852g);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgC2CNewV2", "ThirdC2CRouteInfo type:%s is invalid", Integer.valueOf(i16));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingItemAppMsgC2CNewV2", e16, "", new Object[0]);
        }
    }
}
