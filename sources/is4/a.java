package is4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes7.dex */
public abstract class a {

    /* renamed from: a */
    public static final SparseIntArray f272365a = new SparseIntArray();

    /* renamed from: b */
    public static float f272366b = 0.0f;

    /* renamed from: c */
    public static boolean f272367c = false;

    /* renamed from: d */
    public static boolean f272368d = true;

    public static float A(Context context) {
        return (l(context) || !E(context)) ? 1.0f : 1.1f;
    }

    public static int B(Context context) {
        if (context != null) {
            return context.getResources().getDisplayMetrics().widthPixels;
        }
        m2.e("MicroMsg.ResourceHelper", "get widthPixels but context is null", null);
        return 0;
    }

    public static boolean C(float f16, float f17) {
        return ((double) Math.abs(f16 - f17)) <= 1.0E-5d;
    }

    public static boolean D(Context context) {
        float fQ = q(context);
        f272366b = fQ;
        return Float.compare(fQ, w(context)) > 0;
    }

    public static boolean E(Context context) {
        float fQ = q(context);
        f272366b = fQ;
        return Float.compare(fQ, z(context)) > 0;
    }

    public static void F(Context context, float f16) {
        r4.H(a3.e()).putFloat("text_size_scale_key", f16);
        f272366b = f16;
    }

    public static int a(Context context, float f16) {
        return Math.round(g(context) * f16);
    }

    public static int b(Context context, int i16) {
        return Math.round(g(context) * i16);
    }

    public static int c(Context context, int i16) {
        return Math.round(i16 / g(context));
    }

    public static int d(Context context, int i16) {
        if (context != null) {
            return context.getResources().getColor(i16);
        }
        m2.e("MicroMsg.ResourceHelper", "get color, resId %d, but context is null", Integer.valueOf(i16));
        return 0;
    }

    public static ColorStateList e(Context context, int i16) {
        if (context != null) {
            return context.getResources().getColorStateList(i16);
        }
        m2.e("MicroMsg.ResourceHelper", "get color state list, resId %d, but context is null", Integer.valueOf(i16));
        return null;
    }

    public static int f(Context context, int i16) throws Resources.NotFoundException {
        int dimensionPixelSize;
        if (context == null) {
            m2.e("MicroMsg.ResourceHelper", "get dimension pixel size, resId %d, but context is null", Integer.valueOf(i16));
            return 0;
        }
        SparseIntArray sparseIntArray = f272365a;
        synchronized (sparseIntArray) {
            dimensionPixelSize = sparseIntArray.get(i16, 0);
        }
        if (dimensionPixelSize <= 0) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(i16);
            synchronized (sparseIntArray) {
                sparseIntArray.put(i16, dimensionPixelSize);
            }
        }
        return dimensionPixelSize;
    }

    public static float g(Context context) {
        if (context == null) {
            context = a3.f181960a;
        }
        return context.getResources().getDisplayMetrics().density;
    }

    public static int h(Context context, int i16) {
        float fQ = q(context);
        if (fQ > 1.4f) {
            fQ = 1.4f;
        }
        return (int) (f(context, i16) * fQ);
    }

    public static Drawable i(Context context, int i16) {
        if (context != null) {
            return context.getResources().getDrawable(i16);
        }
        m2.e("MicroMsg.ResourceHelper", "get drawable, resId %d, but context is null", Integer.valueOf(i16));
        return null;
    }

    public static float j(Context context) {
        float fQ = q(context);
        if (fQ > 1.4f) {
            return 1.4f;
        }
        return fQ;
    }

    public static int k(Context context) {
        if (context != null) {
            return context.getResources().getDisplayMetrics().heightPixels;
        }
        m2.e("MicroMsg.ResourceHelper", "get heightPixels but context is null", null);
        return 0;
    }

    public static boolean l(Context context) {
        if (context != null && !f272367c) {
            f272368d = context.getSharedPreferences(a3.e(), 0).getBoolean("screenResolution_isModifyDensity", true);
            f272367c = true;
        }
        return f272368d;
    }

    public static float m(Context context) {
        if (E(context)) {
            return l(context) ? 1.2f : 1.1f;
        }
        return 1.0f;
    }

    public static float n(Context context) {
        if (context == null) {
            return 1.0f;
        }
        return r4.H(a3.e()).contains("text_size_scale_key") ? r4.H(a3.e()).getFloat("text_size_scale_key", 1.0f) : context.getSharedPreferences(a3.e(), 0).getFloat("text_size_scale_key", 1.0f);
    }

    public static int o(Context context) {
        float fN = n(context);
        if (fN == y(context)) {
            return 1;
        }
        x(context);
        if (fN == 1.0f) {
            return 2;
        }
        if (fN == w(context)) {
            return 3;
        }
        if (fN == z(context)) {
            return 4;
        }
        if (fN == s(context)) {
            return 5;
        }
        if (fN == t(context)) {
            return 6;
        }
        if (fN == u(context)) {
            return 7;
        }
        return fN == v(context) ? 8 : 2;
    }

    public static int p(Context context, int i16) {
        return (int) (f(context, i16) * q(context));
    }

    public static float q(Context context) {
        if (f272366b == 0.0f) {
            if (context == null) {
                f272366b = 1.0f;
            } else {
                f272366b = n(context);
            }
        }
        if (!f272367c) {
            f272368d = context.getSharedPreferences(a3.e(), 0).getBoolean("screenResolution_isModifyDensity", true);
            f272367c = true;
        }
        if (f272368d && (C(f272366b, 1.1f) || C(f272366b, 0.8f))) {
            f272366b = 1.0f;
        }
        return f272366b;
    }

    public static String r(Context context, int i16) {
        if (context != null) {
            return context.getResources().getString(i16);
        }
        m2.e("MicroMsg.ResourceHelper", "get string, resId %d, but context is null", Integer.valueOf(i16));
        return "";
    }

    public static float s(Context context) {
        return l(context) ? 1.125f : 1.375f;
    }

    public static float t(Context context) {
        return l(context) ? 1.4f : 1.625f;
    }

    public static float u(Context context) {
        return l(context) ? 1.55f : 1.875f;
    }

    public static float v(Context context) {
        return l(context) ? 1.65f : 2.025f;
    }

    public static float w(Context context) {
        return l(context) ? 1.1f : 1.11f;
    }

    public static float x(Context context) {
        l(context);
        return 1.0f;
    }

    public static float y(Context context) {
        return l(context) ? 0.8f : 0.875f;
    }

    public static float z(Context context) {
        return l(context) ? 1.12f : 1.25f;
    }
}
