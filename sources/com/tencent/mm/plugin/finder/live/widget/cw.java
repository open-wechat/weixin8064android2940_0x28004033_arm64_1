package com.tencent.mm.plugin.finder.live.widget;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class cw implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fw f111491d;

    public cw(fw fwVar) {
        this.f111491d = fwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup = (ViewGroup) this.f111491d.F3(R.id.t1l);
        if (viewGroup != null) {
            int minimumHeight = viewGroup.getMinimumHeight();
            if (minimumHeight <= 0 || minimumHeight < viewGroup.getHeight()) {
                viewGroup.setMinimumHeight(viewGroup.getHeight());
            }
        }
    }
}
