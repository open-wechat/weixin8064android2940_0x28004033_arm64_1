package io2;

import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.b3;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.l1;

/* loaded from: classes13.dex */
public final class e extends l1 {
    @Override // androidx.recyclerview.widget.l1, androidx.recyclerview.widget.d3
    public void e(View targetView, e3 state, b3 action) {
        kotlin.jvm.internal.o.g(targetView, "targetView");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(action, "action");
        int iH = h(targetView, m());
        int i16 = i(targetView, n());
        double d16 = i16;
        int iL = l((int) Math.sqrt((iH * iH) + (d16 * d16)));
        if (iL > 0) {
            action.b(-iH, -i16, iL, this.f7820h);
        }
    }

    @Override // androidx.recyclerview.widget.l1
    public int g(int i16, int i17, int i18, int i19, int i26) {
        return i19 - i17;
    }

    @Override // androidx.recyclerview.widget.l1
    public float j(DisplayMetrics displayMetrics) {
        kotlin.jvm.internal.o.g(displayMetrics, "displayMetrics");
        return 4000.0f / displayMetrics.widthPixels;
    }

    @Override // androidx.recyclerview.widget.l1
    public int k(int i16) {
        return l(i16);
    }
}
