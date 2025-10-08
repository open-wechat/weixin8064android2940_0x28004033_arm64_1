package com.tencent.mm.plugin.finder.view;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes10.dex */
public final class qi implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSnsHeaderView f124843d;

    public qi(FinderSnsHeaderView finderSnsHeaderView) {
        this.f124843d = finderSnsHeaderView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        FinderSnsHeaderView finderSnsHeaderView = this.f124843d;
        finderSnsHeaderView.getClearBtn().getHitRect(rect);
        rect.inset(rect.width() * (-2), -rect.width());
        Object parent = finderSnsHeaderView.getClearBtn().getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setTouchDelegate(new TouchDelegate(rect, finderSnsHeaderView.getClearBtn()));
    }
}
