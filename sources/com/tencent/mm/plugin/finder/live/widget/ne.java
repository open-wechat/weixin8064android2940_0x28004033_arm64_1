package com.tencent.mm.plugin.finder.live.widget;

import android.widget.TextView;

/* loaded from: classes3.dex */
public final class ne extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ re f112607d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne(re reVar) {
        super(2);
        this.f112607d = reVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        re reVar = this.f112607d;
        reVar.f113039t = iIntValue;
        reVar.f113040u = iIntValue2;
        TextView textView = reVar.f113038s;
        if (textView != null) {
            textView.setText(reVar.x(iIntValue));
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("visibilityDescTv");
        throw null;
    }
}
