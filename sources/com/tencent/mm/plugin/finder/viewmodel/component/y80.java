package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.ViewParent;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class y80 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xm2.o9 f128379d;

    public y80(xm2.o9 o9Var) {
        this.f128379d = o9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewParent parentView = this.f128379d.getParentView();
        FinderVideoLayout finderVideoLayout = parentView instanceof FinderVideoLayout ? (FinderVideoLayout) parentView : null;
        if (finderVideoLayout != null) {
            finderVideoLayout.getRetryBtn().performClick();
        }
    }
}
