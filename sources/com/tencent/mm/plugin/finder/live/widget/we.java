package com.tencent.mm.plugin.finder.live.widget;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class we implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFansClubTagWidget f113523d;

    public we(FinderLiveFansClubTagWidget finderLiveFansClubTagWidget) {
        this.f113523d = finderLiveFansClubTagWidget;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        FinderLiveFansClubTagWidget finderLiveFansClubTagWidget = this.f113523d;
        finderLiveFansClubTagWidget.getHitRect(rect);
        int i16 = -com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36550dv);
        rect.inset(i16, i16);
        Object parent = finderLiveFansClubTagWidget.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setTouchDelegate(new TouchDelegate(rect, finderLiveFansClubTagWidget));
    }
}
