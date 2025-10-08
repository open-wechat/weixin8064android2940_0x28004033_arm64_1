package sg1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.LinkedBlockingQueue;
import kotlinx.coroutines.e2;
import kotlinx.coroutines.f2;

/* loaded from: classes15.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f355808a = new c0();

    /* renamed from: b, reason: collision with root package name */
    public static b0 f355809b;

    public final synchronized void a() {
        String str = "[initialize] scope = " + f355809b;
        int i16 = uk.b.f373543a;
        m2.j("MM.Mig.MigrationCoroutineScope", str, null);
        if (f355809b == null) {
            f355809b = new b0(new f2(((rd5.t0) rd5.t0.f344539d).n("MigrationCoroutinePool", 4, 4, new LinkedBlockingQueue(128))), null, "MM.Mig.MigrationCoroutineScope", 2, null);
        }
    }

    public final synchronized void b() {
        String str = "[unInitialize] scope = " + f355809b;
        int i16 = uk.b.f373543a;
        m2.j("MM.Mig.MigrationCoroutineScope", str, null);
        b0 b0Var = f355809b;
        if (b0Var != null) {
            kotlinx.coroutines.y0.c(b0Var, null);
            kotlinx.coroutines.o0 o0Var = b0Var.f355802d;
            if (o0Var instanceof e2) {
                ((e2) o0Var).close();
            }
        }
        f355809b = null;
    }
}
