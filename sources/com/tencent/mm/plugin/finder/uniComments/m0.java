package com.tencent.mm.plugin.finder.uniComments;

import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;

/* loaded from: classes13.dex */
public final class m0 extends androidx.recyclerview.widget.l1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f122527n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(int i16, int i17, Context context) {
        super(context);
        this.f122527n = i16;
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void e(View targetView, androidx.recyclerview.widget.e3 state, androidx.recyclerview.widget.b3 action) {
        kotlin.jvm.internal.o.g(targetView, "targetView");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        targetView.toString();
        state.toString();
        super.e(targetView, state, action);
        int iH = h(targetView, m());
        int i16 = i(targetView, 1);
        if (k((int) Math.sqrt((iH * iH) + (i16 * i16))) > 0) {
            action.b(-iH, (-i16) + 0, this.f122527n, new LinearInterpolator());
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public int l(int i16) {
        return this.f122527n;
    }
}
