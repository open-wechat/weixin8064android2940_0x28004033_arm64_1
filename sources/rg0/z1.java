package rg0;

/* loaded from: classes11.dex */
public final class z1 {

    /* renamed from: j */
    public static z1 f345599j;

    /* renamed from: a */
    public final z f345600a;

    /* renamed from: b */
    public final a0 f345601b;

    /* renamed from: c */
    public final byte[] f345602c = new byte[0];

    /* renamed from: d */
    public volatile boolean f345603d = false;

    /* renamed from: e */
    public long f345604e;

    /* renamed from: f */
    public v1 f345605f;

    /* renamed from: g */
    public final y1 f345606g;

    /* renamed from: h */
    public final y1 f345607h;

    /* renamed from: i */
    public final y1 f345608i;

    public z1(vg0.b bVar) {
        f65.j jVar = f65.d.f226142a;
        this.f345606g = new y1(jVar, false);
        this.f345607h = new y1(jVar, true);
        this.f345608i = new y1(f65.d.f226143b, true);
        this.f345600a = new z();
        this.f345601b = new a0(bVar);
    }

    public final void a(y1 y1Var, sg0.t tVar) {
        boolean z16;
        synchronized (this.f345602c) {
            if (this.f345603d) {
                z16 = true;
            } else {
                y1Var.x(tVar);
                z16 = false;
            }
        }
        if (z16) {
            tVar.b();
        }
    }

    public a0 b() {
        a0 a0Var = this.f345601b;
        nh5.a.d("mCoreProcess not initialized!", a0Var);
        return a0Var;
    }
}
