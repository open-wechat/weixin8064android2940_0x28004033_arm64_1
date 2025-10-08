package com.tencent.mm.plugin.finder.convert;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class uj implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f99017d;

    public uj(View view) {
        this.f99017d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f99017d;
        view.getHitRect(rect);
        int i16 = -com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36462bl);
        rect.inset(i16, i16);
        Object parent = view.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setTouchDelegate(new TouchDelegate(rect, view));
    }
}
