package nj0;

import fj0.h;
import kotlin.jvm.internal.o;
import mj0.n;
import rj0.g;

/* loaded from: classes15.dex */
public final class a extends d {
    public a(d transcoder) {
        o.g(transcoder, "transcoder");
        c(transcoder);
    }

    public static boolean e(a aVar, c when, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            when = c.f311838f;
        }
        aVar.getClass();
        o.g(when, "when");
        d dVar = aVar.f311840a;
        if (!(dVar instanceof d)) {
            dVar = null;
        }
        if (dVar != null) {
            do {
                if (dVar.f311841b == b.f311834f && when == dVar.f311842c) {
                    return true;
                }
                dVar = dVar.f311840a;
                if (!(dVar instanceof d)) {
                    dVar = null;
                }
            } while (dVar != null);
        }
        d dVar2 = aVar.f311840a;
        if (!(dVar2 instanceof d)) {
            dVar2 = null;
        }
        if (dVar2 != null) {
            do {
                if (dVar2.f311841b == b.f311833e && when == dVar2.f311842c) {
                    return true;
                }
                dVar2 = dVar2.f311840a;
                if (!(dVar2 instanceof d)) {
                    dVar2 = null;
                }
            } while (dVar2 != null);
        }
        d dVar3 = aVar.f311840a;
        if (!(dVar3 instanceof d)) {
            dVar3 = null;
        }
        if (dVar3 != null) {
            do {
                if (dVar3.f311841b == b.f311832d && when == dVar3.f311842c) {
                    return true;
                }
                dVar3 = dVar3.f311840a;
                if (!(dVar3 instanceof d)) {
                    dVar3 = null;
                }
            } while (dVar3 != null);
        }
        return false;
    }

    @Override // jj0.k
    public g a(n targetView, h reaper, g source) {
        o.g(targetView, "targetView");
        o.g(reaper, "reaper");
        o.g(source, "source");
        return source;
    }

    @Override // jj0.k
    public String b(String source) {
        o.g(source, "source");
        d dVar = this.f311840a;
        if (dVar != null) {
            do {
                if (dVar.f311841b == b.f311834f && c.f311837e == dVar.f311842c) {
                    source = source + dVar.b(source);
                }
                dVar = dVar.f311840a;
            } while (dVar != null);
        }
        d dVar2 = this.f311840a;
        if (dVar2 != null) {
            do {
                if (dVar2.f311841b == b.f311833e && c.f311837e == dVar2.f311842c) {
                    source = source + dVar2.b(source);
                }
                dVar2 = dVar2.f311840a;
            } while (dVar2 != null);
        }
        d dVar3 = this.f311840a;
        if (dVar3 != null) {
            do {
                if (dVar3.f311841b == b.f311832d && c.f311837e == dVar3.f311842c) {
                    source = source + dVar3.b(source);
                }
                dVar3 = dVar3.f311840a;
            } while (dVar3 != null);
        }
        return source;
    }

    public final g d(n targetView, h reaper, g source, c when) {
        o.g(targetView, "targetView");
        o.g(reaper, "reaper");
        o.g(source, "source");
        o.g(when, "when");
        d dVar = this.f311840a;
        if (!(dVar instanceof d)) {
            dVar = null;
        }
        if (dVar != null) {
            do {
                if (dVar.f311841b == b.f311834f && when == dVar.f311842c) {
                    g gVar = source instanceof g ? source : null;
                    o.d(gVar);
                    g gVarA = dVar.a(targetView, reaper, gVar);
                    if (!(gVarA instanceof g)) {
                        gVarA = null;
                    }
                    if (gVarA != null) {
                        source = gVarA;
                    }
                }
                dVar = dVar.f311840a;
                if (!(dVar instanceof d)) {
                    dVar = null;
                }
            } while (dVar != null);
        }
        d dVar2 = this.f311840a;
        if (!(dVar2 instanceof d)) {
            dVar2 = null;
        }
        if (dVar2 != null) {
            do {
                if (dVar2.f311841b == b.f311833e && when == dVar2.f311842c) {
                    g gVar2 = source instanceof g ? source : null;
                    o.d(gVar2);
                    g gVarA2 = dVar2.a(targetView, reaper, gVar2);
                    if (!(gVarA2 instanceof g)) {
                        gVarA2 = null;
                    }
                    if (gVarA2 != null) {
                        source = gVarA2;
                    }
                }
                dVar2 = dVar2.f311840a;
                if (!(dVar2 instanceof d)) {
                    dVar2 = null;
                }
            } while (dVar2 != null);
        }
        d dVar3 = this.f311840a;
        if (!(dVar3 instanceof d)) {
            dVar3 = null;
        }
        if (dVar3 != null) {
            do {
                if (dVar3.f311841b == b.f311832d && when == dVar3.f311842c) {
                    g gVar3 = source instanceof g ? source : null;
                    o.d(gVar3);
                    g gVarA3 = dVar3.a(targetView, reaper, gVar3);
                    if (!(gVarA3 instanceof g)) {
                        gVarA3 = null;
                    }
                    if (gVarA3 != null) {
                        source = gVarA3;
                    }
                }
                dVar3 = dVar3.f311840a;
                if (!(dVar3 instanceof d)) {
                    dVar3 = null;
                }
            } while (dVar3 != null);
        }
        return source;
    }
}
