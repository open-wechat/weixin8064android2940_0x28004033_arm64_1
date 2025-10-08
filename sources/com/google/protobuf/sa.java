package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes14.dex */
public final class sa implements n8 {

    /* renamed from: d */
    public Map f27118d;

    /* renamed from: e */
    public int f27119e;

    /* renamed from: f */
    public ta f27120f;

    public sa a(int i16, ua uaVar) {
        if (i16 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        if (this.f27120f != null && this.f27119e == i16) {
            this.f27120f = null;
            this.f27119e = 0;
        }
        if (this.f27118d.isEmpty()) {
            this.f27118d = new TreeMap();
        }
        this.f27118d.put(Integer.valueOf(i16), uaVar);
        return this;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    /* renamed from: b */
    public wa build() {
        wa waVar;
        c(0);
        if (this.f27118d.isEmpty()) {
            waVar = wa.f27267e;
        } else {
            waVar = new wa(Collections.unmodifiableMap(this.f27118d), Collections.unmodifiableMap(((TreeMap) this.f27118d).descendingMap()));
        }
        this.f27118d = null;
        return waVar;
    }

    @Override // com.google.protobuf.n8, com.google.protobuf.j8
    public o8 buildPartial() {
        return build();
    }

    public final ta c(int i16) {
        ta taVar = this.f27120f;
        if (taVar != null) {
            int i17 = this.f27119e;
            if (i16 == i17) {
                return taVar;
            }
            a(i17, taVar.a());
        }
        if (i16 == 0) {
            return null;
        }
        ua uaVar = (ua) this.f27118d.get(Integer.valueOf(i16));
        this.f27119e = i16;
        ta taVar2 = new ta();
        taVar2.f27174a = new ua(null);
        this.f27120f = taVar2;
        if (uaVar != null) {
            taVar2.b(uaVar);
        }
        return this.f27120f;
    }

    public Object clone() {
        c(0);
        Map mapUnmodifiableMap = Collections.unmodifiableMap(((TreeMap) this.f27118d).descendingMap());
        sa saVarB = wa.b();
        saVarB.f(new wa(this.f27118d, mapUnmodifiableMap));
        return saVarB;
    }

    public sa d(int i16, ua uaVar) {
        if (i16 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        if (i16 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        if (i16 == this.f27119e || this.f27118d.containsKey(Integer.valueOf(i16))) {
            c(i16).b(uaVar);
        } else {
            a(i16, uaVar);
        }
        return this;
    }

    public boolean e(int i16, d0 d0Var) throws x6 {
        int i17 = i16 >>> 3;
        int i18 = i16 & 7;
        if (i18 == 0) {
            ta taVarC = c(i17);
            long jU = d0Var.u();
            ua uaVar = taVarC.f27174a;
            if (uaVar.f27202a == null) {
                uaVar.f27202a = new ArrayList();
            }
            taVarC.f27174a.f27202a.add(Long.valueOf(jU));
            return true;
        }
        if (i18 == 1) {
            ta taVarC2 = c(i17);
            long jQ = d0Var.q();
            ua uaVar2 = taVarC2.f27174a;
            if (uaVar2.f27204c == null) {
                uaVar2.f27204c = new ArrayList();
            }
            taVarC2.f27174a.f27204c.add(Long.valueOf(jQ));
            return true;
        }
        if (i18 == 2) {
            ta taVarC3 = c(i17);
            y yVarM = d0Var.m();
            ua uaVar3 = taVarC3.f27174a;
            if (uaVar3.f27205d == null) {
                uaVar3.f27205d = new ArrayList();
            }
            taVarC3.f27174a.f27205d.add(yVarM);
            return true;
        }
        if (i18 == 3) {
            sa saVarB = wa.b();
            d0Var.s(i17, saVarB, q4.f27062e);
            ta taVarC4 = c(i17);
            wa waVarBuild = saVarB.build();
            ua uaVar4 = taVarC4.f27174a;
            if (uaVar4.f27206e == null) {
                uaVar4.f27206e = new ArrayList();
            }
            taVarC4.f27174a.f27206e.add(waVarBuild);
            return true;
        }
        if (i18 == 4) {
            return false;
        }
        if (i18 != 5) {
            throw y6.d();
        }
        ta taVarC5 = c(i17);
        int iP = d0Var.p();
        ua uaVar5 = taVarC5.f27174a;
        if (uaVar5.f27203b == null) {
            uaVar5.f27203b = new ArrayList();
        }
        taVarC5.f27174a.f27203b.add(Integer.valueOf(iP));
        return true;
    }

    public sa f(wa waVar) {
        if (waVar != wa.f27267e) {
            for (Map.Entry entry : waVar.f27268d.entrySet()) {
                d(((Integer) entry.getKey()).intValue(), (ua) entry.getValue());
            }
        }
        return this;
    }

    public sa g(int i16, int i17) {
        if (i16 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        ta taVarC = c(i16);
        long j16 = i17;
        ua uaVar = taVarC.f27174a;
        if (uaVar.f27202a == null) {
            uaVar.f27202a = new ArrayList();
        }
        taVarC.f27174a.f27202a.add(Long.valueOf(j16));
        return this;
    }

    @Override // com.google.protobuf.n8
    public n8 mergeFrom(d0 d0Var, t4 t4Var) {
        int iF;
        do {
            iF = d0Var.F();
            if (iF == 0) {
                break;
            }
        } while (e(iF, d0Var));
        return this;
    }

    @Override // com.google.protobuf.n8
    public n8 mergeFrom(o8 o8Var) {
        if (o8Var instanceof wa) {
            f((wa) o8Var);
            return this;
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
