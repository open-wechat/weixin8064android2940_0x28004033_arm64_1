package m8;

import com.google.android.exoplayer2.Format;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import com.tencent.wcdb.core.Database;

/* loaded from: classes15.dex */
public final class z implements w {

    /* renamed from: a, reason: collision with root package name */
    public j9.a0 f303300a;

    /* renamed from: b, reason: collision with root package name */
    public g8.o f303301b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f303302c;

    @Override // m8.w
    public void a(j9.p pVar) {
        long j16;
        long j17 = -9223372036854775807L;
        if (!this.f303302c) {
            if (this.f303300a.c() == -9223372036854775807L) {
                return;
            }
            this.f303301b.a(Format.e(null, MimeTypes.APPLICATION_SCTE35, this.f303300a.c()));
            this.f303302c = true;
        }
        int i16 = pVar.f278623c - pVar.f278622b;
        this.f303301b.d(pVar, i16);
        g8.o oVar = this.f303301b;
        j9.a0 a0Var = this.f303300a;
        if (a0Var.f278572c == -9223372036854775807L) {
            j16 = a0Var.f278570a;
            if (j16 == Database.DictDefaultMatchValue) {
            }
            oVar.c(j16, 1, i16, 0, null);
        }
        j17 = a0Var.f278572c;
        j16 = j17;
        oVar.c(j16, 1, i16, 0, null);
    }

    @Override // m8.w
    public void c(j9.a0 a0Var, g8.g gVar, g0 g0Var) {
        this.f303300a = a0Var;
        g0Var.a();
        g0Var.b();
        g8.o oVarK = gVar.k(g0Var.f303147d, 4);
        this.f303301b = oVarK;
        g0Var.b();
        oVarK.a(Format.f(g0Var.f303148e, MimeTypes.APPLICATION_SCTE35, null, -1, null));
    }
}
