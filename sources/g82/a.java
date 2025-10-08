package g82;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.thumbplayer.core.common.TPPixelFormat;
import eo.h;
import kotlin.jvm.internal.o;
import y72.n;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a */
    public static final a f236748a = new a();

    /* renamed from: b */
    public static final int f236749b = nk.b(a3.f181960a).x;

    /* renamed from: c */
    public static final int f236750c = nk.b(a3.f181960a).y;

    /* renamed from: d */
    public static final int f236751d = TPPixelFormat.TP_PIX_FMT_MEDIACODEC;

    /* renamed from: e */
    public static final int f236752e = 212;

    public static Rect c(a aVar, n params, Point point, int i16, Object obj) {
        int iD;
        int i17;
        int i18;
        if ((i16 & 2) != 0) {
            point = null;
        }
        aVar.getClass();
        o.g(params, "params");
        int i19 = point != null ? point.x : f236749b;
        int i26 = point != null ? point.y : f236750c;
        float f16 = params.f432760g;
        if (aVar.g(params)) {
            iD = aVar.d(params.f432758e, params.f432759f);
            i17 = 0;
            i18 = (int) (i19 / f16);
        } else {
            float f17 = aVar.f(params, point);
            int i27 = (int) (params.f432758e * f17);
            i18 = (int) (f17 * params.f432759f);
            iD = (i26 - i18) / 2;
            i17 = (i19 - i27) / 2;
            i19 = i27;
        }
        return new Rect(i17, iD, i19 + i17, i18 + iD);
    }

    public WindowManager.LayoutParams a() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        if (h.c(26)) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = 2002;
        }
        layoutParams.format = 1;
        layoutParams.packageName = a3.f181960a.getPackageName();
        layoutParams.flags = 197416;
        layoutParams.gravity = 8388659;
        layoutParams.width = -1;
        layoutParams.height = -1;
        return layoutParams;
    }

    public final Rect b(int i16, int i17) {
        int iD;
        int i18;
        float f16 = i16;
        float f17 = i17;
        float f18 = (f16 * 1.0f) / f17;
        int i19 = 0;
        boolean z16 = f18 >= 1.0f;
        int i26 = f236749b;
        if (z16) {
            i18 = (int) (i26 / f18);
            iD = d(i16, i17);
        } else {
            int i27 = f236750c;
            float f19 = i27 / f17;
            float f26 = i26 / f16;
            if (f26 >= f19) {
                f19 = f26;
            }
            int i28 = (int) (f16 * f19);
            int i29 = (int) (f19 * f17);
            i19 = (i26 - i28) / 2;
            iD = (i27 - i29) / 2;
            i26 = i28;
            i18 = i29;
        }
        return new Rect(i19, iD, i26 + i19, i18 + iD);
    }

    public final int d(int i16, int i17) {
        return ((float) i16) / ((float) i17) >= 1.7777778f ? lk.a(a3.f181960a, f236752e) : lk.a(a3.f181960a, f236751d);
    }

    public void e(View targetView, int[] pos) {
        o.g(targetView, "targetView");
        o.g(pos, "pos");
        int[] iArr = new int[2];
        targetView.getLocationOnScreen(iArr);
        pos[1] = iArr[1];
        pos[0] = iArr[0];
    }

    public final float f(n params, Point point) {
        o.g(params, "params");
        int i16 = point != null ? point.x : f236749b;
        float f16 = (point != null ? point.y : f236750c) / params.f432759f;
        float f17 = i16 / params.f432758e;
        return f17 < f16 ? f16 : f17;
    }

    public final boolean g(n params) {
        o.g(params, "params");
        return params.f432760g >= 1.0f;
    }
}
