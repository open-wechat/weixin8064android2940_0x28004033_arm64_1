package com.tencent.mm.plugin.card.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class v implements di5.l {
    public v(a0 a0Var) {
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        return ((TextView) view.findViewById(R.id.mg9)).getText().toString() + ' ' + ((TextView) view.findViewById(R.id.mg6)).getText().toString();
    }
}
