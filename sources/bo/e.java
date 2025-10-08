package bo;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;
import rd5.t0;
import rg0.j1;
import xw.l;

/* loaded from: classes7.dex */
public abstract class e {
    public static final void a(String tag, Runnable runnable) {
        o.g(tag, "tag");
        o.g(runnable, "runnable");
        l lVar = (l) ((f) n0.c(f.class));
        if (lVar.aa()) {
            if (a3.q() && o.b(j1.e().a().getThread(), Thread.currentThread())) {
                lVar.da(tag, runnable);
                return;
            }
        }
        runnable.run();
    }

    public static final void b(String tag, Runnable runnable) {
        o.g(tag, "tag");
        o.g(runnable, "runnable");
        ((l) ((f) n0.c(f.class))).da(tag, runnable);
    }

    public static final void c(String tag, Runnable runnable, long j16) {
        o.g(tag, "tag");
        o.g(runnable, "runnable");
        l lVar = (l) ((f) n0.c(f.class));
        lVar.getClass();
        if (lVar.aa()) {
            ((t0) t0.f344539d).k(runnable, j16, tag);
        } else {
            j1.e().k(runnable, j16);
        }
    }
}
