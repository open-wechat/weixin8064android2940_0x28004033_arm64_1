package com.tencent.mm.plugin.finder.live.view;

import android.widget.TextView;

/* loaded from: classes3.dex */
public final class m6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n6 f110124d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(n6 n6Var) {
        super(1);
        this.f110124d = n6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        n6 n6Var = this.f110124d;
        n6Var.f110163x = iIntValue;
        TextView textView = n6Var.f110156q;
        if (textView == null) {
            kotlin.jvm.internal.o.o("selectedLevelDesc");
            throw null;
        }
        textView.setText(iIntValue + "\u7ea7\u53ca\u4ee5\u4e0a");
        return oh5.f0.f319900a;
    }
}
