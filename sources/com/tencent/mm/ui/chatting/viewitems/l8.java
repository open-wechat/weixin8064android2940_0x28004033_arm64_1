package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import wq4.pf2;

/* loaded from: classes9.dex */
public final class l8 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f191704a;

    /* renamed from: b, reason: collision with root package name */
    public nx4.c f191705b;

    public l8(boolean z16) {
        this.f191704a = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.tencent.mm.ui.chatting.viewitems.a0 r33, com.tencent.mm.ui.chatting.viewitems.ChattingItemAppMsgFinderOrder$AppMsgFinderOrderHolder r34, com.tencent.mm.ui.chatting.adapter.q r35, nx4.c r36, com.tencent.mm.storage.i8 r37, java.lang.String r38) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 963
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.l8.a(com.tencent.mm.ui.chatting.viewitems.a0, com.tencent.mm.ui.chatting.viewitems.ChattingItemAppMsgFinderOrder$AppMsgFinderOrderHolder, com.tencent.mm.ui.chatting.adapter.q, nx4.c, com.tencent.mm.storage.i8, java.lang.String):void");
    }

    public final View b(LayoutInflater layoutInflater, View view) {
        if (view != null && view.getTag() != null) {
            return view;
        }
        boolean z16 = this.f191704a;
        zi ziVar = z16 ? new zi(layoutInflater, R.layout.f44604v3) : new zi(layoutInflater, R.layout.f44653wn);
        ziVar.setTag(new ChattingItemAppMsgFinderOrder$AppMsgFinderOrderHolder().build(ziVar, !z16));
        return ziVar;
    }

    public final boolean c(a0 chattingItem, tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        kotlin.jvm.internal.o.g(chattingItem, "chattingItem");
        if (g4Var == null || view == null) {
            return false;
        }
        nx4.c cVar = this.f191705b;
        if (cVar != null) {
            if (this.f191704a) {
                Object tag = view.getTag();
                kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag");
                ((gt) tag).c();
                if (i8Var != null) {
                    g4Var.removeItem(116);
                }
            } else {
                Object tag2 = view.getTag();
                kotlin.jvm.internal.o.e(tag2, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag");
                int iC = ((gt) tag2).c();
                if (i8Var != null) {
                    g4Var.removeItem(116);
                    if ((i8Var.S0() == 2 || i8Var.S0() == 3 || i8Var.k2() == 1) && a0.H(i8Var, cVar) && a0.F(i8Var.V0()) && !cVar.y()) {
                        g4Var.c(iC, 123, 0, view.getContext().getString(R.string.f46841b40), R.raw.icons_filled_previous);
                    }
                }
            }
        }
        return true;
    }

    public final boolean d(View view, nx4.c cVar, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        rn0.q qVarU = rn0.q.u(msg.X1());
        if (qVarU == null || cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgFinderOrder", "onItemClick content is null", null);
        } else {
            pf2 pf2Var = ((pp2.j) qVarU.x(pp2.j.class)).f329491b;
            Activity activityG = cVar.g();
            kotlin.jvm.internal.o.f(activityG, "getContext(...)");
            String string = pf2Var.getString(6);
            if (string == null) {
                string = "";
            }
            String string2 = pf2Var.getString(7);
            String str = string2 != null ? string2 : "";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgFinderOrder", "enterShoppingWeApp appId:" + string + ",enterPath:" + str, null);
            j11.w0 w0Var = new j11.w0();
            w0Var.f275952b = string;
            w0Var.f275960f = str;
            w0Var.f275967k = com.tencent.mm.plugin.appbrand.jsapi.pay.j0.CTRL_INDEX;
            ((dz0.p7) ((v52.d5) bv4.n0.c(v52.d5.class))).getClass();
            w0Var.f275954c = md2.j4.f304079a.x();
            w0Var.G = new HalfScreenConfig(true, 0, null, false, null, false, null, h21.a2.f258102f, false, false, null, null, false, false, null, false, 0, null, 0, 0, 0, false, false, false, null, false, HalfScreenConfig.CustomSubjectInfo.f72965f, 0, false, null, false, 0, false, false, false, false, null, null, null, false, null, null, false, -67108994, 2047, null);
            w0Var.K = new k8();
            ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(activityG, w0Var);
        }
        com.tencent.mm.ui.chatting.component.g0.f187392r.a(cVar, view, msg);
        return true;
    }

    public final void e(View v16, nx4.c ui6, com.tencent.mm.storage.i8 msg) throws Throwable {
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (this.f191704a || !msg.n2()) {
            return;
        }
        com.tencent.mm.pluginsdk.model.app.t0.z(msg);
        nt0.g9.f(msg.getMsgId(), msg.V0());
        ui6.H(true);
    }
}
