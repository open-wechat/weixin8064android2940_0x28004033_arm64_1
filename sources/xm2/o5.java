package xm2;

import android.view.Surface;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes14.dex */
public final class o5 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f425098a;

    /* renamed from: b, reason: collision with root package name */
    public r5 f425099b;

    /* renamed from: c, reason: collision with root package name */
    public long f425100c;

    /* renamed from: d, reason: collision with root package name */
    public q5 f425101d;

    /* renamed from: e, reason: collision with root package name */
    public long f425102e;

    /* renamed from: g, reason: collision with root package name */
    public Surface f425104g;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicReference f425103f = new AtomicReference();

    /* renamed from: h, reason: collision with root package name */
    public final di5.a f425105h = new k5(this);

    public final void a() {
        synchronized (s5.f425165g) {
            s5 s5Var = s5.f425166h;
            if (s5Var == null) {
                return;
            }
            int i16 = s5.f425167i - 1;
            s5.f425167i = i16;
            boolean z16 = i16 == 0;
            if (z16) {
                s5.f425166h = null;
            }
            s5Var.f425169b.post(new m5(this, s5Var, z16));
        }
    }
}
