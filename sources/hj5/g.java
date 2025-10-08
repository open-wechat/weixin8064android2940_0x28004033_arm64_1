package hj5;

import java.util.List;
import kk5.b0;
import kk5.c0;
import kk5.d3;
import kk5.k2;
import kk5.l2;
import kk5.n2;
import kk5.o0;
import kk5.z2;
import kotlin.jvm.internal.o;
import ti5.e2;

/* loaded from: classes14.dex */
public final class g extends b0 {
    @Override // kk5.b0
    public l2 a(e2 parameter, c0 typeAttr, k2 typeParameterUpperBoundEraser, o0 erasedUpperBound) {
        o.g(parameter, "parameter");
        o.g(typeAttr, "typeAttr");
        o.g(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        o.g(erasedUpperBound, "erasedUpperBound");
        if (!(typeAttr instanceof a)) {
            return new n2(d3.f291136h, erasedUpperBound);
        }
        a aVarB = (a) typeAttr;
        if (!aVarB.f262273c) {
            aVarB = aVarB.b(c.f262277d);
        }
        int iOrdinal = aVarB.f262272b.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2) {
                return new n2(d3.f291134f, erasedUpperBound);
            }
            throw new oh5.j();
        }
        if (!parameter.r().f291139e) {
            return new n2(d3.f291134f, ak5.f.e(parameter).o());
        }
        List parameters = erasedUpperBound.w0().getParameters();
        o.f(parameters, "getParameters(...)");
        return parameters.isEmpty() ^ true ? new n2(d3.f291136h, erasedUpperBound) : z2.m(parameter, aVarB);
    }
}
