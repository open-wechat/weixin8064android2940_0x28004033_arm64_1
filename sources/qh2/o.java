package qh2;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import java.util.HashMap;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import nt0.kc;
import wq4.xi1;
import wq4.y71;

/* loaded from: classes9.dex */
public final class o {

    /* renamed from: b */
    public static boolean f337060b;

    /* renamed from: c */
    public static int f337061c;

    /* renamed from: d */
    public static int f337062d;

    /* renamed from: f */
    public static int f337064f;

    /* renamed from: g */
    public static long f337065g;

    /* renamed from: i */
    public static long f337067i;

    /* renamed from: j */
    public static boolean f337068j;

    /* renamed from: a */
    public static final o f337059a = new o();

    /* renamed from: e */
    public static final HashMap f337063e = new HashMap();

    /* renamed from: h */
    public static final e f337066h = new e();

    /* renamed from: k */
    public static final oh5.g f337069k = oh5.h.a(m.f337055d);

    public final xi1 a(int i16, int i17, int i18, int i19, int i26, int i27, com.tencent.mm.protobuf.g gVar, y71 y71Var) {
        xi1 xi1Var = new xi1();
        xi1Var.set(0, Integer.valueOf(i16));
        xi1Var.set(2, Integer.valueOf(i17));
        xi1Var.set(1, Integer.valueOf(i18));
        xi1Var.set(4, Integer.valueOf(i26));
        xi1Var.set(5, Integer.valueOf(i19));
        xi1Var.set(6, Integer.valueOf(i27));
        xi1Var.set(8, gVar);
        xi1Var.set(9, y71Var);
        xi1Var.set(7, Long.valueOf(f337067i));
        m2.j("FinderLiveNewSquareStateReporter", "createEnterStateEvent: scene=" + xi1Var.getInteger(0) + ", enterType=" + i17 + ",  enter_reddot_type=" + xi1Var.getInteger(4) + ", enter_scene=" + xi1Var.getInteger(6) + ", loading_time_ms=" + xi1Var.getInteger(1) + ", from_click_loading_time_ms=" + xi1Var.getInteger(5) + ", last_buffer=" + xi1Var.getByteString(8) + " event_time=" + xi1Var.getLong(7), null);
        return xi1Var;
    }

    public final boolean b(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        int i16 = iArr[1];
        Point pointB = nk.b(a3.f181960a);
        int i17 = pointB.x;
        int i18 = pointB.y;
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = z.f182616a;
        if (!z16) {
            if (i18 >= i17) {
                i17 = i18;
            }
            i18 = i17;
        }
        return i16 < i18 && !rect.isEmpty();
    }

    public final void c(b ilogType, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(ilogType, "ilogType");
        kotlinx.coroutines.l.d((x0) ((oh5.n) f337069k).getValue(), p1.f293216c, null, new n(ilogType, i16, z16, null), 2, null);
    }

    public final void d(int i16, boolean z16) {
        m2.j("FinderLiveNewSquareStateReporter", "tickLoading loadingType: " + i16 + " loadingShown: " + z16, null);
        f337063e.put(Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis()));
        if (z16) {
            f337062d = i16;
            f337061c++;
        }
    }

    public final void e(int i16, long j16, boolean z16) {
        m2.j("FinderLiveNewSquareStateReporter", "tickLoadingCostTime loadingType: " + i16 + " costTime: " + j16 + " loadingShown: " + z16, null);
        f337063e.remove(Integer.valueOf(i16));
        if (z16) {
            f337065g = kc.c();
            f337064f = (int) j16;
        }
    }
}
