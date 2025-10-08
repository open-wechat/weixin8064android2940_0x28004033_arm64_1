package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class zi implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f128499d;

    public zi(fl flVar) {
        this.f128499d = flVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewFindViewById = this.f128499d.findViewById(R.id.nuq);
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.leftMargin = 0;
            viewFindViewById.setLayoutParams(layoutParams2);
        }
    }
}
