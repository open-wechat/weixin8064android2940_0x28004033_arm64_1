package com.tencent.mm.plugin.finder.feed;

import android.graphics.Point;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class of implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f102785d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qf f102786e;

    public of(ViewGroup viewGroup, qf qfVar) {
        this.f102785d = viewGroup;
        this.f102786e = qfVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        ViewGroup viewGroup = this.f102785d;
        ViewTreeObserver viewTreeObserver = viewGroup.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        qf qfVar = this.f102786e;
        jf jfVar = qfVar.f102969j;
        Point point = new Point(viewGroup.getWidth(), viewGroup.getHeight());
        jfVar.getClass();
        jfVar.f101218t = point;
        com.tencent.mm.sdk.platformtools.m2.j(jfVar.f101203e, "setWindowSize: " + point, null);
        Point point2 = new Point(viewGroup.getWidth(), viewGroup.getHeight());
        jf jfVar2 = qfVar.f102969j;
        jfVar2.getClass();
        jfVar2.f101219u = point2;
        com.tencent.mm.sdk.platformtools.m2.j(jfVar2.f101203e, "parentSize: " + point2, null);
        if (qfVar.f102980u) {
            qfVar.r(true);
        }
        return true;
    }
}
