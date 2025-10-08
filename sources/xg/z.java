package xg;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;
import yg.e3;

/* loaded from: classes11.dex */
public class z {

    /* renamed from: a, reason: collision with root package name */
    public final a0 f423320a = new a0(null);

    public z a(String str) {
        a0 a0Var = this.f423320a;
        if (a0Var.f423234x == Collections.EMPTY_LIST) {
            a0Var.f423234x = new ArrayList();
        }
        a0Var.f423234x.add(str);
        return this;
    }

    public z b(long j16) {
        if (j16 > 0) {
            this.f423320a.f423217g = j16;
        }
        return this;
    }

    public a0 c() {
        a0 a0Var = this.f423320a;
        Collections.sort(a0Var.f423235y, new y(this));
        if (a0Var.f423236z == null) {
            a0Var.f423236z = new com.tencent.matrix.batterycanary.stats.i();
        }
        if (a0Var.A == null) {
            a0Var.A = new dh.s();
        }
        return a0Var;
    }

    public z d(Class cls) {
        try {
            ((ArrayList) this.f423320a.f423235y).add((e3) cls.newInstance());
        } catch (Exception unused) {
        }
        return this;
    }

    public z e(boolean z16) {
        this.f423320a.f423229s = z16;
        return this;
    }

    public z f(boolean z16) {
        this.f423320a.f423227q = z16;
        return this;
    }

    public z g(boolean z16) {
        this.f423320a.f423225o = z16;
        return this;
    }

    public z h(boolean z16) {
        this.f423320a.f423226p = z16;
        return this;
    }

    public z i(boolean z16) {
        this.f423320a.D = z16;
        return this;
    }

    public z j(int i16) {
        this.f423320a.f423219i = i16;
        return this;
    }

    public z k(int i16) {
        if (i16 >= 0) {
            this.f423320a.f423228r = i16;
        }
        return this;
    }

    public z l(int i16) {
        if (i16 > 1000) {
            this.f423320a.f423221k = i16;
        }
        return this;
    }

    public z m(dh.s sVar) {
        this.f423320a.A = sVar;
        return this;
    }

    public z n(int i16) {
        if (i16 > 1000) {
            this.f423320a.f423220j = i16;
        }
        return this;
    }

    public z o(int i16) {
        if (i16 >= 10) {
            this.f423320a.f423218h = i16;
        }
        return this;
    }

    public z p(Callable callable) {
        this.f423320a.f423213c = callable;
        return this;
    }

    public z q(boolean z16) {
        this.f423320a.f423230t = z16;
        return this;
    }
}
