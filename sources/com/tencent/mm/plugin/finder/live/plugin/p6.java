package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveTextIndicator;

/* loaded from: classes3.dex */
public final class p6 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f107790d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(q7 q7Var) {
        super(4);
        this.f107790d = q7Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj).intValue();
        View child = (View) obj2;
        ((Boolean) obj3).booleanValue();
        kotlin.jvm.internal.o.g(child, "child");
        q7 q7Var = this.f107790d;
        q7Var.Q = iIntValue;
        FinderLiveTextIndicator finderLiveTextIndicator = q7Var.f107935s;
        TextView textView = finderLiveTextIndicator.f109743e;
        TextView textView2 = finderLiveTextIndicator.f109742d;
        if (iIntValue == 0) {
            textView2.setAlpha(1.0f);
            textView.setAlpha(0.5f);
        } else {
            textView2.setAlpha(0.5f);
            textView.setAlpha(1.0f);
        }
        return oh5.f0.f319900a;
    }
}
