package com.tencent.mm.plugin.game.luggage.page;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class i0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k0 f131491d;

    public i0(k0 k0Var) {
        this.f131491d = k0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        x0 x0Var = this.f131491d.f131493a;
        int i16 = x0.f131532b2;
        x0Var.getClass();
        Context context = x0Var.f443406d;
        FrameLayout frameLayout = new FrameLayout(context);
        x0Var.L1 = frameLayout;
        frameLayout.setBackgroundColor(0);
        x0Var.L1.setClickable(true);
        x0Var.f172151r.addView(x0Var.L1, new FrameLayout.LayoutParams(-1, -1));
        x0Var.L1.addView(LayoutInflater.from(context).inflate(R.layout.bsh, (ViewGroup) x0Var.f172151r, false), new FrameLayout.LayoutParams(-2, -2, 17));
    }
}
