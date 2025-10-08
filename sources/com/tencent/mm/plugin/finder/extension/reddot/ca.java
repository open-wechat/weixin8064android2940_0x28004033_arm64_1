package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ec0;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.plugin.finder.storage.yb0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.kr2;
import wq4.nr2;

/* loaded from: classes2.dex */
public final class ca {

    /* renamed from: a */
    public static final ca f99640a = new ca();

    public static void b(ca caVar, int i16, boolean z16, int i17, di5.l lVar, int i18, Object obj) {
        if ((i18 & 2) != 0) {
            z16 = true;
        }
        if ((i18 & 4) != 0) {
            i17 = oc0.f120146a.D() ? ((Number) g20.f(g20.f119691a, a20.f118939a, "\u89c6\u9891\u53f7\u5916\u90e8\u6536\u5230timeline tab\u7ea2\u70b9\u4e22\u5f03\u7b56\u7565", iw1.d0.clicfg_finder_tab_red_dot_drop_outer, 0, false, yb0.f120703d, 8, null)).intValue() : ((Number) ((o32.g) ((oh5.n) oc0.f120145J).getValue()).p()).intValue();
        }
        caVar.a(i16, z16, i17, lVar);
    }

    public final void a(int i16, boolean z16, int i17, di5.l action) {
        kotlin.jvm.internal.o.g(action, "action");
        com.tencent.mm.sdk.platformtools.m2.j("FinderTimelineRedDotHelper", "dropTimeLineRedDotByExpt targetTab:" + i16 + " controlValue:" + i17, null);
        if (i16 == 1) {
            d(i17, 4, "TLFollow", action);
            d(i17, 8, "finder_tl_hot_tab", action);
        } else if (i16 == 3) {
            d(i17, 1, "TLRecommendTab", action);
            d(i17, 2, "finder_tl_hot_tab", action);
        } else {
            if (i16 != 4) {
                return;
            }
            d(i17, 32, "TLRecommendTab", action);
            d(i17, 16, "TLFollow", action);
        }
    }

    public final int c(String tag, pp2.z8 redDotManager, String redDotPath) {
        Object next;
        nr2 nr2Var;
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(redDotManager, "redDotManager");
        kotlin.jvm.internal.o.g(redDotPath, "redDotPath");
        ra raVarI0 = redDotManager.I0(redDotPath);
        kr2 kr2VarP0 = raVarI0 != null ? raVarI0.P0(redDotPath) : null;
        if (kr2VarP0 != null) {
            if (kr2VarP0.f403384s == 1) {
                com.tencent.mm.sdk.platformtools.m2.j(tag, "[getAliveTabType] cacheChangeTabOption=" + kr2VarP0.f403390y + ",ext_tab_type=" + raVarI0.N.getInteger(9), null);
                int i16 = kr2VarP0.f403390y;
                if (i16 == 0) {
                    return -100;
                }
                if (i16 == 1) {
                    return raVarI0.Y0();
                }
                if (i16 == 2) {
                    return raVarI0.N.getInteger(9);
                }
            }
            int integer = raVarI0.N.getInteger(9);
            int integer2 = raVarI0.N.getInteger(13);
            int i17 = integer != -1 ? integer : integer2 != 2 ? integer2 != 3 ? integer2 != 4 ? -1 : 4 : 3 : 1;
            com.tencent.mm.sdk.platformtools.m2.j(tag, "[getAliveTabType] -- displayTabType: " + integer + " enterAction: " + integer2 + "  tabType:" + i17, null);
            if (i17 != -1) {
                return i17;
            }
        }
        if (kr2VarP0 != null && raVarI0.P0("finder_private_msg_entrance") == null) {
            int iY0 = raVarI0.Y0();
            com.tencent.mm.sdk.platformtools.m2.j(tag, "[getAliveTabType] getTabTypeInCtrlInfo=" + iY0, null);
            if (iY0 != -1) {
                return iY0;
            }
            com.tencent.mm.sdk.platformtools.m2.j(tag, "[getAliveTabType] TAB_TYPE_INVALID", null);
            return -1;
        }
        int i18 = ((to2.l0) d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class)).f366279n;
        int i19 = 0;
        if ((oc0.f120146a.D() ? ((Number) g20.f(g20.f119691a, a20.f118939a, "\u53d1\u73b0\u9875\u6ca1\u7ea2\u70b9\uff0c\u662f\u5426\u9ed8\u8ba4\u8df3\u70ed\u95e8", iw1.d0.clicfg_finder_is_jump_hot_without_entrance_reddot, 0, false, ec0.f119586d, 8, null)).intValue() : ((Number) ((o32.g) ((oh5.n) oc0.f120163n).getValue()).p()).intValue()) == 1 && i18 == 4) {
            com.tencent.mm.sdk.platformtools.m2.j(tag, "[getAliveTabType] IS_HARD_JUMP_HOT_WITHOUT_ENTRANCE_REDDOT = true", null);
            return 4;
        }
        n42.a aVar = n42.b.f308661c;
        List<n42.b> listI = ph5.c0.i(aVar.a(1, redDotManager), aVar.a(3, redDotManager), aVar.a(4, redDotManager));
        Iterator it = listI.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int i26 = ((n42.b) next).f308663b.f405943d;
                do {
                    Object next2 = it.next();
                    int i27 = ((n42.b) next2).f308663b.f405943d;
                    if (i26 < i27) {
                        next = next2;
                        i26 = i27;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        n42.b bVar = (n42.b) next;
        int i28 = bVar != null ? bVar.f308662a : -1;
        if (bVar != null && (nr2Var = bVar.f308663b) != null) {
            i19 = nr2Var.f405943d;
        }
        int i29 = i19 > 0 ? i28 : -1;
        StringBuilder sb6 = new StringBuilder("[getAliveTabType] aliveType=");
        sb6.append(i29);
        sb6.append(" maxPriorityTabType=");
        sb6.append(i28);
        sb6.append(' ');
        ArrayList arrayList = new ArrayList(ph5.d0.q(listI, 10));
        for (n42.b bVar2 : listI) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(bVar2.f308662a);
            sb7.append('=');
            sb7.append(bVar2.f308663b.f405943d);
            arrayList.add(sb7.toString());
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        return i29;
    }

    public final void d(int i16, int i17, String str, di5.l lVar) {
        if ((i16 & i17) == i17) {
            lVar.invoke(str);
        }
    }
}
