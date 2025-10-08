package com.tencent.mm.legacy.app;

import android.app.Activity;
import android.app.Application;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static String f64494a;

    /* renamed from: b, reason: collision with root package name */
    public static r4 f64495b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f64496c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f64497d;

    /* renamed from: e, reason: collision with root package name */
    public static String f64498e;

    /* renamed from: f, reason: collision with root package name */
    public static final List f64499f;

    /* renamed from: g, reason: collision with root package name */
    public static final Application.ActivityLifecycleCallbacks f64500g;

    static {
        ArrayList arrayList = new ArrayList(8);
        f64499f = arrayList;
        arrayList.add(new a());
        arrayList.add(new b());
        arrayList.add(new c());
        f64500g = new d();
    }

    public static String a(Activity activity) {
        if (activity == null) {
            return "<null>";
        }
        return activity.getClass().getName().substring(a3.f181961b.length()) + "@" + activity.hashCode();
    }

    public static r4 b() {
        if (f64495b == null) {
            f64495b = r4.M(f64494a);
        }
        return f64495b;
    }

    public static synchronized boolean c() {
        if (b().getInt("kLastCallOnStartClientVersion", 0) != com.tencent.mm.sdk.platformtools.z.f182623h) {
            return true;
        }
        return b().getInt("kLastCallOnStopClientVersion", 0) == com.tencent.mm.sdk.platformtools.z.f182623h;
    }
}
