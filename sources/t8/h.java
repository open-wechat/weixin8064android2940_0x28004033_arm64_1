package t8;

import android.os.Handler;
import com.google.android.exoplayer2.Format;
import java.io.IOException;

/* loaded from: classes15.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f362143a;

    /* renamed from: b, reason: collision with root package name */
    public final i f362144b;

    public h(Handler handler, i iVar) {
        if (iVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.f362143a = handler;
        this.f362144b = iVar;
    }

    public static long a(h hVar, long j16) {
        hVar.getClass();
        long jB = c8.b.b(j16);
        if (jB == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return 0 + jB;
    }

    public void b(h9.n nVar, int i16, int i17, Format format, int i18, Object obj, long j16, long j17, long j18, long j19, long j26) {
        if (this.f362144b != null) {
            this.f362143a.post(new d(this, nVar, i16, i17, format, i18, obj, j16, j17, j18, j19, j26));
        }
    }

    public void c(h9.n nVar, int i16, long j16, long j17, long j18) {
        b(nVar, i16, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j16, j17, j18);
    }

    public void d(h9.n nVar, int i16, int i17, Format format, int i18, Object obj, long j16, long j17, long j18, long j19, long j26) {
        if (this.f362144b != null) {
            this.f362143a.post(new c(this, nVar, i16, i17, format, i18, obj, j16, j17, j18, j19, j26));
        }
    }

    public void e(h9.n nVar, int i16, long j16, long j17, long j18) {
        d(nVar, i16, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j16, j17, j18);
    }

    public void f(h9.n nVar, int i16, int i17, Format format, int i18, Object obj, long j16, long j17, long j18, long j19, long j26, IOException iOException, boolean z16) {
        if (this.f362144b != null) {
            this.f362143a.post(new e(this, nVar, i16, i17, format, i18, obj, j16, j17, j18, j19, j26, iOException, z16));
        }
    }

    public void g(h9.n nVar, int i16, long j16, long j17, long j18, IOException iOException, boolean z16) {
        f(nVar, i16, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, j16, j17, j18, iOException, z16);
    }
}
