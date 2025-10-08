package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class r6 implements di5.l {
    public r6(s6 s6Var) {
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View view = (View) obj;
        return ((TextView) view.findViewById(R.id.j38)).getText() + "\n" + ((TextView) view.findViewById(R.id.j37)).getText() + "\n" + ((TextView) view.findViewById(R.id.j31)).getText() + "\n" + ((TextView) view.findViewById(R.id.j32)).getText();
    }
}
