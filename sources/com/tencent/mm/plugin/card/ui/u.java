package com.tencent.mm.plugin.card.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class u implements di5.l {
    public u(a0 a0Var) {
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        return ((TextView) view.findViewById(R.id.b8p)).getText().toString() + ((TextView) view.findViewById(R.id.b8o)).getText().toString();
    }
}
