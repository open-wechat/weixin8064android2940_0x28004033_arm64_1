package v0;

import j1.p4;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class y1 {
    /* JADX WARN: Removed duplicated region for block: B:127:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(v0.q r26, v0.k r27, long r28, di5.l r30, kotlin.coroutines.Continuation r31) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.y1.a(v0.q, v0.k, long, di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Object b(q qVar, c0 c0Var, boolean z16, di5.l lVar, Continuation continuation, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 4) != 0) {
            lVar = v1.f377638d;
        }
        Object objA = a(qVar, new b0(c0Var, qVar.f377581d, qVar.getValue(), qVar.f377583f), z16 ? qVar.f377584g : Long.MIN_VALUE, lVar, continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }

    public static Object c(q qVar, Object obj, o oVar, boolean z16, di5.l lVar, Continuation continuation, int i16, Object obj2) {
        if ((i16 & 2) != 0) {
            oVar = p.c(0.0f, 0.0f, null, 7, null);
        }
        o oVar2 = oVar;
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        if ((i16 & 8) != 0) {
            lVar = w1.f377643d;
        }
        Object objA = a(qVar, new z1(oVar2, qVar.f377581d, qVar.getValue(), obj, qVar.f377583f), z16 ? qVar.f377584g : Long.MIN_VALUE, lVar, continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }

    public static final void d(n nVar, long j16, float f16, k kVar, q qVar, di5.l lVar) {
        long jC = (f16 > 0.0f ? 1 : (f16 == 0.0f ? 0 : -1)) == 0 ? kVar.c() : (long) ((j16 - nVar.f377529c) / f16);
        nVar.f377533g = j16;
        ((p4) nVar.f377531e).setValue(kVar.e(jC));
        v vVarG = kVar.g(jC);
        kotlin.jvm.internal.o.g(vVarG, "<set-?>");
        nVar.f377532f = vVarG;
        if (kVar.b(jC)) {
            nVar.f377534h = nVar.f377533g;
            ((p4) nVar.f377535i).setValue(Boolean.FALSE);
        }
        f(nVar, qVar);
        lVar.invoke(nVar);
    }

    public static final float e(th5.l lVar) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        int i16 = v1.v.f377781b1;
        v1.v vVar = (v1.v) lVar.get(v1.u.f377780d);
        float fFloatValue = vVar != null ? ((Number) ((p4) ((androidx.compose.ui.platform.o3) vVar).f6363d).getValue()).floatValue() : 1.0f;
        if (fFloatValue >= 0.0f) {
            return fFloatValue;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public static final void f(n nVar, q state) {
        kotlin.jvm.internal.o.g(nVar, "<this>");
        kotlin.jvm.internal.o.g(state, "state");
        ((p4) state.f377582e).setValue(nVar.b());
        v vVar = state.f377583f;
        v source = nVar.f377532f;
        kotlin.jvm.internal.o.g(vVar, "<this>");
        kotlin.jvm.internal.o.g(source, "source");
        int iB = vVar.b();
        for (int i16 = 0; i16 < iB; i16++) {
            vVar.e(i16, source.a(i16));
        }
        state.f377585h = nVar.f377534h;
        state.f377584g = nVar.f377533g;
        state.f377586i = nVar.d();
    }
}
