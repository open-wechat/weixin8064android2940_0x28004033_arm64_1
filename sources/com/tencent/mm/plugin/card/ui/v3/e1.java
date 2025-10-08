package com.tencent.mm.plugin.card.ui.v3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MapExpandKt;

/* loaded from: classes.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final e1 f89934d = new e1();

    public e1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        TextView textView = (TextView) it.findViewById(R.id.bwc);
        TextView textView2 = (TextView) it.findViewById(R.id.bw5);
        ViewGroup viewGroup = (ViewGroup) it.findViewById(R.id.bw9);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(textView.getText());
        sb6.append(textView2.getText());
        kotlin.jvm.internal.o.d(viewGroup);
        MapExpandKt.visitChild(viewGroup, new d1(sb6));
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
