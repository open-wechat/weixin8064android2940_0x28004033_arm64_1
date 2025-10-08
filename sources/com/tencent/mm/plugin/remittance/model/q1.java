package com.tencent.mm.plugin.remittance.model;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final q1 f147674d = new q1();

    public q1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        TextView textView = it instanceof TextView ? (TextView) it : null;
        return Boolean.valueOf(textView != null && textView.getVisibility() == 0);
    }
}
