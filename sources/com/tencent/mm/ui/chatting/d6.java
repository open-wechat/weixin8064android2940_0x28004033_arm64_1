package com.tencent.mm.ui.chatting;

import android.content.Context;
import gf5.d10;
import gf5.fz;
import gf5.jx;
import gf5.kb0;
import gf5.vc0;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class d6 {

    /* renamed from: a */
    public static final d6 f188462a = new d6();

    public final kb0 a(com.tencent.mm.storage.i8 i8Var, rn0.q qVar) {
        if (qVar == null) {
            return null;
        }
        com.tencent.mm.pluginsdk.ui.tools.i0 i0Var = (com.tencent.mm.pluginsdk.ui.tools.i0) qVar.x(com.tencent.mm.pluginsdk.ui.tools.i0.class);
        kb0 kb0Var = new kb0();
        kb0Var.j(new fz());
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null);
        sb6.append("_msg");
        kb0Var.g(sb6.toString());
        if (i0Var.f181244r > 0) {
            kb0Var.j(f74.w4.b(i0Var.f181245s));
            if (kb0Var.d() == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingMusicPlayHelper", "getTingItem listenItem parse failed", null);
                return null;
            }
        } else {
            d(kb0Var, qVar, i0Var);
        }
        return kb0Var;
    }

    public final void b(com.tencent.mm.storage.i8 msgInfo, jx item, String str) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        kotlin.jvm.internal.o.g(item, "item");
        String strV0 = msgInfo.V0();
        String strR = com.tencent.mm.ui.chatting.viewitems.a0.r(msgInfo, com.tencent.mm.storage.d3.E4(msgInfo.V0()), false);
        ((o00.e) bv4.n0.c(o00.e.class)).getClass();
        int i16 = item.f241433n;
        if (i16 == 19 || i16 == 28) {
            o00.e eVar = (o00.e) bv4.n0.c(o00.e.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            byte[] byteArray = item.toByteArray();
            mp2.g gVar = (mp2.g) eVar;
            gVar.getClass();
            x00.h hVarAa = gVar.aa();
            HashMap map = new HashMap();
            hVarAa.getClass();
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new x00.b(hVarAa, map, context, byteArray, null), 3, null);
            return;
        }
        if (i16 == 7 || i16 == 9) {
            bv4.m mVarC = bv4.n0.c(o00.e.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            o00.e.pd((o00.e) mVarC, context2, item.toByteArray(), false, null, 8, null);
            return;
        }
        vj.h9 h9VarKa = ((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Ka();
        Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        vc0 vc0Var = vc0.TingScene_Chat;
        if (strV0 == null) {
            strV0 = "";
        }
        x74.e eVar2 = new x74.e(null, 0, 1300, false, null, null, 0, 0, false, false, strV0, null, null, null, null, null, false, false, null, null, false, null, false, 8387579, null);
        Map map2 = eVar2.f421313s.f421321d;
        String str2 = eVar2.f421305k;
        if (str2 != null) {
            map2.put("chat", str2);
        }
        if (strR != null) {
            map2.put("sourceuser", strR);
        }
        map2.put("msgid", String.valueOf(msgInfo.P0()));
        if (!(str == null || wk5.n0.K(str))) {
            map2.put("baseidissharedfrom3rd", 1);
        }
        vj.h9.e(h9VarKa, context3, item, vc0Var, eVar2, null, 16, null);
    }

    public final void c(Context context, com.tencent.mm.storage.i8 i8Var, rn0.q qVar) {
        kb0 kb0VarA = a(i8Var, qVar);
        if (kb0VarA == null) {
            return;
        }
        String strR = com.tencent.mm.ui.chatting.viewitems.a0.r(i8Var, com.tencent.mm.storage.d3.E4(i8Var != null ? i8Var.V0() : null), false);
        bv4.m mVarC = bv4.n0.c(vj.o6.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        vj.o6 o6Var = (vj.o6) mVarC;
        Context context2 = context == null ? com.tencent.mm.sdk.platformtools.a3.f181960a : context;
        kotlin.jvm.internal.o.d(context2);
        vc0 vc0Var = vc0.TingScene_Chat;
        x74.e eVar = new x74.e(null, 0, 1300, false, null, null, 0, 0, false, false, i8Var != null ? i8Var.V0() : null, null, null, null, null, null, false, false, null, null, false, null, false, 8387571, null);
        Map map = eVar.f421313s.f421321d;
        String str = eVar.f421305k;
        if (str != null) {
            map.put("chat", str);
        }
        if (strR != null) {
            map.put("sourceuser", strR);
        }
        map.put("msgid", String.valueOf(i8Var != null ? Long.valueOf(i8Var.P0()) : null));
        if (qVar != null) {
            String str2 = qVar.f347415d;
            if (!(str2 == null || wk5.n0.K(str2))) {
                map.put("baseidissharedfrom3rd", 1);
            }
        }
        vj.o6.y7(o6Var, context2, true, kb0VarA, eVar, null, null, vc0Var, null, null, null, null, 1968, null);
        ((f74.b6) ((vj.g9) bv4.n0.c(vj.g9.class))).ma(kb0VarA, vc0Var);
    }

    public final void d(kb0 kb0Var, rn0.q qVar, com.tencent.mm.pluginsdk.ui.tools.i0 i0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingMusicPlayHelper", "parseListenItemFromAppMsg content: " + qVar + ", piece: " + i0Var, null);
        if (qVar == null || i0Var == null) {
            return;
        }
        int i16 = i0Var.f181244r;
        if (i16 == 0) {
            i16 = 1;
        }
        fz fzVarD = kb0Var.d();
        fzVarD.A(i16);
        d10 d10Var = new d10();
        String str = qVar.f347423f;
        if (!(str == null || wk5.n0.K(str))) {
            d10Var.D(qVar.f347423f);
        }
        String str2 = qVar.f347427g;
        if (!(str2 == null || wk5.n0.K(str2))) {
            d10Var.C(qVar.f347427g);
        }
        String str3 = qVar.f347439j;
        if (!(str3 == null || wk5.n0.K(str3))) {
            d10Var.B(qVar.f347439j);
        }
        String str4 = qVar.U;
        if (!(str4 == null || wk5.n0.K(str4))) {
            d10Var.z(qVar.U);
        }
        String str5 = qVar.f347415d;
        if (!(str5 == null || wk5.n0.K(str5))) {
            d10Var.y(qVar.f347415d);
        }
        String str6 = i0Var.f181228b;
        if (!(str6 == null || wk5.n0.K(str6))) {
            d10Var.t(i0Var.f181228b);
        }
        String str7 = i0Var.f181229c;
        if (!(str7 == null || wk5.n0.K(str7))) {
            d10Var.x(i0Var.f181229c);
        }
        String str8 = i0Var.f181234h;
        if (!(str8 == null || wk5.n0.K(str8))) {
            d10Var.C(i0Var.f181234h);
        }
        String str9 = i0Var.f181242p;
        if (!(str9 == null || wk5.n0.K(str9))) {
            d10Var.A(i0Var.f181242p);
        }
        String str10 = i0Var.f181238l;
        if (!(str10 == null || wk5.n0.K(str10))) {
            d10Var.w(i0Var.f181238l);
        }
        String str11 = i0Var.f181235i;
        if (!(str11 == null || wk5.n0.K(str11))) {
            d10Var.s(i0Var.f181235i);
        }
        if (!(Integer.valueOf(i0Var.f181240n) == null)) {
            d10Var.u(i0Var.f181240n);
        }
        String str12 = i0Var.f181236j;
        boolean z16 = str12 == null || wk5.n0.K(str12);
        boolean[] zArr = d10Var.f239162p0;
        if (!z16) {
            d10Var.f239161p = i0Var.f181236j;
            zArr[10] = true;
        }
        String str13 = i0Var.f181239m;
        if (!(str13 == null || wk5.n0.K(str13))) {
            d10Var.f239165s = i0Var.f181239m;
            zArr[13] = true;
        }
        fzVarD.y(d10Var);
        fzVarD.r(fzVarD.j().m());
        fzVarD.z(fzVarD.j().p());
        fzVarD.s(fzVarD.j().c());
        fzVarD.t(fzVarD.j().f239167u);
        fzVarD.w(true);
        kb0Var.j(fzVarD);
    }
}
