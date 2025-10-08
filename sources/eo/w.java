package eo;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes7.dex */
public abstract class w extends d2 {
    public static final void l(Activity activity) {
        if (activity == null) {
            return;
        }
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        d2.f182023b = (activity.getResources().getDisplayMetrics().heightPixels - a.a(activity)) - rect.top;
    }

    public static final void m(Context context, int i16) {
        int iD = d2.d(context, 0);
        int iC = d2.c(context);
        if (i16 < iD) {
            i16 = iD;
        }
        if (i16 <= iC) {
            iC = i16;
        }
        d2.k(context, iC);
        r4.H(a3.e()).putInt("com.tencent.mm.compatible.util.keybord.height", iC);
    }
}
