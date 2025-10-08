package qd5;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import com.tencent.mapsdk.internal.rv;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes15.dex */
public class m0 extends f {

    /* renamed from: g, reason: collision with root package name */
    public static final String f335760g;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f335761c;

    /* renamed from: d, reason: collision with root package name */
    public String f335762d;

    /* renamed from: e, reason: collision with root package name */
    public final String f335763e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f335764f;

    static {
        gd5.l.a(dd5.a.b().getBytes(Charset.forName(rv.f32703b)));
        f335760g = "soter_triggered_oom_count" + gd5.l.a(dd5.a.b().getBytes(Charset.forName(rv.f32703b)));
    }

    public m0(Context context, h hVar) {
        boolean z16 = false;
        this.f335761c = false;
        this.f335762d = "";
        this.f335763e = "";
        k0 k0Var = new k0(this);
        gd5.d dVar = hVar.f335728c;
        if (dVar != null) {
            gd5.h.f237612a = dVar;
        }
        gd5.e eVar = hVar.f335729d;
        if (eVar != null) {
            gd5.i.f237613a = eVar;
        }
        md5.d dVarB = md5.d.b();
        SharedPreferences sharedPreferences = context.getSharedPreferences("soter_status", 0);
        dVarB.getClass();
        synchronized (md5.d.class) {
            dVarB.f304370d = sharedPreferences;
        }
        gd5.o.f237619a = k0Var;
        if (dd5.a.f210295c == null) {
            gd5.h.c("Soter.SoterCore", "soter: SoterCore IMPL is null then call getProviderSoterCore to init", new Object[0]);
            hd5.b bVarF = dd5.a.f();
            dd5.a.f210295c = bVarF;
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(bVarF == null);
            gd5.h.c("Soter.SoterCore", "soter: SoterCore IMPL is null[%b], after call getProviderSoterCore to init", objArr);
        }
        synchronized (dd5.a.class) {
            if (dd5.a.f210295c == null) {
                gd5.h.c("Soter.SoterCore", "soter: SoterCore IMPL is null then call tryToInitSoterTreble to init", new Object[0]);
                if (hd5.j.f260717n) {
                    gd5.h.c("Soter.SoterCore", "soter: treble is initializing", new Object[0]);
                } else {
                    hd5.j jVar = new hd5.j();
                    dd5.a.f210295c = jVar;
                    jVar.f260728h = dd5.a.f210294b;
                    if (!dd5.a.f210295c.j(context)) {
                        dd5.a.f210295c = null;
                        gd5.h.c("Soter.SoterCore", "soter: SoterCore IMPL is null after call tryToInitSoterTreble to init", new Object[0]);
                    }
                }
            }
        }
        hd5.c.v();
        if (dd5.a.l() && (dd5.a.n(context) || dd5.a.m(context, 2))) {
            z16 = true;
        }
        this.f335761c = z16;
        this.f335764f = hVar.f335727b;
        this.f335762d = hVar.f335726a;
        this.f335763e = hVar.f335730e;
    }

    @Override // qd5.f
    public void c() {
        if (this.f335761c) {
            md5.d dVarB = md5.d.b();
            dVarB.getClass();
            synchronized (md5.d.class) {
                dVarB.f304368b = true;
            }
            md5.d dVarB2 = md5.d.b();
            dVarB2.getClass();
            synchronized (md5.d.class) {
                dVarB2.f304367a = true;
            }
            b(new ld5.d(0));
            return;
        }
        gd5.h.f("Soter.TaskInit", "soter: TaskInit check isNativeSupport[" + this.f335761c + "]", new Object[0]);
        b(new ld5.d(2));
        synchronized (md5.d.class) {
            md5.d dVarB3 = md5.d.b();
            dVarB3.getClass();
            synchronized (md5.d.class) {
                dVarB3.f304368b = false;
            }
        }
        md5.d dVarB4 = md5.d.b();
        dVarB4.getClass();
        synchronized (md5.d.class) {
            dVarB4.f304367a = true;
        }
    }

    @Override // qd5.f
    public boolean d() {
        return true;
    }

    @Override // qd5.f
    public void e(ld5.e eVar) {
    }

    @Override // qd5.f
    public void f() {
    }

    @Override // qd5.f
    public boolean g() throws NoSuchAlgorithmException {
        if (md5.d.b().e()) {
            gd5.h.b("Soter.TaskInit", "soter: duplicate initialize soter", new Object[0]);
            b(new ld5.d(1028, "soter already have initialized"));
            return true;
        }
        int[] iArr = this.f335764f;
        if (iArr == null || iArr.length <= 0) {
            gd5.h.b("Soter.TaskInit", "soter: the salt string used to distinguish is longer than 24", new Object[0]);
            b(new ld5.d(1024, "no business scene provided"));
            return true;
        }
        String str = this.f335762d;
        if (str == null) {
            str = "";
        }
        if (str.length() > 16) {
            gd5.h.f("Soter.TaskInit", "soter: the salt string used to distinguish is longer than 24. soter will try to make it compat", new Object[0]);
            String strA = gd5.l.a(this.f335762d.getBytes(Charset.forName(rv.f32703b)));
            String strSubstring = (gd5.l.b(strA) || strA.length() < 16) ? null : strA.substring(0, 16);
            if (gd5.l.b(strSubstring)) {
                gd5.h.f("Soter.TaskInit", "soter: saltlen compat failed!!", new Object[0]);
                b(new ld5.d(1025, "the account salt length is too long"));
                return true;
            }
            this.f335762d = strSubstring;
        }
        String str2 = this.f335763e;
        if (!gd5.l.b(str2) && str2.length() > 24) {
            gd5.h.b("Soter.TaskInit", "soter: the passed ask name is too long (larger than 24).", new Object[0]);
            b(new ld5.d(1026, "the passed ask name is too long (larger than 24)"));
            return true;
        }
        gd5.h.f("Soter.TaskInit", "soter: it is strongly recommended to check device support from server, so you'd better provider a net wrapper to check it", new Object[0]);
        if (!gd5.l.b(str2)) {
            gd5.h.c("Soter.TaskInit", "soter: provided valid ASK name", new Object[0]);
            gd5.j.a().f237615a = str2;
        }
        n.a().c(new l0(this));
        return false;
    }

    public void h(String str, int[] iArr) {
        for (int i16 : iArr) {
            Object[] objArr = new Object[4];
            objArr[0] = "Wechat";
            objArr[1] = Integer.valueOf(Process.myUid());
            objArr[2] = str == null ? "" : str;
            objArr[3] = Integer.valueOf(i16);
            md5.d.b().a().put(i16, String.format("%suid%d_%s_scene%d", objArr));
        }
    }
}
