package com.tencent.mm.plugin.offline.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class d3 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ e3 f143804d;

    public d3(e3 e3Var) {
        this.f143804d = e3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        e3 e3Var = this.f143804d;
        TextView textView = (TextView) e3Var.findViewById(R.id.pf9);
        TextView textView2 = (TextView) e3Var.findViewById(R.id.pf8);
        StringBuilder sb6 = new StringBuilder();
        if (textView != null) {
            sb6.append(textView.getText());
        }
        if (textView2 != null) {
            sb6.append(textView2.getText());
        }
        return sb6.toString();
    }
}
