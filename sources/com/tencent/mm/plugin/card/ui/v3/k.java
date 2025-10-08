package com.tencent.mm.plugin.card.ui.v3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final k f89957d = new k();

    public k() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        TextView textView = (TextView) it.findViewById(R.id.bvx);
        TextView textView2 = (TextView) it.findViewById(R.id.bvr);
        StringBuilder sb6 = new StringBuilder();
        sb6.append((Object) textView.getText());
        sb6.append((Object) textView2.getText());
        return sb6.toString();
    }
}
