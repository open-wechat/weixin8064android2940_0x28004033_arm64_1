package ad1;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.utils.y0;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public enum a implements g, y0 {
    INST;


    /* renamed from: g */
    public static final e f2510g = new e();

    /* renamed from: e */
    public final AtomicBoolean f2513e = new AtomicBoolean(false);

    /* renamed from: d */
    public final g f2512d = new d();

    a() {
    }

    public void a(Context context) {
        if (this.f2513e.getAndSet(true)) {
            return;
        }
        d dVar = (d) this.f2512d;
        synchronized (dVar) {
            dVar.f2518g = null;
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            dVar.f2515d = context;
        }
    }

    public void h() {
        try {
            d dVar = (d) this.f2512d;
            synchronized (dVar) {
                Context context = dVar.f2515d;
                if (context != null) {
                    c cVar = dVar.f2520i;
                    if (cVar != null) {
                        try {
                            context.unregisterReceiver(cVar);
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                    dVar.f2515d = null;
                }
            }
        } finally {
            this.f2513e.set(false);
        }
    }
}
