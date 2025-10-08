package com.tencent.mm.ui.chatting.component;

import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.AppMsgWxaExposeClickStruct;

/* loaded from: classes14.dex */
public final class a0 {
    public a0(kotlin.jvm.internal.i iVar) {
    }

    public final void a(nx4.c cVar, View view, com.tencent.mm.storage.i8 i8Var) {
        hx4.e eVar;
        if (cVar == null || view == null || i8Var == null || (eVar = (hx4.e) cVar.f315255c.a(hx4.e.class)) == null) {
            return;
        }
        g0 g0Var = (g0) eVar;
        String str = "onAppMsgWxaViewClick, msgInfo: " + g0Var.q0(i8Var);
        String str2 = g0Var.f187393e;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        LongSparseArray longSparseArray = g0Var.f187397i;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            g0Var.f187397i = longSparseArray;
        }
        z zVar = (z) longSparseArray.get(i8Var.P0());
        if (zVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "onAppMsgWxaViewClick, appMsgWxaStatInfo is null", null);
            return;
        }
        boolean z16 = zVar.f188394b;
        zVar.f188394b = true;
        if (!z16) {
            StringBuilder sb6 = new StringBuilder("doClickReport, msgId: ");
            q qVar = zVar.f188393a;
            sb6.append(qVar.f187964b);
            com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
            w wVar = g0Var.f187396h;
            if (wVar != null) {
                String str3 = wVar.f188276b;
                if (!(str3.length() == 0)) {
                    AppMsgWxaExposeClickStruct appMsgWxaExposeClickStruct = new AppMsgWxaExposeClickStruct();
                    appMsgWxaExposeClickStruct.f52616d = 1;
                    appMsgWxaExposeClickStruct.f52617e = wVar.f188277c;
                    appMsgWxaExposeClickStruct.f52618f = appMsgWxaExposeClickStruct.b("ChatName", g0Var.r0(str3), true);
                    appMsgWxaExposeClickStruct.f52619g = wVar.f188278d;
                    appMsgWxaExposeClickStruct.f52620h = appMsgWxaExposeClickStruct.b("SessionId", g0Var.r0(wVar.f188275a), true);
                    appMsgWxaExposeClickStruct.f52621i = qVar.f187963a;
                    appMsgWxaExposeClickStruct.f52622j = qVar.f187964b;
                    appMsgWxaExposeClickStruct.f52623k = qVar.f187965c;
                    appMsgWxaExposeClickStruct.f52624l = appMsgWxaExposeClickStruct.b("SenderUsername", g0Var.r0(qVar.f187966d), true);
                    appMsgWxaExposeClickStruct.f52625m = appMsgWxaExposeClickStruct.b("AppId", g0Var.r0(qVar.f187967e), true);
                    appMsgWxaExposeClickStruct.f52626n = appMsgWxaExposeClickStruct.b("Username", g0Var.r0(qVar.f187968f), true);
                    appMsgWxaExposeClickStruct.f52627o = appMsgWxaExposeClickStruct.b("EnterPath", g0Var.r0(qVar.f187969g), true);
                    appMsgWxaExposeClickStruct.f52628p = qVar.f187970h;
                    appMsgWxaExposeClickStruct.f52629q = qVar.a();
                    appMsgWxaExposeClickStruct.f52630r = qVar.f187976n ? 1 : 0;
                    appMsgWxaExposeClickStruct.f52631s = qVar.f187977o ? 1 : 0;
                    appMsgWxaExposeClickStruct.f52633u = qVar.f187978p ? 1 : 0;
                    appMsgWxaExposeClickStruct.f52632t = appMsgWxaExposeClickStruct.b("scoreNum", qVar.f187979q, true);
                    appMsgWxaExposeClickStruct.k();
                    return;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j(str2, "doClickReport, filter invalid statInfo", null);
        }
    }

    public final void b(nx4.c cVar, View view, com.tencent.mm.storage.i8 i8Var) {
        hx4.e eVar;
        z zVarI0;
        oh5.f0 f0Var;
        q qVar;
        z zVarI02;
        q qVar2;
        if (cVar == null || view == null || i8Var == null || (eVar = (hx4.e) cVar.f315255c.a(hx4.e.class)) == null) {
            return;
        }
        g0 g0Var = (g0) eVar;
        boolean z16 = view instanceof com.tencent.mm.ui.chatting.viewitems.zi;
        String str = g0Var.f187393e;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "maybeAppMsgWxaViewExpose, view: " + view + ", why?", null);
            return;
        }
        if (!g0Var.j0()) {
            p pVarO0 = g0Var.o0(i8Var);
            if (pVarO0 == null || (zVarI02 = g0Var.i0(pVarO0)) == null || (qVar2 = zVarI02.f188393a) == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxaReportComponent", "markExpose, msgId: " + qVar2.f187963a, null);
            qVar2.f187974l = true;
            return;
        }
        com.tencent.mm.ui.chatting.viewitems.zi ziVar = (com.tencent.mm.ui.chatting.viewitems.zi) view;
        SparseArray sparseArray = g0Var.f187398m;
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            g0Var.f187398m = sparseArray;
        }
        com.tencent.mm.storage.i8 i8Var2 = (com.tencent.mm.storage.i8) sparseArray.get(ziVar.hashCode());
        if (i8Var2 != null && i8Var.P0() == i8Var2.P0()) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "maybeAppMsgWxaViewExpose, msg is the same as originMsg, why?", null);
            return;
        }
        if (i8Var2 != null) {
            LongSparseArray longSparseArray = g0Var.f187397i;
            if (longSparseArray == null) {
                longSparseArray = new LongSparseArray();
                g0Var.f187397i = longSparseArray;
            }
            z zVar = (z) longSparseArray.get(i8Var2.P0());
            if (zVar == null || (qVar = zVar.f188393a) == null) {
                f0Var = null;
            } else {
                qVar.b(null);
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.s(str, "maybeAppMsgWxaViewExpose, originMsg is not AppMsgWxa, originMsg: " + g0Var.q0(i8Var2) + ", why?", null);
            }
            p pVarO02 = g0Var.o0(i8Var2);
            if (pVarO02 != null) {
                View.OnAttachStateChangeListener onAttachStateChangeListener = pVarO02.f187914d;
                if (onAttachStateChangeListener != null) {
                    view.removeOnAttachStateChangeListener(onAttachStateChangeListener);
                }
                pVarO02.f187914d = null;
            }
        }
        p pVarO03 = g0Var.o0(i8Var);
        if (pVarO03 == null || (zVarI0 = g0Var.i0(pVarO03)) == null) {
            return;
        }
        SparseArray sparseArray2 = g0Var.f187398m;
        if (sparseArray2 == null) {
            sparseArray2 = new SparseArray();
            g0Var.f187398m = sparseArray2;
        }
        sparseArray2.put(ziVar.hashCode(), i8Var);
        s sVar = new s(zVarI0);
        pVarO03.f187914d = sVar;
        view.addOnAttachStateChangeListener(sVar);
    }
}
