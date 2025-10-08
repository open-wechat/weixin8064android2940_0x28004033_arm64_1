package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import gf5.fz;
import gf5.kb0;
import gf5.lw;
import gf5.sy;
import gf5.vc0;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class pg {

    /* renamed from: a, reason: collision with root package name */
    public static final pg f192071a = new pg();

    public static final boolean a(pg pgVar, a0 a0Var, MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        pgVar.getClass();
        int itemId = menuItem.getItemId();
        if (itemId == 111) {
            if (com.tencent.mm.ui.chatting.q9.a(i8Var)) {
                x1.d(cVar, i8Var, a0Var.w(cVar, i8Var), 2000, new og(i8Var, a0Var));
                return false;
            }
            tw4.e1.x(cVar.g(), cVar.g().getString(R.string.c96), "", cVar.g().getString(R.string.l_e), null);
            return false;
        }
        if (itemId == 114) {
            com.tencent.mm.ui.chatting.ac.b(i8Var, nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()), cVar.g(), 512);
            return false;
        }
        com.tencent.mm.ui.chatting.d6 d6Var = com.tencent.mm.ui.chatting.d6.f188462a;
        if (itemId == 161) {
            rn0.q qVarU = rn0.q.u(nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()));
            kotlin.jvm.internal.o.f(qVarU, "parse(...)");
            kb0 kb0VarA = d6Var.a(i8Var, qVarU);
            if (kb0VarA == null) {
                return false;
            }
            ((f74.u7) ((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Ka()).k(kb0VarA, vc0.TingScene_UnDefined);
            return false;
        }
        if (itemId != 162) {
            return false;
        }
        rn0.q qVarU2 = rn0.q.u(nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()));
        kotlin.jvm.internal.o.f(qVarU2, "parse(...)");
        Activity activityG = cVar.g();
        kotlin.jvm.internal.o.f(activityG, "getContext(...)");
        BaseChattingUIFragment baseChattingUIFragment = cVar.f315264l;
        kb0 kb0VarA2 = d6Var.a(i8Var, qVarU2);
        if (kb0VarA2 != null) {
            bv4.m mVarC = bv4.n0.c(vj.d8.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            vc0 vc0Var = vc0.TingScene_Chat;
            fz fzVarD = kb0VarA2.d();
            kotlin.jvm.internal.o.f(fzVarD, "getListenItem(...)");
            ((pa0.q1) ((vj.d8) mVarC)).da(activityG, baseChattingUIFragment, vc0Var, fzVarD, null, 0, 0, view, null, null);
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("view_clk", null, pgVar.d((com.tencent.mm.pluginsdk.ui.tools.i0) qVarU2.x(com.tencent.mm.pluginsdk.ui.tools.i0.class), i8Var, qVarU2), 5, false);
        return false;
    }

    public static final boolean b(pg pgVar, a0 a0Var, nx4.c cVar, tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var, boolean z16) {
        rn0.q qVarU;
        pgVar.getClass();
        if (cVar != null) {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag");
            int iC = ((gt) tag).c();
            if (i8Var.j() != null && (qVarU = rn0.q.u(nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()))) != null) {
                int i16 = qVarU.f347435i;
                if (3 == i16 || 76 == i16 || 92 == i16) {
                    if (((pa0.z2) ((vj.q8) bv4.n0.c(vj.q8.class))).da()) {
                        int i17 = ((pa0.q1) ((vj.d8) bv4.n0.c(vj.d8.class))).ga() ? R.raw.star_heavy : R.raw.icons_outlined_listen_later_medium;
                        int i18 = ((pa0.q1) ((vj.d8) bv4.n0.c(vj.d8.class))).ga() ? R.string.oad : R.string.jyv;
                        com.tencent.mm.pluginsdk.ui.tools.i0 i0Var = (com.tencent.mm.pluginsdk.ui.tools.i0) qVarU.x(com.tencent.mm.pluginsdk.ui.tools.i0.class);
                        if (x74.l.g(i0Var != null ? i0Var.f181244r : 0)) {
                            g4Var.c(0, 162, 0, cVar.q().getString(i18), i17);
                            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("view_exp", null, pgVar.d(i0Var, i8Var, qVarU), 5, false);
                        }
                    }
                    ds.i0 i0Var2 = (ds.i0) bv4.n0.c(ds.i0.class);
                    String str = qVarU.f347415d;
                    ((cs.c) i0Var2).getClass();
                    com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
                    if (((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ra(mVarI) && !com.tencent.mm.ui.chatting.j3.h(i8Var) && !com.tencent.mm.ui.chatting.j3.g(i8Var) && i8Var.S0() != 1) {
                        g4Var.c(iC, 111, 0, cVar.q().getString(R.string.f48634i24), R.raw.icons_filled_share);
                    }
                    if (!z16 && ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, cVar) && a0.F(i8Var.V0()) && !cVar.y())) {
                        g4Var.c(iC, 123, 0, cVar.g().getString(R.string.f46841b40), R.raw.icons_filled_previous);
                    }
                    if ((bu0.x2.Ka().X1(512) > 0) && !cVar.D()) {
                        g4Var.add(iC, 114, 0, cVar.g().getString(R.string.b3l));
                    }
                    oq4.l.g("favorite");
                    if (mVarI == null || !mVarI.k()) {
                        g4Var.c(iC, 116, 0, view.getContext().getString(R.string.hjg), R.raw.icons_filled_favorites);
                    }
                    ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
                    long msgId = i8Var.getMsgId();
                    dl.d6 d6Var = exDeviceHaveBindNetworkDeviceEvent.f51489g;
                    d6Var.f212577a = msgId;
                    d6Var.f212578b = i8Var.V0();
                    exDeviceHaveBindNetworkDeviceEvent.e();
                    if (exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
                        g4Var.c(iC, 129, 0, cVar.g().getString(R.string.b3x), R.raw.icons_filled_open);
                    }
                    if (!cVar.D()) {
                        g4Var.c(iC, 100, 0, cVar.q().getString(R.string.b3p), R.raw.icons_filled_delete);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsgTingMusic", "onCreateContextMenu(from), not music type, but enter here.", null);
                }
            }
        }
        return true;
    }

    public static final boolean c(pg pgVar, a0 a0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        pgVar.getClass();
        com.tencent.mm.modelstat.b.d(i8Var, com.tencent.mm.modelstat.a.Click, cVar.f315269q, cVar.k());
        ((we3.x) ((jp1.t) bv4.n0.c(jp1.t.class))).ga(i8Var.V0(), 1);
        rn0.q qVarU = rn0.q.u(nt0.g9.l(cVar.B(), i8Var.j(), i8Var.J0()));
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = qVarU.f347415d;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
        String strP = a0.p(cVar, i8Var);
        if (mVarI != null) {
            com.tencent.mm.ui.chatting.l5.d(cVar, qVarU, strP, mVarI, i8Var.P0(), cVar.v());
        }
        a0.O(cVar, i8Var, 0);
        Activity activityG = cVar.g();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgTingMusic", "handleMusicVideoClick, content:%s", qVarU.E2);
        com.tencent.mm.ui.chatting.d6.f188462a.c(activityG, i8Var, qVarU);
        return true;
    }

    public final HashMap d(com.tencent.mm.pluginsdk.ui.tools.i0 i0Var, com.tencent.mm.storage.i8 i8Var, rn0.q qVar) {
        fz fzVarB;
        lw lwVarB;
        sy syVarG;
        String url = null;
        if (qVar.f347435i == 3) {
            kb0 kb0VarA = com.tencent.mm.ui.chatting.d6.f188462a.a(i8Var, qVar);
            fzVarB = kb0VarA != null ? kb0VarA.d() : null;
        } else {
            fzVarB = f74.w4.b(i0Var != null ? i0Var.f181245s : null);
        }
        HashMap map = new HashMap();
        map.put("view_id", "tyt_listen_later");
        vc0 vc0Var = vc0.TingScene_UnDefined;
        map.put("currscene", 1300);
        map.put("which_button", 41);
        String tid = (fzVarB == null || (syVarG = fzVarB.g()) == null) ? null : syVarG.getTid();
        if (tid == null) {
            tid = "";
        }
        map.put("actionfinderfeedid", tid);
        if (fzVarB != null && (lwVarB = fzVarB.b()) != null) {
            url = lwVarB.getUrl();
        }
        map.put("actionbizinfo", f74.u4.f(url));
        return map;
    }
}
