package aa4;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.oj;

/* loaded from: classes3.dex */
public abstract class r {
    public static int[] a(Context context, View view, View view2, boolean z16) {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int height = view.getHeight();
        int i16 = oj.h(context).x;
        view2.measure(0, 0);
        int measuredHeight = view2.getMeasuredHeight();
        int measuredWidth = view2.getMeasuredWidth();
        if (z16) {
            iArr[0] = i16 - measuredWidth;
            iArr[1] = iArr2[1] - measuredHeight;
        } else {
            iArr[0] = i16 - measuredWidth;
            iArr[1] = iArr2[1] + height;
        }
        return iArr;
    }
}
