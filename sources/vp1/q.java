package vp1;

import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes12.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static float f385347a = Float.MAX_VALUE;

    /* renamed from: b, reason: collision with root package name */
    public static float f385348b = Float.MAX_VALUE;

    /* renamed from: c, reason: collision with root package name */
    public static int f385349c = -1;

    /* renamed from: d, reason: collision with root package name */
    public static float f385350d = 48.0f;

    public static float a() {
        float f16;
        synchronized (q.class) {
            if (f385348b == Float.MAX_VALUE) {
                Display defaultDisplay = ((WindowManager) a3.f181960a.getSystemService("window")).getDefaultDisplay();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                defaultDisplay.getMetrics(displayMetrics);
                f385348b = displayMetrics.density * a3.f181960a.getResources().getConfiguration().fontScale;
            }
            f16 = f385348b;
        }
        return f16;
    }

    public static int b() {
        float f16;
        if (f385349c == -1) {
            synchronized (q.class) {
                try {
                    if (f385347a == Float.MAX_VALUE) {
                        Display defaultDisplay = ((WindowManager) a3.f181960a.getSystemService("window")).getDefaultDisplay();
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        defaultDisplay.getMetrics(displayMetrics);
                        f385347a = displayMetrics.density;
                    }
                    f16 = f385347a;
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            f385349c = Math.round(f16 * 30.0f);
        }
        return f385349c;
    }
}
