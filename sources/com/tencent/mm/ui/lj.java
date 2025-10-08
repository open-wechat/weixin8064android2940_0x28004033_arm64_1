package com.tencent.mm.ui;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes2.dex */
public final class lj extends TouchDelegate {

    /* renamed from: a, reason: collision with root package name */
    public final View f195934a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj(Rect bounds, View delegateView) {
        super(bounds, delegateView);
        kotlin.jvm.internal.o.g(bounds, "bounds");
        kotlin.jvm.internal.o.g(delegateView, "delegateView");
        this.f195934a = delegateView;
    }
}
