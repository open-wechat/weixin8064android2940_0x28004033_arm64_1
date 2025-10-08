package p33;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import b43.x0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;
import fi5.d;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f324095a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final g f324096b = h.a(a.f324094d);

    public final float a() {
        return ((Number) ((n) f324096b).getValue()).floatValue();
    }

    public final HashMap b(Activity activity) {
        if (activity == null) {
            return new HashMap();
        }
        x0 x0Var = x0.f11923a;
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        Point pointA = x0Var.a(context);
        int i16 = pointA.x;
        int i17 = pointA.y;
        HashMap map = new HashMap();
        Rect rectM = oj.m(activity);
        o.f(rectM, "getSafeAreaInsets(...)");
        int iB = d.b(rectM.left / a());
        int iB2 = d.b(rectM.top / a());
        int i18 = rectM.right;
        if (i18 <= i16) {
            i16 = i18;
        }
        int iB3 = d.b(i16 / a());
        int i19 = rectM.bottom;
        if (i19 <= i17) {
            i17 = i19;
        }
        int iB4 = d.b(i17 / a());
        map.put("left", Integer.valueOf(iB));
        map.put("top", Integer.valueOf(iB2));
        map.put("right", Integer.valueOf(iB3));
        map.put("bottom", Integer.valueOf(iB4));
        map.put("width", Integer.valueOf(iB3 - iB));
        map.put("height", Integer.valueOf(iB4 - iB2));
        return map;
    }
}
