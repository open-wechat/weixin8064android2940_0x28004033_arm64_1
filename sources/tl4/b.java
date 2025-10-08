package tl4;

import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes12.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static float f365591a = Float.MAX_VALUE;

    /* renamed from: b, reason: collision with root package name */
    public static float f365592b = Float.MAX_VALUE;

    /* renamed from: c, reason: collision with root package name */
    public static int f365593c = -1;

    /* renamed from: d, reason: collision with root package name */
    public static float f365594d = 48.0f;

    public static float a() {
        float f16;
        synchronized (b.class) {
            if (f365592b == Float.MAX_VALUE) {
                Display defaultDisplay = ((WindowManager) a3.f181960a.getSystemService("window")).getDefaultDisplay();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                defaultDisplay.getMetrics(displayMetrics);
                f365592b = displayMetrics.density * a3.f181960a.getResources().getConfiguration().fontScale;
            }
            f16 = f365592b;
        }
        return f16;
    }

    public static int b() {
        float f16;
        if (f365593c == -1) {
            synchronized (b.class) {
                try {
                    if (f365591a == Float.MAX_VALUE) {
                        Display defaultDisplay = ((WindowManager) a3.f181960a.getSystemService("window")).getDefaultDisplay();
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        defaultDisplay.getMetrics(displayMetrics);
                        f365591a = displayMetrics.density;
                    }
                    f16 = f365591a;
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            f365593c = Math.round(f16 * 30.0f);
        }
        return f365593c;
    }
}
