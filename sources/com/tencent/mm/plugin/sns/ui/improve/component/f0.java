package com.tencent.mm.plugin.sns.ui.improve.component;

import android.app.Activity;
import android.view.View;
import androidx.recyclerview.widget.b3;
import androidx.recyclerview.widget.e3;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes13.dex */
public final class f0 extends androidx.recyclerview.widget.l1 {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f159010n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(int i16, Activity activity) {
        super(activity);
        this.f159010n = i16;
    }

    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void e(View targetView, e3 state, b3 action) {
        SnsMethodCalculate.markStartTimeMs("onTargetFound", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$unreadScrollListener$1$callback$linearSmoothScroller$1");
        kotlin.jvm.internal.o.g(targetView, "targetView");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        super.e(targetView, state, action);
        int iH = h(targetView, m());
        int i16 = i(targetView, -1);
        int iK = k((int) Math.sqrt((iH * iH) + (i16 * i16)));
        if (iK > 0) {
            action.b(-iH, (-i16) - this.f159010n, iK, this.f7821i);
        }
        SnsMethodCalculate.markEndTimeMs("onTargetFound", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$unreadScrollListener$1$callback$linearSmoothScroller$1");
    }
}
