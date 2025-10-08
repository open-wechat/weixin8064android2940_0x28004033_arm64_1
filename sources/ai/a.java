package ai;

import java.util.Iterator;

/* loaded from: classes11.dex */
public final class a extends b {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f3576d;

    /* renamed from: e, reason: collision with root package name */
    public final y0 f3577e;

    /* renamed from: f, reason: collision with root package name */
    public final Throwable f3578f;

    /* renamed from: g, reason: collision with root package name */
    public final long f3579g;

    public a(boolean z16, boolean z17, String str, y0 y0Var, Throwable th6, long j16) {
        this.f3576d = z16;
        this.f3577e = y0Var;
        this.f3578f = th6;
        this.f3579g = j16;
    }

    public static a a(Throwable th6, long j16) {
        return new a(false, false, null, null, th6, j16);
    }

    public static a b(long j16) {
        return new a(false, false, null, null, null, j16);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("Leak Reference:");
        y0 y0Var = this.f3577e;
        if (y0Var != null) {
            Iterator it = y0Var.f3615d.iterator();
            while (it.hasNext()) {
                sb6.append(((c1) it.next()).a(true));
                sb6.append(";");
            }
        }
        return sb6.toString();
    }
}
