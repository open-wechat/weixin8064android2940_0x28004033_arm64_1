package hr4;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes11.dex */
public abstract class b0 implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f264569d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f264570e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicReference f264571f;

    /* renamed from: g, reason: collision with root package name */
    public final SparseArray f264572g;

    /* renamed from: h, reason: collision with root package name */
    public final b0 f264573h;

    /* renamed from: i, reason: collision with root package name */
    public Handler f264574i;

    /* renamed from: m, reason: collision with root package name */
    public long f264575m;

    /* renamed from: n, reason: collision with root package name */
    public final String f264576n;

    /* renamed from: o, reason: collision with root package name */
    public j f264577o;

    /* renamed from: p, reason: collision with root package name */
    public j f264578p;

    /* renamed from: q, reason: collision with root package name */
    public a0 f264579q;

    public b0(Context context) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        this.f264569d = context;
        this.f264570e = new Handler(Looper.getMainLooper());
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException | RuntimeException e16) {
            q0.a("MicroMsg.recovery.utils", "get version name fail", e16);
        }
        String str = packageInfo != null ? packageInfo.versionName : null;
        this.f264576n = str;
        this.f264579q = null;
        e eVar = new e();
        eVar.f264558a = null;
        this.f264571f = new AtomicReference(eVar);
        SparseArray sparseArray = new SparseArray(2);
        this.f264572g = sparseArray;
        sparseArray.put(1, new ArrayList());
        sparseArray.put(2, new ArrayList());
        Context context2 = this.f264569d;
        v vVar = new v(context2, "recovery_crash_count");
        vVar.a();
        k kVar = new k(vVar);
        j jVar = new j(kVar, new v(context2, "recovery_crash"));
        kVar.f264602a = Math.max(vVar.getInt("crash_count", 0), 0);
        this.f264578p = jVar;
    }

    public void a() {
        b();
        Context context = this.f264569d;
        j jVarB = j.b(context);
        jVarB.d();
        jVarB.e();
        j jVarC = j.c(context);
        jVarC.d();
        jVarC.e();
    }

    public void b() {
        this.f264577o.d();
    }

    public void c() {
        a0 a0Var = this.f264579q;
        Context context = this.f264569d;
        if (a0Var == null) {
            this.f264579q = new a0(context);
            ((a) ((h) this.f264571f.get())).f264558a = this.f264579q;
        }
        if (this.f264578p == null) {
            v vVar = new v(context, "recovery_crash_count");
            vVar.a();
            k kVar = new k(vVar);
            j jVar = new j(kVar, new v(context, "recovery_crash"));
            kVar.f264602a = Math.max(vVar.getInt("crash_count", 0), 0);
            this.f264578p = jVar;
        }
        this.f264578p.a();
        if (this.f264577o == null) {
            j jVar2 = this.f264578p;
            long j16 = jVar2.f264593a;
            String str = jVar2.f264594b;
            k kVar2 = jVar2.f264596d;
            this.f264577o = new j(j16, str, new k(kVar2.f264602a, kVar2.f264603b), jVar2.f264595c);
        }
    }

    public int d() {
        return this.f264578p.f264596d.f264602a;
    }

    public void e() {
        j jVar = this.f264577o;
        jVar.f264596d.f264602a++;
        jVar.f264594b = this.f264576n;
        jVar.f264593a = this.f264575m;
    }

    public boolean f() {
        o0.a(4, "MicroMsg.recovery.trigger", "onLaunchRecovery");
        try {
            ((h) this.f264571f.get()).a(this.f264569d, this.f264577o);
            return true;
        } catch (Throwable th6) {
            q0.a("MicroMsg.recovery.trigger", "on launch recovery action error, mission aborted", th6);
            return false;
        }
    }

    public void g(int i16) {
        o0.a(4, "MicroMsg.recovery.trigger", "recovery event, level = " + i16);
        Iterator it = ((List) this.f264572g.get(i16)).iterator();
        while (it.hasNext()) {
            try {
                ((l) it.next()).a(this.f264569d, this.f264577o, i16);
            } catch (Throwable th6) {
                q0.a("MicroMsg.recovery.trigger", "recovery event error", th6);
            }
        }
    }

    public void h() {
        o0.a(4, "MicroMsg.recovery.trigger", "#onTerminate");
        try {
            ((h) this.f264571f.get()).b(this.f264569d, this.f264577o);
        } catch (Throwable unused) {
        }
    }

    public void i(boolean z16) {
        if (z16) {
            this.f264577o.e();
            return;
        }
        j jVar = this.f264577o;
        k kVar = jVar.f264596d;
        kVar.f264603b.putInt("crash_count", kVar.f264602a).b();
        jVar.f264595c.putString("crash_version", jVar.f264594b).putLong("crash_time", jVar.f264593a).b();
    }

    public b0(b0 b0Var) {
        this.f264573h = b0Var;
        this.f264569d = b0Var.f264569d;
        this.f264570e = b0Var.f264570e;
        this.f264574i = b0Var.f264574i;
        this.f264576n = b0Var.f264576n;
        this.f264578p = b0Var.f264578p;
        this.f264579q = b0Var.f264579q;
        this.f264571f = b0Var.f264571f;
        this.f264572g = b0Var.f264572g;
    }
}
