package com.tencent.mm.plugin.multitalk.ui;

import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.widget.CollapseView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import k83.a1;
import k83.g3;

/* loaded from: classes12.dex */
public class k implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTalkMainUI f141481d;

    public k(MultiTalkMainUI multiTalkMainUI) {
        this.f141481d = multiTalkMainUI;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        MultiTalkMainUI multiTalkMainUI = this.f141481d;
        int iC = nk.f(multiTalkMainUI.getContext()) ? nk.c(multiTalkMainUI.getContext()) : 0;
        CollapseView collapseView = multiTalkMainUI.f141422f.H;
        if (collapseView != null && collapseView.findViewById(R.id.m7i) != null) {
            m2.j("MicroMsg.MT.MultiTalkTalkingUILogic", "applyBottomMarin %s", Integer.valueOf(iC));
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) collapseView.findViewById(R.id.m7i).getLayoutParams();
            layoutParams.bottomMargin = iC;
            collapseView.findViewById(R.id.m7i).setLayoutParams(layoutParams);
        }
        g3 g3Var = multiTalkMainUI.f141424h;
        if (g3Var.f287413v) {
            a1 a1VarE = g3Var.e();
            a1VarE.getClass();
            m2.j("MicroMsg.MT.ControlPanelLogic", "updateNavigationBarHeight() called with: height = " + iC, null);
            a1VarE.f287282x = iC;
            a1VarE.h(a1VarE.f287277s, false);
        } else {
            m2.s("MicroMsg.MT.MultiTalkNewTalkingUILogic", "updateNavigationBarHeight: view not showing, do not update", null);
        }
        multiTalkMainUI.K6().getViewTreeObserver().removeOnGlobalLayoutListener(multiTalkMainUI.f141433t);
    }
}
