package wb;

/* loaded from: classes11.dex */
public abstract class b implements Cloneable {

    /* renamed from: d, reason: collision with root package name */
    public transient int f390277d;

    /* renamed from: e, reason: collision with root package name */
    public transient int f390278e;

    /* renamed from: f, reason: collision with root package name */
    public transient int f390279f;

    /* renamed from: g, reason: collision with root package name */
    public final float f390280g = 0.8f;

    /* renamed from: h, reason: collision with root package name */
    public int f390281h;

    public b() {
        m(((int) (4 / 0.8f)) + 1);
    }

    public void clear() {
        this.f390277d = 0;
        this.f390278e = d();
        this.f390279f = 0;
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public abstract int d();

    public final void e() {
        if (this.f390279f <= this.f390277d || d() <= 42) {
            return;
        }
        k(a.a(((int) (this.f390277d / this.f390280g)) + 2));
        g(d());
    }

    public final void g(int i16) {
        this.f390281h = Math.min(i16 - 1, (int) (i16 * this.f390280g));
        this.f390278e = i16 - this.f390277d;
        this.f390279f = 0;
    }

    public void h(int i16) {
        int i17 = this.f390281h;
        int i18 = this.f390277d;
        if (i16 > i17 - i18) {
            k(a.a(((int) (i16 + (i18 / this.f390280g))) + 2));
            g(d());
        }
    }

    public boolean isEmpty() {
        return this.f390277d == 0;
    }

    public final void j(boolean z16) {
        if (z16) {
            this.f390278e--;
        } else {
            this.f390279f--;
        }
        int i16 = this.f390277d + 1;
        this.f390277d = i16;
        if (i16 > this.f390281h || this.f390278e == 0) {
            k(a.a(d() << 1));
            g(d());
        }
    }

    public abstract void k(int i16);

    public abstract void l(int i16);

    public abstract int m(int i16);

    public int size() {
        return this.f390277d;
    }
}
