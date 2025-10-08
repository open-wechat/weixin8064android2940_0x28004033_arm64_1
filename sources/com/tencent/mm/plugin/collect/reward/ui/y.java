package com.tencent.mm.plugin.collect.reward.ui;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f90921d;

    public y(z zVar) {
        this.f90921d = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(this.f90921d.f90922a, R.string.i87, 1).show();
    }
}
