package td1;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;

/* loaded from: classes8.dex */
public abstract class j {
    public static float a(Context context) {
        return is4.a.f(context, R.dimen.md) * k.a(context);
    }

    public static int b(Context context) {
        float f16;
        float f17;
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            if (context.getResources().getConfiguration().orientation != 2) {
                f16 = context.getResources().getConfiguration().screenWidthDp;
                f17 = displayMetrics.density;
            } else {
                if (oj.u(context, false)) {
                    return oj.h(context).x;
                }
                f16 = context.getResources().getConfiguration().screenHeightDp;
                f17 = displayMetrics.density;
            }
            return (int) (f16 * f17);
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrandDesktopSizeHelper", e16, "getScreenWidth exception", new Object[0]);
            return 0;
        }
    }
}
