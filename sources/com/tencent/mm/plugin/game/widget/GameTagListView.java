package com.tencent.mm.plugin.game.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import je0.c;
import r75.a0;

/* loaded from: classes.dex */
public class GameTagListView extends LinearLayout implements a0 {

    /* renamed from: d, reason: collision with root package name */
    public int f133511d;

    /* renamed from: e, reason: collision with root package name */
    public int f133512e;

    public GameTagListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void a(LinkedList linkedList, int i16) {
        if (x8.L0(linkedList)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        while (getChildCount() < linkedList.size()) {
            TextView textView = new TextView(getContext());
            textView.setBackgroundResource(R.drawable.f38635af5);
            textView.setMaxLines(1);
            textView.setTextColor(this.f133511d);
            textView.setTextSize(0, this.f133512e);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, 0, getResources().getDimensionPixelSize(R.dimen.f36641ge), 0);
            textView.setLayoutParams(layoutParams);
            addView(textView);
        }
        float fMeasureText = 0.0f;
        int i17 = 0;
        while (true) {
            if (i17 >= linkedList.size()) {
                break;
            }
            String str = (String) linkedList.get(i17);
            TextView textView2 = (TextView) getChildAt(i17);
            textView2.setVisibility(0);
            textView2.setText(str);
            fMeasureText = fMeasureText + textView2.getPaint().measureText(str) + textView2.getPaddingLeft() + textView2.getPaddingRight() + getResources().getDimensionPixelSize(R.dimen.f36641ge);
            if (fMeasureText > i16) {
                textView2.setVisibility(8);
                break;
            }
            i17++;
        }
        while (i17 < getChildCount()) {
            int i18 = i17 + 1;
            View childAt = getChildAt(i17);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/game/widget/GameTagListView", "setData", "(Ljava/util/LinkedList;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(childAt, "com/tencent/mm/plugin/game/widget/GameTagListView", "setData", "(Ljava/util/LinkedList;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            i17 = i18;
        }
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f133511d = getResources().getColor(R.color.f36021sf);
        this.f133512e = getResources().getDimensionPixelSize(R.dimen.f36645gi);
    }
}
