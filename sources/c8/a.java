package c8;

import com.google.android.exoplayer2.Format;
import com.tencent.wcdb.core.Database;

/* loaded from: classes15.dex */
public abstract class a implements b0, c0 {

    /* renamed from: d */
    public final int f20478d;

    /* renamed from: e */
    public d0 f20479e;

    /* renamed from: f */
    public int f20480f;

    /* renamed from: g */
    public int f20481g;

    /* renamed from: h */
    public t8.l0 f20482h;

    /* renamed from: i */
    public long f20483i;

    /* renamed from: m */
    public boolean f20484m = true;

    /* renamed from: n */
    public boolean f20485n;

    public a(int i16) {
        this.f20478d = i16;
    }

    @Override // c8.g
    public void b(int i16, Object obj) {
    }

    @Override // c8.c0
    public int g() {
        return 0;
    }

    @Override // c8.b0
    public j9.j j() {
        return null;
    }

    public final void k() {
        j9.a.d(this.f20481g == 1);
        this.f20481g = 0;
        this.f20482h = null;
        this.f20485n = false;
        m();
    }

    public abstract void m();

    public void o(boolean z16) {
    }

    public abstract void p(long j16, boolean z16);

    public void r() {
    }

    public void t() {
    }

    public void u(Format[] formatArr, long j16) {
    }

    public final int v(s sVar, e8.g gVar, boolean z16) {
        int iA = this.f20482h.a(sVar, gVar, z16);
        if (iA == -4) {
            if (gVar.b(4)) {
                this.f20484m = true;
                return this.f20485n ? -4 : -3;
            }
            gVar.f219618g += this.f20483i;
        } else if (iA == -5) {
            Format format = sVar.f20607a;
            long j16 = format.C;
            if (j16 != Database.DictDefaultMatchValue) {
                sVar.f20607a = new Format(format.f25704d, format.f25708h, format.f25709i, format.f25706f, format.f25705e, format.f25710m, format.f25713p, format.f25714q, format.f25715r, format.f25716s, format.f25717t, format.f25719v, format.f25718u, format.f25720w, format.f25721x, format.f25722y, format.f25723z, format.A, format.B, format.D, format.E, format.F, j16 + this.f20483i, format.f25711n, format.f25712o, format.f25707g);
            }
        }
        return iA;
    }
}
