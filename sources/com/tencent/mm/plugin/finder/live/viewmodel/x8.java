package com.tencent.mm.plugin.finder.live.viewmodel;

import android.widget.ProgressBar;

/* loaded from: classes.dex */
public final class x8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ o9 f111062d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8(o9 o9Var) {
        super(0);
        this.f111062d = o9Var;
    }

    @Override // di5.a
    public Object invoke() {
        ProgressBar progressBar = this.f111062d.f110850h;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        return oh5.f0.f319900a;
    }
}
