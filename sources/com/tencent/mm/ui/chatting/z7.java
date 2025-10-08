package com.tencent.mm.ui.chatting;

import android.content.res.Resources;
import com.tencent.mm.ui.widget.SwipeBackLayout;

/* loaded from: classes12.dex */
public class z7 extends nx4.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingUIFragment f193344d;

    public z7(ChattingUIFragment chattingUIFragment) {
        this.f193344d = chattingUIFragment;
    }

    @Override // nx4.m
    public void a() throws Resources.NotFoundException {
        ChattingUIFragment chattingUIFragment = this.f193344d;
        chattingUIFragment.s0();
        if (chattingUIFragment.thisActivity() instanceof wm.s) {
            ((wm.s) chattingUIFragment.thisActivity()).f6();
        }
        if (chattingUIFragment.isCurrentActivity || !chattingUIFragment.isSupportNavigationSwipeBack()) {
            chattingUIFragment.H0();
            return;
        }
        SwipeBackLayout swipeBackLayout = chattingUIFragment.getSwipeBackLayout();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SwipeBackLayout", "scrollToFinishActivity, Scrolling %B, hasTranslucent %B, hasCallPopOut %B", Boolean.valueOf(swipeBackLayout.f198044v), Boolean.valueOf(swipeBackLayout.f198042t), Boolean.valueOf(swipeBackLayout.f198043u));
        if (swipeBackLayout.a()) {
            return;
        }
        if (!swipeBackLayout.B || swipeBackLayout.f198031f == 0) {
            y45.p2.b(0.0f);
        }
        swipeBackLayout.f198044v = true;
        swipeBackLayout.f198043u = false;
        int width = swipeBackLayout.f198034i.getWidth() + swipeBackLayout.f198037o.getIntrinsicWidth() + 10;
        j25.c cVar = swipeBackLayout.f198035m;
        cVar.f276482v = swipeBackLayout.f198034i;
        cVar.f276463c = -1;
        cVar.i(width, 0, 0, 0, 260L);
        swipeBackLayout.invalidate();
        y45.u2 u2Var = swipeBackLayout.H;
        if (u2Var != null) {
            u2Var.onDrag();
        }
        y45.p2.a(true, 0, !swipeBackLayout.B);
        swipeBackLayout.E = true;
    }
}
