package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.feed.js;
import com.tencent.mm.plugin.finder.feed.lt;
import com.tencent.mm.plugin.finder.viewmodel.component.l70;

/* loaded from: classes2.dex */
public final class rk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTimelineLbsUI f104699d;

    public rk(FinderTimelineLbsUI finderTimelineLbsUI) {
        this.f104699d = finderTimelineLbsUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = FinderTimelineLbsUI.f103826q;
        l70 l70Var = (l70) this.f104699d.component(l70.class);
        lt ltVar = l70Var.f126989d;
        if (ltVar != null) {
            ltVar.i(false);
        }
        js jsVar = l70Var.f126990e;
        if (jsVar != null) {
            jsVar.k(false);
        }
    }
}
