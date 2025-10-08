package v55;

import com.tencent.mm.storage.i8;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class o {
    public o(kotlin.jvm.internal.i iVar) {
    }

    public final p a(i8 i8Var, w wVar) {
        String strI0 = null;
        String strV0 = i8Var != null ? i8Var.V0() : null;
        long msgId = i8Var != null ? i8Var.getMsgId() : 0L;
        long jP0 = i8Var != null ? i8Var.P0() : 0L;
        long createTime = i8Var != null ? i8Var.getCreateTime() : 0L;
        if (wVar == w.f378984i && i8Var != null) {
            strI0 = i8Var.I0();
        }
        String str = strI0;
        m mVarA = i8Var != null ? n.a(i8Var) : m.f378943p;
        if (wVar == null) {
            wVar = w.f378981f;
        }
        return new p(strV0, msgId, jP0, createTime, str, mVarA, wVar);
    }

    public final p b(i8 i8Var, w wVar, String str) {
        String strV0 = i8Var != null ? i8Var.V0() : null;
        long msgId = i8Var != null ? i8Var.getMsgId() : 0L;
        long jP0 = i8Var != null ? i8Var.P0() : 0L;
        long createTime = i8Var != null ? i8Var.getCreateTime() : 0L;
        if (wVar == w.f378984i) {
            str = i8Var != null ? i8Var.I0() : null;
        }
        m mVarA = i8Var != null ? n.a(i8Var) : m.f378943p;
        if (wVar == null) {
            wVar = w.f378981f;
        }
        return new p(strV0, msgId, jP0, createTime, str, mVarA, wVar);
    }

    public final p c(g73.f fVar, w wVar) {
        String str;
        String strM;
        String strK = null;
        String string = fVar != null ? fVar.getString(fVar.f236587d + 3) : null;
        long j16 = fVar != null ? fVar.getLong(fVar.f236587d + 0) : 0L;
        long j17 = fVar != null ? fVar.getLong(fVar.f236587d + 1) : 0L;
        long j18 = fVar != null ? fVar.getLong(fVar.f236587d + 2) : 0L;
        if (wVar != w.f378984i) {
            str = strK;
        } else {
            g73.e eVar = fVar instanceof g73.e ? (g73.e) fVar : null;
            if (eVar == null || (strM = eVar.m()) == null) {
                g73.d dVar = fVar instanceof g73.d ? (g73.d) fVar : null;
                if (dVar != null) {
                    strK = dVar.k();
                }
                str = strK;
            } else {
                str = strM;
            }
        }
        m mVarB = fVar != null ? n.b(fVar) : m.f378943p;
        if (wVar == null) {
            wVar = w.f378981f;
        }
        return new p(string, j16, j17, j18, str, mVarB, wVar);
    }

    public final p d(g73.f fVar, w wVar, String str) {
        String string = fVar != null ? fVar.getString(fVar.f236587d + 3) : null;
        long j16 = fVar != null ? fVar.getLong(fVar.f236587d + 0) : 0L;
        long j17 = fVar != null ? fVar.getLong(fVar.f236587d + 1) : 0L;
        long j18 = fVar != null ? fVar.getLong(fVar.f236587d + 2) : 0L;
        if (wVar == w.f378984i) {
            g73.e eVar = fVar instanceof g73.e ? (g73.e) fVar : null;
            if (eVar == null || (str = eVar.m()) == null) {
                g73.d dVar = fVar instanceof g73.d ? (g73.d) fVar : null;
                str = dVar != null ? dVar.k() : null;
            }
        }
        m mVarB = fVar != null ? n.b(fVar) : m.f378943p;
        if (wVar == null) {
            wVar = w.f378981f;
        }
        return new p(string, j16, j17, j18, str, mVarB, wVar);
    }

    public final p e(String str, long j16, long j17, long j18, String str2, m businessType, w wVar) {
        kotlin.jvm.internal.o.g(businessType, "businessType");
        return new p(str, j16, j17, j18, str2, businessType, wVar == null ? w.f378981f : wVar);
    }

    public final String f(String str, boolean z16) throws NumberFormatException {
        Object next;
        Object next2;
        p pVarE;
        boolean z17 = true;
        if (str != null && wk5.i0.w(str, "c2c://", false)) {
            List listA0 = wk5.n0.a0(wk5.n0.T(str, "c2c://"), new char[]{'&'}, false, 0, 6, null);
            String type = (String) listA0.get(0);
            String str2 = (String) listA0.get(1);
            String str3 = (String) listA0.get(2);
            String str4 = (String) listA0.get(3);
            String str5 = (String) listA0.get(4);
            String str6 = (String) listA0.get(5);
            String str7 = (String) listA0.get(6);
            long j16 = Long.parseLong(str4);
            long j17 = Long.parseLong(str5);
            long j18 = str6 != null ? Long.parseLong(str6) : 0L;
            m.f378935e.getClass();
            kotlin.jvm.internal.o.g(type, "type");
            Iterator it = ((ph5.h) m.f378945r).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((m) next).f378946d, type)) {
                    break;
                }
            }
            m mVar = (m) next;
            m mVar2 = mVar == null ? m.f378943p : mVar;
            v vVar = w.f378980e;
            int i16 = Integer.parseInt(str2);
            vVar.getClass();
            Iterator it5 = ((ph5.h) w.f378996x).iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it5.next();
                if (((w) next2).f378997d == i16) {
                    break;
                }
            }
            w wVar = (w) next2;
            pVarE = e(str3, j16, j17, j18, str7, mVar2, wVar == null ? w.f378981f : wVar);
        } else {
            pVarE = null;
        }
        if (pVarE == null) {
            return str;
        }
        if (pVarE.c() >= 0 && !z16) {
            z17 = false;
        }
        pVarE.f378957h = z17;
        String strE = q.e(pVarE, null, false, 3, null);
        return strE == null ? str : strE;
    }
}
