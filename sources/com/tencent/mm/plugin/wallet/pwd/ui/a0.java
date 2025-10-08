package com.tencent.mm.plugin.wallet.pwd.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class a0 implements di5.l {
    public a0(b0 b0Var) {
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        TextView textView = (TextView) view.findViewById(R.id.beb);
        TextView textView2 = (TextView) view.findViewById(R.id.be3);
        StringBuilder sb6 = new StringBuilder();
        if (textView != null) {
            sb6.append(textView.getText());
        }
        if (textView2 != null) {
            sb6.append("," + ((Object) textView2.getText()));
        }
        return sb6.toString();
    }
}
