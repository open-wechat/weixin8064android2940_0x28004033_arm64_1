package pg1;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import rg0.j1;

/* loaded from: classes7.dex */
public class k extends zf1.a {

    /* renamed from: e, reason: collision with root package name */
    public static k f327002e;

    /* renamed from: f, reason: collision with root package name */
    public static int f327003f;

    /* renamed from: b, reason: collision with root package name */
    public n f327004b;

    /* renamed from: c, reason: collision with root package name */
    public d f327005c;

    /* renamed from: d, reason: collision with root package name */
    public n f327006d;

    public static void d() {
        w6.h(j1.u().f() + ".tem");
        w6.h(j1.u().f() + ".ini.tem");
        w6.h(j1.u().g() + ".tem");
        w6.h(j1.u().g() + ".ini.tem");
    }

    public static k g() {
        if (f327002e == null) {
            k kVar = new k();
            f327002e = kVar;
            zf1.a.a(kVar);
        }
        return f327002e;
    }

    @Override // zf1.a
    public void b() {
        f327002e = null;
    }

    public void c(Runnable runnable, int i16) {
        if (i16 >= 0 && f327003f != 0) {
            new q3(Looper.getMainLooper()).postDelayed(new i(this, runnable, i16), 500L);
            return;
        }
        if (i16 < 0) {
            m2.e("MicroMsg.BakOldTempDbModel", "closeTempDB no left tryCount!!", null);
        }
        m2.j("MicroMsg.BakOldTempDbModel", "closeDB before", null);
        if (this.f327006d == null) {
            this.f327006d = new n();
        }
        this.f327006d.a();
        m2.j("MicroMsg.BakOldTempDbModel", "closeDB after", null);
        if (runnable != null) {
            runnable.run();
        }
    }

    public void e(j jVar, boolean z16, int i16) {
        boolean z17 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.BakOldTempDbModel", "initTempDB needSyncPauser:%b %s", Boolean.valueOf(z16), new c4());
        x3.i(new f(this, jCurrentTimeMillis, jVar, i16), 1000L);
    }

    public d f() {
        if (this.f327005c == null) {
            this.f327005c = new d();
        }
        return this.f327005c;
    }

    public n h() {
        if (this.f327004b == null) {
            this.f327004b = new n();
        }
        return this.f327004b;
    }
}
