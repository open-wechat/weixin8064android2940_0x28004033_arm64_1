package com.tencent.mm.plugin.appbrand.ui;

import android.graphics.drawable.Animatable;
import android.widget.ProgressBar;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class z6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b7 f85137d;

    public z6(b7 b7Var) {
        this.f85137d = b7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c7 c7Var = this.f85137d.f84344e;
        int i16 = c7.A;
        ProgressBar progressBar = (ProgressBar) c7Var.findViewById(R.id.lbi);
        if (progressBar == null || !(progressBar.getIndeterminateDrawable() instanceof Animatable)) {
            return;
        }
        ((Animatable) progressBar.getIndeterminateDrawable()).stop();
    }
}
