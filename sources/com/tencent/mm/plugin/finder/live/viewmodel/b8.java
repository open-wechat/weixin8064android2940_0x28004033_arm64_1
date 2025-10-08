package com.tencent.mm.plugin.finder.live.viewmodel;

import android.widget.ProgressBar;

/* loaded from: classes3.dex */
public final class b8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e8 f110514d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8(e8 e8Var) {
        super(0);
        this.f110514d = e8Var;
    }

    @Override // di5.a
    public Object invoke() {
        ProgressBar progressBar = this.f110514d.f110629e;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        return oh5.f0.f319900a;
    }
}
