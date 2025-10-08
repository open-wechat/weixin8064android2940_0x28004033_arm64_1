package u2;

import java.util.List;
import q2.c1;

/* loaded from: classes12.dex */
public abstract class y {
    public static final q2.w a(q2.w wVar, di5.l lVar) {
        for (q2.w wVarN = wVar.n(); wVarN != null; wVarN = wVarN.n()) {
            if (((Boolean) lVar.invoke(wVarN)).booleanValue()) {
                return wVarN;
            }
        }
        return null;
    }

    public static final List b(q2.w wVar, List list) {
        k1.i iVarQ = wVar.q();
        int i16 = iVarQ.f285542f;
        if (i16 > 0) {
            Object[] objArr = iVarQ.f285540d;
            int i17 = 0;
            do {
                q2.w wVar2 = (q2.w) objArr[i17];
                m mVarD = d(wVar2);
                if (mVarD != null) {
                    list.add(mVarD);
                } else {
                    b(wVar2, list);
                }
                i17++;
            } while (i17 < i16);
        }
        return list;
    }

    public static final m c(q2.w wVar) {
        m mVar;
        kotlin.jvm.internal.o.g(wVar, "<this>");
        c1 c1VarG0 = wVar.f332481J.f332439i;
        while (c1VarG0 != null && !q2.p.a(c1VarG0.f332368y, 2)) {
            c1VarG0 = c1VarG0.g0();
        }
        if (c1VarG0 == null || (mVar = (m) c1VarG0.f332368y[2]) == null) {
            return null;
        }
        c1 c1VarG02 = mVar.f332453d;
        while (c1VarG02 != null) {
            while (mVar != null) {
                if (((p) ((n) mVar.f332454e)).f369089e.f369069e) {
                    return mVar;
                }
                mVar = (m) mVar.f332455f;
            }
            c1VarG02 = c1VarG02.g0();
            mVar = c1VarG02 != null ? (m) c1VarG02.f332368y[2] : null;
        }
        return null;
    }

    public static final m d(q2.w wVar) {
        m mVar;
        kotlin.jvm.internal.o.g(wVar, "<this>");
        c1 c1VarG0 = wVar.f332481J.f332439i;
        while (c1VarG0 != null && !q2.p.a(c1VarG0.f332368y, 2)) {
            c1VarG0 = c1VarG0.g0();
        }
        if (c1VarG0 == null || (mVar = (m) c1VarG0.f332368y[2]) == null) {
            return null;
        }
        c1 c1VarG02 = mVar.f332453d;
        while (c1VarG02 != null) {
            if (mVar != null) {
                return mVar;
            }
            c1VarG02 = c1VarG02.g0();
            mVar = c1VarG02 != null ? (m) c1VarG02.f332368y[2] : null;
        }
        return null;
    }
}
