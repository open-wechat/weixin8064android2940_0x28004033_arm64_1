package com.tencent.mm.plugin.mmsight.ui;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class y2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z2 f140653d;

    public y2(z2 z2Var) {
        this.f140653d = z2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        z2 z2Var = this.f140653d;
        co.a.makeText(z2Var.f140657a, R.string.gw9, 1).show();
        z2Var.f140657a.setSelfNavigationBarVisible(8);
        z2Var.f140657a.f140437q.setVisibility(0);
        z2Var.f140657a.f140439r.setVisibility(0);
        z2Var.f140657a.f140454y.setVisibility(0);
    }
}
