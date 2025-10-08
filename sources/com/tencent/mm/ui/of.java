package com.tencent.mm.ui;

import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.conversation.MainUI;

/* loaded from: classes9.dex */
public class of implements com.tencent.mm.ui.tools.sb {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pf f196284a;

    public of(pf pfVar) {
        this.f196284a = pfVar;
    }

    @Override // com.tencent.mm.ui.tools.sb
    public void a() {
        pf pfVar = this.f196284a;
        boolean zP0 = pfVar.f196353a.f185448m.p0();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "[onDrawed] isReadyToStartAnim:%s ", Boolean.valueOf(zP0));
        if (zP0) {
            NewChattingTabUI newChattingTabUI = pfVar.f196353a;
            newChattingTabUI.f185448m.w0();
            BaseChattingUIFragment baseChattingUIFragment = newChattingTabUI.f185448m;
            baseChattingUIFragment.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseChattingUIFragment", "onDrawReadyForAnimStart called", null);
            ((hy4.i) ((hy4.u) ((hz4.e) baseChattingUIFragment.h0()).f265890a).f265768e).a();
            d8 d8Var = newChattingTabUI.f185437b;
            if (d8Var != null) {
                HomeUI homeUI = (HomeUI) d8Var;
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_chatting_ui_anim_suspend_request_layout, 1) == 1) {
                    MMFragment mMFragmentH = homeUI.f185171t.h(0);
                    if (mMFragmentH instanceof MainUI) {
                        ((MainUI) mMFragmentH).c0(0L);
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.HomeUI", "Suspend requestLayout() disabled.", null);
                }
                te.f196678d.c();
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.NewChattingTabUI", "Unexpecte situation, notifyChattingUIAnimationStart() failed.", null);
            }
            if (newChattingTabUI.f185448m.getSwipeBackLayout() != null) {
                newChattingTabUI.f185448m.getSwipeBackLayout().setNeedChangeWindowBackground(false);
                newChattingTabUI.f185448m.getSwipeBackLayout().startAnimation(newChattingTabUI.f185454s);
            } else {
                newChattingTabUI.f185448m.getView().startAnimation(newChattingTabUI.f185454s);
            }
            newChattingTabUI.f185438c.setOndispatchDraw(null);
        }
    }
}
