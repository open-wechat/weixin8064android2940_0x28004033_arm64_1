package nh;

import android.os.Handler;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class p0 {

    /* renamed from: a, reason: collision with root package name */
    public static final List f311294a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public static final List f311295b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public static final Runnable f311296c = m0.f311285d;

    public static void a(boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        m2.j("Matrix.battery.ThreadWatch", "removeCallStackSampling", null);
        Handler handlerA = k0.a();
        if (handlerA != null) {
            handlerA.removeCallbacks(f311296c);
        }
        List list = f311295b;
        synchronized (list) {
            ph5.h0.A(list, new o0(z16));
        }
    }
}
