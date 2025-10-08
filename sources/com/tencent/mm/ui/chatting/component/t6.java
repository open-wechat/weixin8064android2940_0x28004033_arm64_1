package com.tencent.mm.ui.chatting.component;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class t6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ y6 f188101d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(y6 y6Var) {
        super(0);
        this.f188101d = y6Var;
    }

    @Override // di5.a
    public Object invoke() {
        View viewI0 = y6.i0(this.f188101d);
        TextView textView = viewI0 != null ? (TextView) viewI0.findViewById(R.id.u5o) : null;
        if (textView != null) {
            textView.setTextSize(0, is4.a.f(textView.getContext(), R.dimen.r));
        }
        return textView;
    }
}
