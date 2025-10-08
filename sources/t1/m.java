package t1;

import j1.b5;

/* loaded from: classes12.dex */
public abstract class m {

    /* renamed from: e */
    public static final l f360158e = new l(null);

    /* renamed from: a */
    public s f360159a;

    /* renamed from: b */
    public int f360160b;

    /* renamed from: c */
    public boolean f360161c;

    /* renamed from: d */
    public int f360162d;

    public m(int i16, s sVar, kotlin.jvm.internal.i iVar) {
        int iA;
        int iA2;
        this.f360159a = sVar;
        this.f360160b = i16;
        if (i16 != 0) {
            s invalid = e();
            b5 b5Var = z.f360213a;
            kotlin.jvm.internal.o.g(invalid, "invalid");
            int[] iArr = invalid.f360194g;
            if (iArr != null) {
                i16 = iArr[0];
            } else {
                long j16 = invalid.f360192e;
                int i17 = invalid.f360193f;
                if (j16 != 0) {
                    iA2 = t.a(j16);
                } else {
                    long j17 = invalid.f360191d;
                    if (j17 != 0) {
                        i17 += 64;
                        iA2 = t.a(j17);
                    }
                }
                i16 = iA2 + i17;
            }
            synchronized (z.f360214b) {
                iA = z.f360217e.a(i16);
            }
        } else {
            iA = -1;
        }
        this.f360162d = iA;
    }

    public final void a() {
        synchronized (z.f360214b) {
            b();
            n();
        }
    }

    public void b() {
        z.f360215c = z.f360215c.e(d());
    }

    public abstract void c();

    public int d() {
        return this.f360160b;
    }

    public s e() {
        return this.f360159a;
    }

    public abstract di5.l f();

    public abstract boolean g();

    public abstract di5.l h();

    public m i() {
        b5 b5Var = z.f360213a;
        m mVar = (m) b5Var.a();
        b5Var.b(this);
        return mVar;
    }

    public abstract void j(m mVar);

    public abstract void k(m mVar);

    public abstract void l();

    public abstract void m(z0 z0Var);

    public void n() {
        int i16 = this.f360162d;
        if (i16 >= 0) {
            z.s(i16);
            this.f360162d = -1;
        }
    }

    public void o(m mVar) {
        z.f360213a.b(mVar);
    }

    public void p(int i16) {
        this.f360160b = i16;
    }

    public void q(s sVar) {
        kotlin.jvm.internal.o.g(sVar, "<set-?>");
        this.f360159a = sVar;
    }

    public abstract m r(di5.l lVar);
}
