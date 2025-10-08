package ei3;

import android.graphics.Point;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;

/* loaded from: classes13.dex */
public final class o {

    /* renamed from: a */
    public static final o f221648a = new o();

    /* renamed from: b */
    public static int f221649b;

    /* renamed from: c */
    public static int f221650c;

    /* renamed from: d */
    public static int f221651d;

    public final int a() {
        if (f221649b <= 0) {
            c();
        }
        return f221649b;
    }

    public final Point b(int i16, int i17) {
        int iA = a();
        Point point = new Point(i16, i17);
        if (i16 > i17) {
            if (i17 > iA) {
                point.y = iA;
                point.x = (int) (i16 * (iA / i17));
            }
        } else if (i16 > iA) {
            point.x = iA;
            point.y = (int) ((i17 * iA) / i16);
        }
        return point;
    }

    public final synchronized Point c() {
        if (f221650c <= 0 || f221651d <= 0) {
            int iA = mu0.r.Ka().hb().f66753d;
            Point pointH = oj.h(a3.f181960a);
            int iA2 = (pointH.y * iA) / pointH.x;
            if (iA2 % 16 != 0) {
                iA2 = s63.d.a(iA2);
            }
            if (iA % 16 != 0) {
                iA = s63.d.a(iA);
            }
            f221650c = iA;
            f221651d = iA2;
            f221649b = iA;
        }
        return new Point(f221650c, f221651d);
    }
}
