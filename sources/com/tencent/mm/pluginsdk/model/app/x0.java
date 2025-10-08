package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import nt0.s9;
import wq4.bm5;
import wq4.g8;

/* loaded from: classes7.dex */
public abstract class x0 {
    public static final bm5 a(i8 i8Var, ym4.j baseAppMsg) {
        String strJ;
        kotlin.jvm.internal.o.g(baseAppMsg, "baseAppMsg");
        g8 g8Var = new g8();
        int i16 = baseAppMsg.f437858d;
        g8Var.f399674e = baseAppMsg.getString(i16 + 0);
        g8Var.f399675f = baseAppMsg.getInteger(i16 + 1);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i8Var != null ? i8Var.V0() : null);
        sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
        sb6.append('T');
        sb6.append(i8Var != null ? Long.valueOf(i8Var.getCreateTime()) : null);
        g8Var.f399680n = sb6.toString();
        g8Var.f399678i = (i8Var == null || (strJ = i8Var.j()) == null) ? null : zs4.b.a(strJ, "appmsg");
        g8Var.f399679m = (int) x8.i1();
        g8Var.f399676g = i8Var != null ? i8Var.V0() : null;
        g8Var.f399673d = nt0.w1.s();
        g8Var.f399677h = baseAppMsg.getInteger(i16 + 6);
        String strA = ((ti1.d1) on.a.f321068a).a(i8Var);
        if (x8.K0(strA)) {
            g8Var.f399684r = s9.a(i8Var.G);
        } else {
            g8Var.f399684r = strA;
        }
        bm5 bm5Var = new bm5();
        bm5Var.f395723d = g8Var;
        if (((PluginMessengerFoundation) ((r53.q3) bv4.n0.c(r53.q3.class))).fa(i8Var.V0())) {
            bm5Var.f395734r = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().X(i8Var.V0());
        }
        return bm5Var;
    }
}
