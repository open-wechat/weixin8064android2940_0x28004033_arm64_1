package lh3;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.util.HashSet;
import mh3.q;
import mh3.r;
import mh3.u;
import mh3.w;
import oh3.c2;
import oh3.h1;
import oh3.p1;
import oh3.t1;
import oh3.t2;
import rg0.j1;
import ug0.o;

@cv4.b
/* loaded from: classes7.dex */
public class i extends o implements q {

    /* renamed from: m */
    public w f298179m;

    /* renamed from: n */
    public u f298180n;

    /* renamed from: o */
    public t2 f298181o = null;

    /* renamed from: p */
    public p1 f298182p = null;

    public static void Ca() {
        StringBuilder sb6 = new StringBuilder();
        j1.i();
        sb6.append(j1.u().e());
        sb6.append("record/");
        r6 r6Var = new r6(sb6.toString());
        if (!r6Var.m() || !r6Var.w()) {
            r6Var.H();
        }
        StringBuilder sb7 = new StringBuilder();
        j1.i();
        sb7.append(j1.u().e());
        sb7.append("record/record2/");
        r6 r6Var2 = new r6(sb7.toString());
        if (r6Var2.m() && r6Var2.w()) {
            return;
        }
        r6Var2.H();
    }

    @Override // ug0.o
    public void Ba() {
        t2 t2Var = this.f298181o;
        if (t2Var != null) {
            t2Var.f319839h.clear();
            t2Var.f319838g.clear();
            t2Var.f319835d = false;
            j1.n().f345592b.s(632, t2Var);
            j1.n().f345592b.s(222, t2Var);
        }
        p1 p1Var = this.f298182p;
        if (p1Var != null) {
            p1Var.f319731e.clear();
            p1Var.f319730d.clear();
            p1Var.f319727a = false;
        }
    }

    public r Fa() {
        j1.b().c();
        if (this.f298182p == null) {
            this.f298182p = new p1();
        }
        return this.f298182p;
    }

    public u Ia() {
        if (this.f298180n == null && j1.a()) {
            synchronized (this) {
                if (this.f298180n == null) {
                    this.f298180n = new t1(j1.u().f345459f);
                }
            }
        }
        return this.f298180n;
    }

    public t2 Ka() {
        j1.b().c();
        if (this.f298181o == null) {
            this.f298181o = new t2();
        }
        return this.f298181o;
    }

    public w Ma() {
        if (this.f298179m == null && j1.a()) {
            synchronized (this) {
                if (this.f298179m == null) {
                    this.f298179m = new c2(j1.u().f345459f);
                }
            }
        }
        return this.f298179m;
    }

    @Override // ug0.o
    public void ga(HashSet hashSet) {
        hashSet.add(h1.class);
    }

    @Override // ug0.o
    public void ma(Context context) {
        Ca();
        Ka().f(null, false);
        m2.j("MicroMsg.PluginRecord", "onAccountInitialized start recordMsgSendService", null);
    }
}
