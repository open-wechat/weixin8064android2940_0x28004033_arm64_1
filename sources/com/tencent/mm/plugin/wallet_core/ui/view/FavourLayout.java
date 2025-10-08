package com.tencent.mm.plugin.wallet_core.ui.view;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import is4.a;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public class FavourLayout extends LinearLayout {
    public FavourLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setWording(LinkedList<String> linkedList) {
        removeAllViews();
        Iterator<String> it = linkedList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            TextView textView = new TextView(getContext());
            textView.setText(next);
            textView.setTextColor(Color.parseColor("#ff891e"));
            textView.setTextSize(0, a.h(getContext(), R.dimen.f36736j4));
            addView(textView);
        }
    }

    public FavourLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
