package com.tencent.mm.plugin.appbrand.debugger;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class c2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f73215d;

    public c2(l2 l2Var) {
        this.f73215d = l2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        l2 l2Var = this.f73215d;
        if (l2Var.f73359e == null) {
            m2.s("MicroMsg.RemoteDebugView", "showDebugView mContentView is null", null);
            return;
        }
        if (!l2Var.c()) {
            l2Var.setBackgroundColor(l2Var.getContext().getResources().getColor(R.color.a9e));
            return;
        }
        l2Var.setVisibility(0);
        if (l2Var.f73359e.indexOfChild(l2Var) == -1) {
            l2Var.f73359e.addView(l2Var);
        }
        l2Var.f73359e.bringChildToFront(l2Var);
        l2Var.setBackgroundColor(l2Var.getContext().getResources().getColor(R.color.t_));
    }
}
