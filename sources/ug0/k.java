package ug0;

import androidx.lifecycle.c1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import com.tencent.mm.vfs.w6;
import ht4.f0;
import ht4.i0;
import java.util.HashMap;
import java.util.Iterator;
import nt0.kc;
import rg0.j1;
import vn.w0;
import xu4.a0;

/* loaded from: classes4.dex */
public abstract class k extends jt4.a {

    /* renamed from: h */
    public static final i f372754h = new i(null);

    /* renamed from: i */
    public static final byte[] f372755i = new byte[0];

    /* renamed from: e */
    public final Object f372756e = new Object();

    /* renamed from: f */
    public volatile boolean f372757f;

    /* renamed from: g */
    public i0 f372758g;

    public final boolean B3(String dbPath) {
        long j16;
        a0 a0Var;
        boolean zX;
        a0 a0Var2;
        kotlin.jvm.internal.o.g(dbPath, "dbPath");
        synchronized (this.f372756e) {
            boolean z16 = false;
            if (this.f372757f || this.f372758g != null) {
                i0 i0Var = this.f372758g;
                if (i0Var != null && !i0Var.m()) {
                    z16 = true;
                }
                return z16;
            }
            long jC = kc.c();
            String strS = w6.s(dbPath);
            if (!w6.k(strS)) {
                w6.v(strS);
            }
            a0 a0Var3 = new a0();
            HashMap map = new HashMap();
            if (D3()) {
                j16 = jC;
                a0Var = a0Var3;
                zX = a0Var3.w("", dbPath, "", j1.b().h(), w0.g(true), map, false);
            } else {
                j16 = jC;
                a0Var = a0Var3;
                zX = a0Var.x(dbPath, map, false, true);
            }
            if (zX) {
                a0Var2 = a0Var;
            } else {
                a0Var2 = null;
                m2.j("MicroMsg.Mvvm.MMMvvmDB", "create db error, dbPath:".concat(dbPath), null);
            }
            this.f372758g = a0Var2;
            Iterator it = A3().iterator();
            while (it.hasNext()) {
                ((f0) it.next()).createMyTable(this.f372758g);
            }
            long jC2 = kc.c();
            this.f372757f = true;
            m2.j("MicroMsg.Mvvm.MMMvvmDB", "initDB params %d %s %s", Long.valueOf(jC2 - j16), x8.h0(w6.l(dbPath), 100.0d), dbPath);
            return zX;
        }
    }

    public final MvvmStorage C3(Class modelClass) {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        c1 c1VarA = new androidx.lifecycle.j1(this.f284127d, new j(this)).a(modelClass);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (MvvmStorage) c1VarA;
    }

    public abstract boolean D3();

    public i0 L2() {
        synchronized (this.f372756e) {
            i0 i0Var = this.f372758g;
            boolean z16 = false;
            if (i0Var != null && !i0Var.m()) {
                z16 = true;
            }
            if (!z16) {
                return null;
            }
            return this.f372758g;
        }
    }

    @Override // jt4.a, androidx.lifecycle.c1
    public void onCleared() {
        i0 i0Var;
        super.onCleared();
        i0 i0Var2 = this.f372758g;
        if (((i0Var2 == null || i0Var2.m()) ? false : true) && (i0Var = this.f372758g) != null) {
            i0Var.close();
        }
        this.f372757f = false;
        this.f372758g = null;
    }
}
