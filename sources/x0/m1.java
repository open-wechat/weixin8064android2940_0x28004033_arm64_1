package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class m1 {
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(l2.c r9, j1.d5 r10, j1.d5 r11, m2.f r12, x0.y1 r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.m1.a(l2.c, j1.d5, j1.d5, m2.f, x0.y1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object b(l2.c cVar, oh5.l lVar, m2.f fVar, zk5.y0 y0Var, boolean z16, y1 y1Var, Continuation continuation) {
        float fFloatValue = ((Number) lVar.f319908e).floatValue();
        l2.s sVar = (l2.s) lVar.f319907d;
        y1 y1Var2 = y1.Vertical;
        long jA = y1Var == y1Var2 ? z1.f.a(0.0f, fFloatValue) : z1.f.a(fFloatValue, 0.0f);
        long j16 = sVar.f295239c;
        long jE = z1.e.e(j16, z1.e.g(jA, Math.signum(y1Var == y1Var2 ? z1.e.d(j16) : z1.e.c(j16))));
        y0Var.g(new u(jE, null));
        if (z16) {
            fFloatValue *= -1;
        }
        y0Var.g(new t(fFloatValue, jE, null));
        x0 x0Var = new x0(fVar, y1Var, y0Var, z16);
        long j17 = sVar.f295237a;
        return y1Var == y1Var2 ? p0.j(cVar, j17, x0Var, continuation) : p0.g(cVar, j17, x0Var, continuation);
    }

    public static final v1.t c(v1.t tVar, di5.p stateFactory, di5.l canDrag, y1 orientation, boolean z16, y0.o oVar, di5.a startDragImmediately, di5.q onDragStarted, di5.q onDragStopped, boolean z17) {
        kotlin.jvm.internal.o.g(tVar, "<this>");
        kotlin.jvm.internal.o.g(stateFactory, "stateFactory");
        kotlin.jvm.internal.o.g(canDrag, "canDrag");
        kotlin.jvm.internal.o.g(orientation, "orientation");
        kotlin.jvm.internal.o.g(startDragImmediately, "startDragImmediately");
        kotlin.jvm.internal.o.g(onDragStarted, "onDragStarted");
        kotlin.jvm.internal.o.g(onDragStopped, "onDragStopped");
        boolean z18 = androidx.compose.ui.platform.f3.f6243a;
        return v1.m.a(tVar, androidx.compose.ui.platform.e3.f6234d, new l1(stateFactory, oVar, startDragImmediately, canDrag, onDragStarted, onDragStopped, orientation, z16, z17));
    }
}
