package com.tencent.mm.plugin.ball.ui;

import android.animation.AnimatorListenerAdapter;

/* loaded from: classes13.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f87914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnimatorListenerAdapter f87915e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f87916f;

    public n0(q0 q0Var, boolean z16, AnimatorListenerAdapter animatorListenerAdapter) {
        this.f87916f = q0Var;
        this.f87914d = z16;
        this.f87915e = animatorListenerAdapter;
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = this.f87916f.f87929d;
        if (nVar != null) {
            nVar.h(this.f87914d, this.f87915e);
        }
    }
}
