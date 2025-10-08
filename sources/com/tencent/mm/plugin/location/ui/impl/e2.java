package com.tencent.mm.plugin.location.ui.impl;

import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class e2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f136128d;

    public e2(x1 x1Var) {
        this.f136128d = x1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        x1 x1Var = this.f136128d;
        FrameLayout frameLayout = (FrameLayout) x1Var.m(R.id.jbp);
        RelativeLayout relativeLayout = (RelativeLayout) x1Var.W.findViewById(R.id.in_);
        if (frameLayout == null || relativeLayout.getHeight() < 1) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TrackMapUI", "mapcontent is null!", null);
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) frameLayout.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        }
        layoutParams.height = frameLayout.getHeight() - relativeLayout.getHeight();
        frameLayout.setLayoutParams(layoutParams);
        x1Var.f136071t.setLogoMargin(new int[]{24, 24});
    }
}
