package com.tencent.mm.plugin.finder.live.widget;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class ld implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeImageView f112420d;

    public ld(WeImageView weImageView) {
        this.f112420d = weImageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        WeImageView weImageView = this.f112420d;
        weImageView.getHitRect(rect);
        rect.inset(-rect.width(), -rect.width());
        Object parent = weImageView.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setTouchDelegate(new TouchDelegate(rect, weImageView));
    }
}
