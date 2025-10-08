package wa2;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import ba2.s1;
import qb2.h4;

/* loaded from: classes3.dex */
public interface l0 extends cb2.m {
    default void b(boolean z16, boolean z17) {
    }

    default void c(h4 battleInfo) {
        kotlin.jvm.internal.o.g(battleInfo, "battleInfo");
    }

    default void e() {
    }

    void f(boolean z16, int i16, boolean z17);

    default void g() {
    }

    ViewGroup getAnchorAudioModeLayout();

    FrameLayout getAnchorCriticalLayout();

    o92.a getBattleResultWidget();

    s1 getBattleTipsWidget();

    FrameLayout getCriticalGiftLayout();

    ViewGroup getLotteryBubbleRootView();

    ViewGroup getLuckyMoneyRootView();

    cb2.m getMicGiftCallback();

    ViewGroup getVoteBubbleRootView();

    default void i(boolean z16) {
    }

    default void j(boolean z16) {
    }

    default void k(boolean z16) {
    }
}
