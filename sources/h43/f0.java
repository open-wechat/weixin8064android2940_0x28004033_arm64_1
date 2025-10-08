package h43;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.q7;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import rd5.t0;
import rg0.j1;

/* loaded from: classes7.dex */
public final class f0 {

    /* renamed from: a */
    public static final int f259004a = j1.b().h();

    /* renamed from: b */
    public static volatile Future f259005b;

    public static final String a() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(b() ? q7.b("MassSendImg") : q7.b("image"));
        sb6.append('/');
        return sb6.toString();
    }

    public static final boolean b() {
        return r4.G().getBoolean("masssend_image_migration_enabled_" + f259004a, false);
    }

    public static final void c(boolean z16) throws ExecutionException, InterruptedException {
        if (r4.G().getBoolean("masssend_image_migration_done_" + f259004a, false) || !b()) {
            return;
        }
        Future futureA = f259005b;
        if (futureA == null) {
            futureA = ((t0) t0.f344539d).a(e0.f259002d);
            f259005b = futureA;
        }
        if (z16) {
            futureA.get();
        }
    }
}
