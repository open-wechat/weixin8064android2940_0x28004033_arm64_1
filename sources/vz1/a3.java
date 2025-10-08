package vz1;

import android.os.SystemClock;
import com.tencent.mm.app.f7;
import com.tencent.mm.sdk.platformtools.SensorController;
import com.tencent.mm.sdk.platformtools.s7;
import com.tencent.mm.sdk.platformtools.u7;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public class a3 implements com.tencent.mm.modelbase.x0, com.tencent.mm.modelbase.y0, s7 {

    /* renamed from: p, reason: collision with root package name */
    public static SensorController f387284p;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.c1 f387285d;

    /* renamed from: e, reason: collision with root package name */
    public String f387286e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f387287f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f387288g;

    /* renamed from: i, reason: collision with root package name */
    public final u7 f387290i;

    /* renamed from: n, reason: collision with root package name */
    public int f387292n;

    /* renamed from: h, reason: collision with root package name */
    public boolean f387289h = false;

    /* renamed from: m, reason: collision with root package name */
    public long f387291m = -1;

    /* renamed from: o, reason: collision with root package name */
    public final List f387293o = new LinkedList();

    public a3() {
        this.f387287f = true;
        ((f7) ((com.tencent.mm.modelbase.d1) bv4.n0.c(com.tencent.mm.modelbase.d1.class))).getClass();
        vk.j jVar = new vk.j(com.tencent.mm.sdk.platformtools.a3.f181960a, 0);
        this.f387285d = jVar;
        Boolean bool = (Boolean) rg0.j1.u().d().l(26, Boolean.FALSE);
        this.f387288g = bool.booleanValue();
        boolean zBooleanValue = true ^ bool.booleanValue();
        this.f387287f = zBooleanValue;
        jVar.f383675p = this;
        jVar.f383674o = this;
        jVar.e(zBooleanValue);
        if (f387284p == null) {
            f387284p = new SensorController(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
        if (this.f387290i == null) {
            this.f387290i = new u7(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
    }

    @Override // com.tencent.mm.modelbase.y0
    public void a() {
        f();
        Iterator it = this.f387293o.iterator();
        while (it.hasNext()) {
            ((zz.a0) it.next()).onFinish();
        }
    }

    public boolean b() {
        com.tencent.mm.modelbase.c1 c1Var = this.f387285d;
        if (c1Var != null) {
            return ((vk.j) c1Var).b();
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavVoiceLogic", "check is play, but player is null", null);
        return false;
    }

    public void c() {
        com.tencent.mm.modelbase.c1 c1Var = this.f387285d;
        if (c1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavVoiceLogic", "do pause, but player is null", null);
            return;
        }
        if (((vk.j) c1Var).b()) {
            d();
        }
        Iterator it = this.f387293o.iterator();
        while (it.hasNext()) {
            ((zz.a0) it.next()).onPause();
        }
    }

    public boolean d() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavVoiceLogic", "pause play", null);
        com.tencent.mm.sdk.platformtools.f3.b("keep_app_silent");
        com.tencent.mm.modelbase.c1 c1Var = this.f387285d;
        if (c1Var != null) {
            return ((vk.j) c1Var).c(true);
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavVoiceLogic", "pause play error, player is null", null);
        return false;
    }

    public boolean e(String str, int i16) {
        com.tencent.mm.modelbase.c1 c1Var = this.f387285d;
        if (c1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavVoiceLogic", "start play error, path %s, voiceType %d, player is null", str, Integer.valueOf(i16));
            return false;
        }
        ((vk.j) c1Var).g(false);
        Iterator it = this.f387293o.iterator();
        while (it.hasNext()) {
            ((zz.a0) it.next()).a(str, 0);
        }
        SensorController sensorController = f387284p;
        if (sensorController != null && !sensorController.f181941h) {
            sensorController.b(this);
            if (this.f387290i.a(new z2(this))) {
                this.f387291m = 0L;
            } else {
                this.f387291m = -1L;
            }
        }
        this.f387286e = str;
        this.f387292n = i16;
        if (!x8.K0(str)) {
            if (((vk.j) c1Var).f(str, this.f387287f, true, i16)) {
                com.tencent.mm.sdk.platformtools.f3.a("keep_app_silent");
                return true;
            }
        }
        return false;
    }

    public void f() {
        com.tencent.mm.sdk.platformtools.f3.b("keep_app_silent");
        com.tencent.mm.modelbase.c1 c1Var = this.f387285d;
        if (c1Var != null) {
            ((vk.j) c1Var).g(false);
        }
        SensorController sensorController = f387284p;
        if (sensorController != null) {
            sensorController.a();
        }
        u7 u7Var = this.f387290i;
        if (u7Var != null) {
            u7Var.b();
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.s7
    public void l1(boolean z16) {
        if (x8.K0(this.f387286e)) {
            return;
        }
        if (this.f387289h) {
            this.f387289h = !z16;
            return;
        }
        if (!z16) {
            long j16 = this.f387291m;
            if (j16 != -1 && SystemClock.elapsedRealtime() - j16 > 400) {
                this.f387289h = true;
                return;
            }
        }
        this.f387289h = false;
        com.tencent.mm.modelbase.c1 c1Var = this.f387285d;
        if (c1Var != null) {
            c1Var.getClass();
        }
        jt.u0 u0VarAa = ((ht.a) ((jt.o0) bv4.n0.c(jt.o0.class))).aa();
        if (this.f387288g) {
            if (c1Var != null) {
                ((vk.j) c1Var).e(false);
            }
            u0VarAa.a(false);
            this.f387287f = false;
            return;
        }
        if (c1Var != null && !((vk.j) c1Var).b()) {
            ((vk.j) c1Var).e(true);
            this.f387287f = true;
        } else {
            if (((mf1.h) u0VarAa).i()) {
                return;
            }
            if (c1Var != null) {
                ((vk.j) c1Var).e(z16);
            }
            this.f387287f = z16;
            if (z16) {
                return;
            }
            e(this.f387286e, this.f387292n);
        }
    }

    @Override // com.tencent.mm.modelbase.x0
    public void onCompletion() {
        f();
        Iterator it = this.f387293o.iterator();
        while (it.hasNext()) {
            ((zz.a0) it.next()).onFinish();
        }
    }
}
