package gt2;

import android.os.Build;
import java.util.List;

/* loaded from: classes10.dex */
public final class k {

    /* renamed from: g, reason: collision with root package name */
    public static final List f255792g;

    /* renamed from: h, reason: collision with root package name */
    public static final List f255793h;

    /* renamed from: i, reason: collision with root package name */
    public static final List f255794i;

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f255795a = oh5.h.a(f.f255781d);

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f255796b = oh5.h.a(new j(this));

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f255797c = oh5.h.a(new h(this));

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f255798d = oh5.h.a(new i(this));

    /* renamed from: e, reason: collision with root package name */
    public final long f255799e = 10000;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f255800f = oh5.h.a(g.f255783d);

    static {
        List listI = ph5.c0.i("camera", "screenshots", "download");
        f255792g = listI;
        f255793h = listI;
        f255794i = ph5.b0.c("camera");
    }

    public static final String a(k kVar) {
        kVar.getClass();
        StringBuilder sb6 = new StringBuilder("date_modified<=2147483647 AND date_modified>0");
        if (Build.VERSION.SDK_INT >= 30) {
            sb6.append(" AND is_pending<>1");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return " AND ".concat(string);
    }

    public final List b(Integer num) {
        return (num != null && num.intValue() == 1) ? f255793h : (num != null && num.intValue() == 2) ? f255794i : f255792g;
    }
}
