package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;

/* loaded from: classes2.dex */
public final class b2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderCommentUI f103952d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.finder.view.o4 f103953e;

    public b2(FinderCommentUI finderCommentUI, com.tencent.mm.plugin.finder.view.o4 o4Var) {
        this.f103952d = finderCommentUI;
        this.f103953e = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderCommentDrawer finderCommentDrawerU6 = this.f103952d.U6();
        com.tencent.mm.plugin.finder.view.o4 o4Var = this.f103953e;
        FinderCommentDrawer.v(finderCommentDrawerU6, o4Var.f124714a, o4Var.f124715b, o4Var.f124716c, o4Var.f124717d, o4Var.f124718e, o4Var.f124719f, true, false, 0, false, 0L, 0, 0, null, 0, 32640, null);
    }
}
