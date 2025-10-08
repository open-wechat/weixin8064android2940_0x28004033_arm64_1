package com.tencent.mm.plugin.remittance.mobile.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class t0 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ u0 f147411d;

    public t0(u0 u0Var) {
        this.f147411d = u0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        u0 u0Var = this.f147411d;
        TextView textView = (TextView) u0Var.findViewById(R.id.jo1);
        TextView textView2 = (TextView) u0Var.findViewById(R.id.jo4);
        if (textView == null || textView2 == null) {
            return "";
        }
        return textView.getText().toString() + textView2.getText().toString();
    }
}
