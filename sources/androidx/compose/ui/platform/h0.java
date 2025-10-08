package androidx.compose.ui.platform;

import android.graphics.Rect;
import android.graphics.Region;
import java.util.List;
import java.util.Map;

/* loaded from: classes12.dex */
public abstract class h0 {
    public static final boolean a(u2.x xVar) {
        return u2.l.a(xVar.f(), u2.h0.f369029i) == null;
    }

    public static final boolean b(u2.x xVar) {
        u2.k kVarC;
        if (e(xVar)) {
            if (!kotlin.jvm.internal.o.b(u2.l.a(xVar.f369101e, u2.h0.f369031k), Boolean.TRUE)) {
                return true;
            }
        }
        q2.w wVarN = xVar.f369103g.n();
        while (true) {
            if (wVarN == null) {
                wVarN = null;
                break;
            }
            u2.m mVarD = u2.y.d(wVarN);
            u2.k kVarC2 = mVarD != null ? mVarD.c() : null;
            if (Boolean.valueOf((kVarC2 != null && kVarC2.f369069e) && kVarC2.d(u2.j.f369058h)).booleanValue()) {
                break;
            }
            wVarN = wVarN.n();
        }
        if (wVarN != null) {
            u2.m mVarD2 = u2.y.d(wVarN);
            if (!((mVarD2 == null || (kVarC = mVarD2.c()) == null) ? false : kotlin.jvm.internal.o.b(u2.l.a(kVarC, u2.h0.f369031k), Boolean.TRUE))) {
                return true;
            }
        }
        return false;
    }

    public static final y3 c(List list, int i16) {
        kotlin.jvm.internal.o.g(list, "<this>");
        int size = list.size();
        for (int i17 = 0; i17 < size; i17++) {
            if (((y3) list.get(i17)).f6515d == i16) {
                return (y3) list.get(i17);
            }
        }
        return null;
    }

    public static final void d(Region region, u2.x xVar, Map map, u2.x xVar2) {
        u2.m mVarC;
        q2.w wVar;
        q2.w wVar2 = xVar2.f369103g;
        boolean z16 = false;
        boolean z17 = (wVar2.A && wVar2.x()) ? false : true;
        boolean zIsEmpty = region.isEmpty();
        int i16 = xVar2.f369102f;
        if (!zIsEmpty || i16 == xVar.f369102f) {
            if (!z17 || xVar2.f369099c) {
                if (!xVar2.f369101e.f369069e || (mVarC = u2.y.c(xVar2.f369103g)) == null) {
                    mVarC = xVar2.f369097a;
                }
                boolean z18 = mVarC.f332456g;
                z1.g gVar = z1.g.f441012e;
                if (z18) {
                    boolean z19 = u2.l.a(((u2.p) ((u2.n) mVarC.f332454e)).f369089e, u2.j.f369052b) != null;
                    q2.c1 c1Var = mVarC.f332453d;
                    if (!z19) {
                        gVar = o2.a0.b(c1Var);
                    } else if (c1Var.m0()) {
                        o2.z zVarC = o2.a0.c(c1Var);
                        z1.d dVar = c1Var.f332367x;
                        if (dVar == null) {
                            dVar = new z1.d(0.0f, 0.0f, 0.0f, 0.0f);
                            c1Var.f332367x = dVar;
                        }
                        long jU = c1Var.U(c1Var.d0());
                        dVar.f441003a = -z1.k.d(jU);
                        dVar.f441004b = -z1.k.b(jU);
                        dVar.f441005c = c1Var.x() + z1.k.d(jU);
                        dVar.f441006d = c1Var.w() + z1.k.b(jU);
                        while (true) {
                            if (c1Var == zVarC) {
                                gVar = new z1.g(dVar.f441003a, dVar.f441004b, dVar.f441005c, dVar.f441006d);
                                break;
                            }
                            c1Var.w0(dVar, false, true);
                            if (dVar.b()) {
                                break;
                            }
                            c1Var = c1Var.f332355i;
                            kotlin.jvm.internal.o.d(c1Var);
                        }
                    }
                }
                Rect rectA = a2.t0.a(gVar);
                Region region2 = new Region();
                region2.set(rectA);
                if (i16 == xVar.f369102f) {
                    i16 = -1;
                }
                if (region2.op(region, region2, Region.Op.INTERSECT)) {
                    Integer numValueOf = Integer.valueOf(i16);
                    Rect bounds = region2.getBounds();
                    kotlin.jvm.internal.o.f(bounds, "region.bounds");
                    map.put(numValueOf, new z3(xVar2, bounds));
                    List listH = xVar2.h();
                    for (int size = listH.size() - 1; -1 < size; size--) {
                        d(region, xVar, map, (u2.x) listH.get(size));
                    }
                    region.op(rectA, region, Region.Op.REVERSE_DIFFERENCE);
                    return;
                }
                if (xVar2.f369099c) {
                    u2.x xVarG = xVar2.g();
                    if (xVarG != null && (wVar = xVarG.f369103g) != null && wVar.A) {
                        z16 = true;
                    }
                    map.put(Integer.valueOf(i16), new z3(xVar2, a2.t0.a(z16 ? xVarG.d() : new z1.g(0.0f, 0.0f, 10.0f, 10.0f))));
                    return;
                }
                if (i16 == -1) {
                    Integer numValueOf2 = Integer.valueOf(i16);
                    Rect bounds2 = region2.getBounds();
                    kotlin.jvm.internal.o.f(bounds2, "region.bounds");
                    map.put(numValueOf2, new z3(xVar2, bounds2));
                }
            }
        }
    }

    public static final boolean e(u2.x xVar) {
        u2.k kVar = xVar.f369101e;
        u2.n0 n0Var = u2.j.f369051a;
        return kVar.d(u2.j.f369058h);
    }
}
