package com.tencent.mm.plugin.remittance.mobile.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class c2 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ d2 f147349d;

    public c2(d2 d2Var) {
        this.f147349d = d2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d2 d2Var = this.f147349d;
        TextView textView = (TextView) d2Var.findViewById(R.id.jnp);
        TextView textView2 = (TextView) d2Var.findViewById(R.id.jnq);
        if (textView == null || textView2 == null) {
            return "";
        }
        return textView.getText().toString() + textView2.getText().toString();
    }
}
