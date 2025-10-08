package com.tencent.mm.plugin.card.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class g4 implements di5.l {
    public g4(h4 h4Var) {
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        return ((TextView) view.findViewById(R.id.mu6)).getText().toString() + ((TextView) view.findViewById(R.id.mtz)).getText().toString() + ((TextView) view.findViewById(R.id.mu2)).getText().toString();
    }
}
