package com.tencent.mm.plugin.game.media;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import je0.c;
import yt2.c0;

/* loaded from: classes3.dex */
public class GameVideoTagContainer extends LinearLayout {
    public GameVideoTagContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
    }

    public void setData(LinkedList<c0> linkedList) {
        if (x8.L0(linkedList)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        while (getChildCount() < linkedList.size()) {
            ImageView imageView = new ImageView(getContext());
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.height = lk.a(getContext(), 14);
            layoutParams.rightMargin = lk.a(getContext(), 4);
            imageView.setLayoutParams(layoutParams);
            addView(imageView);
        }
        for (int i16 = 0; i16 < getChildCount(); i16++) {
            View childAt = getChildAt(i16);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(childAt, arrayList.toArray(), "com/tencent/mm/plugin/game/media/GameVideoTagContainer", "setData", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(childAt, "com/tencent/mm/plugin/game/media/GameVideoTagContainer", "setData", "(Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        for (int i17 = 0; i17 < linkedList.size(); i17++) {
            c0 c0Var = linkedList.get(i17);
            ImageView imageView2 = (ImageView) getChildAt(i17);
            ((LinearLayout.LayoutParams) imageView2.getLayoutParams()).width = lk.a(getContext(), c0Var.f439363f);
            vu0.a.b().g(c0Var.f439362e, imageView2);
            imageView2.setVisibility(0);
        }
    }

    public GameVideoTagContainer(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
