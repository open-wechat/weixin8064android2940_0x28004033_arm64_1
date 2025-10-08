package com.tencent.mm.plugin.finder.search;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class r2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u2 f118396d;

    public r2(u2 u2Var) {
        this.f118396d = u2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        u2 u2Var = this.f118396d;
        u2Var.f118470t.getHitRect(rect);
        int i16 = -com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.bl);
        rect.inset(i16, i16);
        Object parent = u2Var.f118470t.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setTouchDelegate(new TouchDelegate(rect, u2Var.f118470t));
    }
}
