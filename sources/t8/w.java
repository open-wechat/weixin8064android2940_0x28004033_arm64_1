package t8;

import android.net.Uri;
import android.os.Handler;

/* loaded from: classes15.dex */
public final class w implements f0, s {

    /* renamed from: a */
    public final Uri f362247a;

    /* renamed from: b */
    public final h9.j f362248b;

    /* renamed from: c */
    public final g8.h f362249c;

    /* renamed from: d */
    public final Handler f362250d;

    /* renamed from: e */
    public final v f362251e;

    /* renamed from: f */
    public final String f362252f;

    /* renamed from: g */
    public d0 f362253g;

    /* renamed from: h */
    public long f362254h;

    /* renamed from: i */
    public boolean f362255i;

    public w(Uri uri, h9.j jVar, g8.h hVar, Handler handler, v vVar) {
        this(uri, jVar, hVar, handler, vVar, null);
    }

    @Override // t8.f0
    public void a() {
    }

    @Override // t8.f0
    public c0 b(e0 e0Var, h9.b bVar) {
        j9.a.a(e0Var.f362130a == 0);
        return new u(this.f362247a, this.f362248b.createDataSource(), this.f362249c.a(), -1, this.f362250d, this.f362251e, this, bVar, this.f362252f, 1048576);
    }

    @Override // t8.f0
    public void c(c8.i iVar, boolean z16, d0 d0Var) {
        this.f362253g = d0Var;
        f(-9223372036854775807L, false);
    }

    @Override // t8.f0
    public void d(c0 c0Var) {
        u uVar = (u) c0Var;
        boolean zC = uVar.f362236p.c(uVar);
        if (uVar.A && !zC) {
            for (k0 k0Var : uVar.f362244x) {
                k0Var.h();
            }
        }
        uVar.f362241u.removeCallbacksAndMessages(null);
        uVar.P = true;
    }

    @Override // t8.f0
    public void e() {
        this.f362253g = null;
    }

    public final void f(long j16, boolean z16) {
        this.f362254h = j16;
        this.f362255i = z16;
        d0 d0Var = this.f362253g;
        long j17 = this.f362254h;
        d0Var.a(new o0(-9223372036854775807L, -9223372036854775807L, j17, j17, 0L, 0L, this.f362255i, false), null);
    }

    public void g(long j16, boolean z16) {
        if (j16 == -9223372036854775807L) {
            j16 = this.f362254h;
        }
        long j17 = this.f362254h;
        if (j17 == j16 && this.f362255i == z16) {
            return;
        }
        if (j17 == -9223372036854775807L || j16 != -9223372036854775807L) {
            f(j16, z16);
        }
    }

    public w(Uri uri, h9.j jVar, g8.h hVar, Handler handler, v vVar, String str) {
        this.f362247a = uri;
        this.f362248b = jVar;
        this.f362249c = hVar;
        this.f362250d = handler;
        this.f362251e = vVar;
        this.f362252f = str;
    }
}
