package com.tencent.mm.plugin.finder.live.widget;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ay implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ qy f111282d;

    public ay(qy qyVar) {
        this.f111282d = qyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qy qyVar = this.f111282d;
        RecyclerView recyclerView = qyVar.M;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("cardRv");
            throw null;
        }
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("cardRv");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        layoutParams.width = ((Number) ((oh5.n) qyVar.W).getValue()).intValue();
        layoutParams.height = (int) ((r3 - (is4.a.h(qyVar.f111497e, R.dimen.c9) * 2)) * 0.88f);
        recyclerView.setLayoutParams(layoutParams);
    }
}
