package com.tencent.mm.plugin.finder.live.viewmodel;

import android.widget.ProgressBar;

/* loaded from: classes.dex */
public final class i8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f110699d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(l8 l8Var) {
        super(0);
        this.f110699d = l8Var;
    }

    @Override // di5.a
    public Object invoke() {
        ProgressBar progressBar = this.f110699d.f110774e;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
