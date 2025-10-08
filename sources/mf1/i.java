package mf1;

import com.tencent.mm.sdk.platformtools.p5;
import eo.e0;
import vn.v1;

/* loaded from: classes13.dex */
public class i extends h {
    @Override // mf1.h
    public boolean z(boolean z16) {
        nf1.e eVar = nf1.f.f310832h;
        eVar.k();
        boolean z17 = false;
        if (p5.fa()) {
            return false;
        }
        vn.c cVar = v1.f384935c;
        if (cVar.f384736r0) {
            if (z16) {
                int i16 = cVar.f384738s0;
                i = i16 > -1 ? i16 : 3;
                if (i != e()) {
                    h.x(this, i, null, 2, null);
                }
                if (!cf1.g.b(c())) {
                    super.a(true);
                }
            } else {
                int i17 = cVar.f384740t0;
                i = i17 > -1 ? i17 : 3;
                if (i != eVar.b().e()) {
                    h.x(eVar.b(), i, null, 2, null);
                }
                if (cf1.g.b(c())) {
                    super.a(false);
                }
            }
            return z16;
        }
        if (cVar.f384701a) {
            if (cVar.b()) {
                int i18 = cVar.f384705c;
                if (i18 >= 0) {
                    h.x(this, i18, null, 2, null);
                } else if (cVar.f384707d >= 0) {
                    if (z16) {
                        h.x(this, 0, null, 2, null);
                    } else {
                        h.x(this, 2, null, 2, null);
                    }
                }
                if (cVar.f384709e > 0) {
                    super.a(z16);
                }
                return z16;
            }
            if (cVar.a()) {
                if (z16) {
                    if (cVar.a() && (cVar.f384711f & 16) > 0) {
                        z17 = true;
                    }
                    if (z17) {
                        super.a(true);
                    }
                    if (cVar.e() >= 0) {
                        h.x(this, cVar.e(), null, 2, null);
                    }
                } else {
                    if (cVar.a() && (cVar.f384711f & 1) > 0) {
                        z17 = true;
                    }
                    if (z17) {
                        r(true);
                    }
                    if (cVar.d() >= 0) {
                        h.x(this, cVar.d(), null, 2, null);
                    }
                }
                return z16;
            }
        }
        if (z16) {
            int i19 = cVar.B;
            i = i19 > -1 ? i19 : 3;
            if (i != eVar.b().e()) {
                h.x(eVar.b(), i, null, 2, null);
            }
            super.a(true);
        } else {
            if (e0.g() && 2 == v1.f384945m.f384862h) {
                i = 2;
            }
            int i26 = cVar.C;
            if (i26 > -1) {
                i = i26;
            }
            if (i != eVar.b().e()) {
                h.x(eVar.b(), i, null, 2, null);
            }
            super.a(z16);
        }
        return z16;
    }
}
