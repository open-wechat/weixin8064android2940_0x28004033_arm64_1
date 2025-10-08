package com.tencent.mm.plugin.ball.ui;

import android.animation.AnimatorListenerAdapter;

/* loaded from: classes13.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f87896d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnimatorListenerAdapter f87897e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f87898f;

    public m0(q0 q0Var, boolean z16, AnimatorListenerAdapter animatorListenerAdapter) {
        this.f87898f = q0Var;
        this.f87896d = z16;
        this.f87897e = animatorListenerAdapter;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f87898f.d(this.f87896d, this.f87897e);
    }
}
