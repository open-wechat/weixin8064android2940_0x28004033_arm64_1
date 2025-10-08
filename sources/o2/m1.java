package o2;

/* loaded from: classes12.dex */
public abstract class m1 implements x0 {

    /* renamed from: d */
    public int f316012d;

    /* renamed from: e */
    public int f316013e;

    /* renamed from: f */
    public long f316014f = i3.r.a(0, 0);

    /* renamed from: g */
    public long f316015g = o1.f316025a;

    public final void B() {
        this.f316012d = ji5.p.f((int) (this.f316014f >> 32), i3.c.j(this.f316015g), i3.c.h(this.f316015g));
        this.f316013e = ji5.p.f(i3.q.b(this.f316014f), i3.c.i(this.f316015g), i3.c.g(this.f316015g));
    }

    public final void C(long j16) {
        if (i3.q.a(this.f316014f, j16)) {
            return;
        }
        this.f316014f = j16;
        B();
    }

    public final void L(long j16) {
        if (i3.c.b(this.f316015g, j16)) {
            return;
        }
        this.f316015g = j16;
        B();
    }

    public Object g() {
        return null;
    }

    public final long q() {
        int i16 = this.f316012d;
        long j16 = this.f316014f;
        return i3.n.a((i16 - ((int) (j16 >> 32))) / 2, (this.f316013e - i3.q.b(j16)) / 2);
    }

    public int w() {
        return i3.q.b(this.f316014f);
    }

    public int x() {
        return (int) (this.f316014f >> 32);
    }

    public abstract void y(long j16, float f16, di5.l lVar);
}
