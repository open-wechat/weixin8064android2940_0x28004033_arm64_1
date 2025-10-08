package com.tencent.mm.plugin.finder.ui;

import android.view.ViewGroup;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderActivityDescUI f121594d;

    public g(FinderActivityDescUI finderActivityDescUI) {
        this.f121594d = finderActivityDescUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderActivityDescUI finderActivityDescUI = this.f121594d;
        ImageView imageView = finderActivityDescUI.Q;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("coverImageView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (finderActivityDescUI.Q == null) {
            kotlin.jvm.internal.o.o("coverImageView");
            throw null;
        }
        layoutParams.height = (int) (r4.getWidth() * 1.3333334f);
        ImageView imageView2 = finderActivityDescUI.Q;
        if (imageView2 != null) {
            imageView2.setLayoutParams(layoutParams);
        } else {
            kotlin.jvm.internal.o.o("coverImageView");
            throw null;
        }
    }
}
