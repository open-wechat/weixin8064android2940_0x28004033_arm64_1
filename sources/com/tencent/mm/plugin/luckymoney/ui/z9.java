package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class z9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final z9 f139091d = new z9();

    public z9() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        TextView textView = (TextView) view.findViewById(R.id.j1h);
        TextView textView2 = (TextView) view.findViewById(R.id.j1i);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(textView != null ? textView.getText() : null);
        sb6.append(textView2 != null ? textView2.getText() : null);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
