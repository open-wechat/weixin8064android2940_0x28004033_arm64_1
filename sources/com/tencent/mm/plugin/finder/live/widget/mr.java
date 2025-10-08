package com.tencent.mm.plugin.finder.live.widget;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class mr implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f112530d;

    public mr(View view) {
        this.f112530d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f112530d;
        view.getHitRect(rect);
        int i16 = -com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36550dv);
        rect.inset(i16, i16);
        Object parent = view.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setTouchDelegate(new TouchDelegate(rect, view));
    }
}
