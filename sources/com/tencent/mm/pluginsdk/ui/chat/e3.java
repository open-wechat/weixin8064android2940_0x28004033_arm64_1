package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.Animator;
import com.tencent.mm.autogen.mmdata.rpt.PanelEnterActionStruct;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class e3 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179988d;

    public e3(ChatFooter chatFooter) {
        this.f179988d = chatFooter;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int iK;
        ai4.l lVar = ChatFooter.f179661y5;
        ChatFooter chatFooter = this.f179988d;
        chatFooter.getClass();
        try {
            int iK2 = chatFooter.f179696h.k(14);
            if (iK2 != -1 && iK2 == chatFooter.f179696h.getCurScreen()) {
                j4 j4Var = chatFooter.D2;
                String strC = j4Var == null ? chatFooter.f179676d : j4Var.c();
                PanelEnterActionStruct panelEnterActionStruct = new PanelEnterActionStruct();
                panelEnterActionStruct.f56916d = panelEnterActionStruct.b("RoomName", strC, true);
                if (chatFooter.f179783x.getVisibility() == 0) {
                    panelEnterActionStruct.f56917e = 1L;
                } else {
                    panelEnterActionStruct.f56917e = 0L;
                }
                panelEnterActionStruct.f56918f = panelEnterActionStruct.b("AppList", "19", true);
                panelEnterActionStruct.f56919g = iK2 + 1;
                panelEnterActionStruct.k();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "handleExposureReport Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
        try {
            int iK3 = chatFooter.f179696h.k(11);
            if (iK3 != -1 && iK3 == chatFooter.f179696h.getCurScreen()) {
                j4 j4Var2 = chatFooter.D2;
                String strC2 = j4Var2 == null ? chatFooter.f179676d : j4Var2.c();
                PanelEnterActionStruct panelEnterActionStruct2 = new PanelEnterActionStruct();
                panelEnterActionStruct2.f56916d = panelEnterActionStruct2.b("RoomName", strC2, true);
                if (chatFooter.f179783x.getVisibility() == 0) {
                    panelEnterActionStruct2.f56917e = 1L;
                } else {
                    panelEnterActionStruct2.f56917e = 0L;
                }
                panelEnterActionStruct2.f56918f = panelEnterActionStruct2.b("AppList", "11", true);
                panelEnterActionStruct2.f56919g = iK3 + 1;
                if (com.tencent.mm.plugin.newtips.model.i.i(46)) {
                    panelEnterActionStruct2.f56920h = panelEnterActionStruct2.b("HasReddotAppList", "11", true);
                }
                panelEnterActionStruct2.k();
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "handleExposureReport Exception:%s %s", e17.getClass().getSimpleName(), e17.getMessage());
        }
        try {
            AppPanel appPanel = chatFooter.f179696h;
            if (appPanel != null && (iK = appPanel.k(7)) != -1 && iK == chatFooter.f179696h.getCurScreen()) {
                boolean zI = com.tencent.mm.plugin.newtips.model.i.i(55);
                if (zI) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(182, 215);
                }
                HashMap map = new HashMap();
                map.put("redenvelope_entry_has_reddot", Boolean.valueOf(zI));
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("redenvelope_entry", "view_exp", map, 34068);
            }
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "handle Luckymoney ExposureReport Exception:%s %s", e18.getClass().getSimpleName(), e18.getMessage());
        }
        chatFooter.f179696h.animate().setListener(null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
