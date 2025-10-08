package com.tencent.mm.plugin.ball.ui;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d0 f87862d;

    public b0(d0 d0Var) {
        this.f87862d = d0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        d0 d0Var = this.f87862d;
        if (d0Var.f87868e.getParent() != null) {
            ((ViewGroup) d0Var.f87868e.getParent()).removeView(d0Var.f87868e);
        }
    }
}
