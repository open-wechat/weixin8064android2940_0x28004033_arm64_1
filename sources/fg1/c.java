package fg1;

import android.content.Context;
import android.os.Looper;
import android.os.PowerManager;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;

/* loaded from: classes14.dex */
public class c extends zf1.f {

    /* renamed from: q, reason: collision with root package name */
    public static c f228949q;

    /* renamed from: k, reason: collision with root package name */
    public d f228950k;

    /* renamed from: l, reason: collision with root package name */
    public c0 f228951l;

    /* renamed from: m, reason: collision with root package name */
    public t f228952m;

    /* renamed from: n, reason: collision with root package name */
    public rg1.j f228953n;

    /* renamed from: o, reason: collision with root package name */
    public ag1.g f228954o;

    /* renamed from: p, reason: collision with root package name */
    public PowerManager.WakeLock f228955p = null;

    public static synchronized c i() {
        if (f228949q == null) {
            c cVar = new c();
            f228949q = cVar;
            zf1.a.a(cVar);
        }
        return f228949q;
    }

    public static boolean n(Context context, int i16) {
        if (!o().f228979h || !o().j()) {
            return false;
        }
        r1 r1Var = new r1(context);
        r1Var.t(context.getString(i16));
        r1Var.m(R.string.f46425vi);
        r1Var.o();
        return true;
    }

    public static d o() {
        return i().j();
    }

    public static void p(int i16) {
        i().e().f444539a = i16;
        boolean z16 = x8.f182599a;
        i().l().g(i16);
    }

    @Override // zf1.a
    public synchronized void b() {
        f228949q = null;
    }

    @Override // zf1.f
    public void c(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return;
        }
        ((Boolean) objArr[0]).booleanValue();
        d dVarJ = i().j();
        dVarJ.getClass();
        new q3(Looper.getMainLooper()).postDelayed(new i(dVarJ), 100L);
    }

    @Override // zf1.f
    public void f() {
        m2.j("MicroMsg.BackupPcModel", "startWakeLock", null);
        x3.h(new a(this));
    }

    @Override // zf1.f
    public void g() {
        m2.j("MicroMsg.BackupPcModel", "stopWakeLock", null);
        x3.h(new b(this));
    }

    public ag1.g h() {
        if (this.f228954o == null) {
            this.f228954o = new ag1.g();
        }
        return this.f228954o;
    }

    public d j() {
        if (this.f228950k == null) {
            this.f228950k = new d();
        }
        return this.f228950k;
    }

    public t k() {
        if (this.f228952m == null) {
            this.f228952m = new t();
        }
        return this.f228952m;
    }

    public c0 l() {
        if (this.f228951l == null) {
            this.f228951l = new c0();
        }
        return this.f228951l;
    }

    public rg1.j m() {
        if (this.f228953n == null) {
            rg1.j jVar = new rg1.j();
            this.f228953n = jVar;
            jVar.f345623m = rg1.a.f345610e;
        }
        return this.f228953n;
    }
}
