package dn0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class l extends pm0.e {

    /* renamed from: t */
    public final boolean f215070t;

    /* renamed from: u */
    public rm0.c f215071u;

    /* renamed from: v */
    public final boolean f215072v;

    /* renamed from: w */
    public int f215073w;

    /* renamed from: x */
    public int f215074x;

    /* renamed from: y */
    public boolean f215075y;

    public l(boolean z16) {
        super(1, 0, 2, null);
        this.f215070t = z16;
        this.f215072v = wm0.d.f393530a.a();
        this.f215073w = -1;
        this.f215074x = -1;
    }

    @Override // pm0.c
    public rm0.a f() {
        return this.f215070t ? new rm0.f(this.f328709a, this.f328710b, this.f328711c, this.f328712d, this.f328713e, this.f328714f) : new rm0.c(this.f328709a, this.f328710b, this.f328711c, this.f328712d, this.f328713e, this.f328714f);
    }

    @Override // pm0.c
    public lm0.c g() {
        if (!this.f215072v) {
            return this.f328718j;
        }
        rm0.c cVar = this.f215071u;
        if (cVar != null) {
            return cVar.f346939i;
        }
        return null;
    }

    @Override // pm0.c
    public lm0.c j() {
        if (!this.f215072v) {
            return this.f328718j;
        }
        rm0.c cVar = this.f215071u;
        if (cVar != null) {
            return cVar.f346939i;
        }
        return null;
    }

    @Override // pm0.c
    public void k(boolean z16) {
        lm0.c cVar;
        super.k(z16);
        if (this.f215072v) {
            int i16 = this.f328709a;
            int i17 = this.f328710b;
            this.f215071u = new rm0.c(i16, i17, i16, i17, 2, 2);
            StringBuilder sb6 = new StringBuilder("prepareOutputTexture:");
            rm0.c cVar2 = this.f215071u;
            sb6.append((cVar2 == null || (cVar = cVar2.f346939i) == null) ? null : Integer.valueOf(cVar.f298746e));
            m2.j("MicroMsg.Media.AbsSurfaceRenderer", sb6.toString(), null);
        }
    }

    @Override // pm0.c
    public void n(boolean z16) {
        super.n(z16);
        rm0.c cVar = this.f215071u;
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // pm0.c
    public void p() {
        lm0.c cVar;
        rm0.c cVar2;
        int i16;
        super.p();
        if (!this.f215072v || (cVar = this.f328718j) == null) {
            return;
        }
        int i17 = cVar.f298746e;
        rm0.c cVar3 = this.f215071u;
        if (cVar3 != null) {
            cVar3.w(this.f328709a, this.f328710b);
        }
        int i18 = this.f215073w;
        if (i18 <= 0 || (i16 = this.f215074x) <= 0) {
            rm0.c cVar4 = this.f215071u;
            if (cVar4 != null) {
                cVar4.u(this.f328709a, this.f328710b);
            }
        } else {
            rm0.c cVar5 = this.f215071u;
            if (cVar5 != null) {
                cVar5.u(i18, i16);
            }
        }
        int i19 = this.f328722n;
        if (i19 >= 0 && (cVar2 = this.f215071u) != null) {
            cVar2.f346944n = i19;
        }
        rm0.c cVar6 = this.f215071u;
        if (cVar6 != null) {
            cVar6.f346946p = this.f328723o && this.f215075y;
        }
        if (cVar6 != null) {
            cVar6.f346945o = true;
        }
        if (cVar6 != null) {
            cVar6.H = i17;
        }
        if (cVar6 != null) {
            cVar6.o();
        }
    }
}
