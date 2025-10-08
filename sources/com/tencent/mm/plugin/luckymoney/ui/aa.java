package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class aa extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final aa f138039d = new aa();

    public aa() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        kotlin.jvm.internal.o.g(view, "view");
        TextView textView = (TextView) view.findViewById(R.id.j1a);
        TextView textView2 = (TextView) view.findViewById(R.id.j1b);
        TextView textView3 = (TextView) view.findViewById(R.id.j1_);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(textView != null ? textView.getText() : null);
        sb6.append(textView2 != null ? textView2.getText() : null);
        sb6.append(textView3 != null ? textView3.getText() : null);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
