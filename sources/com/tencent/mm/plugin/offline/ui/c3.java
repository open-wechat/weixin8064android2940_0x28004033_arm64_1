package com.tencent.mm.plugin.offline.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class c3 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ e3 f143797d;

    public c3(e3 e3Var) {
        this.f143797d = e3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        e3 e3Var = this.f143797d;
        TextView textView = (TextView) e3Var.findViewById(R.id.j97);
        TextView textView2 = (TextView) e3Var.findViewById(R.id.nqv);
        if (textView == null || textView2 == null) {
            return "";
        }
        return textView.getText().toString() + textView2.getText().toString();
    }
}
