package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes14.dex */
public final class y8 implements q9 {

    /* renamed from: a, reason: collision with root package name */
    public final o8 f27358a;

    /* renamed from: b, reason: collision with root package name */
    public final qa f27359b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f27360c;

    /* renamed from: d, reason: collision with root package name */
    public final u4 f27361d;

    public y8(qa qaVar, u4 u4Var, o8 o8Var) {
        this.f27359b = qaVar;
        this.f27360c = u4Var.e(o8Var);
        this.f27361d = u4Var;
        this.f27358a = o8Var;
    }

    @Override // com.google.protobuf.q9
    public void a(Object obj, Object obj2) {
        s9.y(this.f27359b, obj, obj2);
        if (this.f27360c) {
            u4 u4Var = this.f27361d;
            b5 b5VarC = u4Var.c(obj2);
            if (b5VarC.f26537a.isEmpty()) {
                return;
            }
            u4Var.d(obj).t(b5VarC);
        }
    }

    @Override // com.google.protobuf.q9
    public void b(Object obj, bc bcVar) {
        Iterator itR = this.f27361d.c(obj).r();
        while (itR.hasNext()) {
            Map.Entry entry = (Map.Entry) itR.next();
            a5 a5Var = (a5) entry.getKey();
            if (a5Var.s0() != vb.MESSAGE || a5Var.l1() || a5Var.J1()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof b7) {
                a5Var.getNumber();
                s.e.a(((b7) entry).f26542d.getValue());
                throw null;
            }
            ((l0) bcVar).l(a5Var.getNumber(), entry.getValue());
        }
        ((ya) this.f27359b).getClass();
        xa xaVar = ((n5) obj).unknownFields;
        xaVar.getClass();
        bcVar.getClass();
        for (int i16 = 0; i16 < xaVar.f27323a; i16++) {
            ((l0) bcVar).l(xaVar.f27324b[i16] >>> 3, xaVar.f27325c[i16]);
        }
    }

    @Override // com.google.protobuf.q9
    public final boolean c(Object obj) {
        return this.f27361d.c(obj).o();
    }

    @Override // com.google.protobuf.q9
    public void d(Object obj, byte[] bArr, int i16, int i17, j jVar) {
        n5 n5Var = (n5) obj;
        if (n5Var.unknownFields == xa.f27322f) {
            n5Var.unknownFields = new xa();
        }
        s.e.a(obj);
        throw null;
    }

    @Override // com.google.protobuf.q9
    public void e(Object obj) {
        ((ya) this.f27359b).getClass();
        ((n5) obj).unknownFields.f27327e = false;
        this.f27361d.f(obj);
    }

    @Override // com.google.protobuf.q9
    public boolean equals(Object obj, Object obj2) {
        qa qaVar = this.f27359b;
        ((ya) qaVar).getClass();
        xa xaVar = ((n5) obj).unknownFields;
        ((ya) qaVar).getClass();
        if (!xaVar.equals(((n5) obj2).unknownFields)) {
            return false;
        }
        if (!this.f27360c) {
            return true;
        }
        u4 u4Var = this.f27361d;
        return u4Var.c(obj).equals(u4Var.c(obj2));
    }

    @Override // com.google.protobuf.q9
    public int f(Object obj) {
        ((ya) this.f27359b).getClass();
        xa xaVar = ((n5) obj).unknownFields;
        int iP = xaVar.f27326d;
        if (iP == -1) {
            iP = 0;
            for (int i16 = 0; i16 < xaVar.f27323a; i16++) {
                iP += (k0.p(1) * 2) + k0.q(2, xaVar.f27324b[i16] >>> 3) + k0.c(3, (y) xaVar.f27325c[i16]);
            }
            xaVar.f27326d = iP;
        }
        int i17 = iP + 0;
        return this.f27360c ? i17 + this.f27361d.c(obj).k() : i17;
    }

    @Override // com.google.protobuf.q9
    public Object g() {
        return this.f27358a.newBuilderForType().buildPartial();
    }

    @Override // com.google.protobuf.q9
    public void h(Object obj, l9 l9Var, t4 t4Var) {
        qa qaVar = this.f27359b;
        ((ya) qaVar).getClass();
        n5 n5Var = (n5) obj;
        xa xaVar = n5Var.unknownFields;
        if (xaVar == xa.f27322f) {
            xaVar = new xa();
            n5Var.unknownFields = xaVar;
        }
        xa xaVar2 = xaVar;
        u4 u4Var = this.f27361d;
        b5 b5VarD = u4Var.d(obj);
        while (l9Var.o() != Integer.MAX_VALUE && i(l9Var, t4Var, u4Var, b5VarD, qaVar, xaVar2)) {
            try {
            } finally {
                qaVar.c(obj, xaVar2);
            }
        }
    }

    @Override // com.google.protobuf.q9
    public int hashCode(Object obj) {
        ((ya) this.f27359b).getClass();
        int iHashCode = ((n5) obj).unknownFields.hashCode();
        return this.f27360c ? (iHashCode * 53) + this.f27361d.c(obj).hashCode() : iHashCode;
    }

    public final boolean i(l9 l9Var, t4 t4Var, u4 u4Var, b5 b5Var, qa qaVar, Object obj) throws y6 {
        int tag = l9Var.getTag();
        o8 o8Var = this.f27358a;
        if (tag != 11) {
            if ((tag & 7) != 2) {
                return l9Var.r();
            }
            Object objB = u4Var.b(t4Var, o8Var, tag >>> 3);
            if (objB == null) {
                return qaVar.a(obj, l9Var);
            }
            u4Var.h(l9Var, objB, t4Var, b5Var);
            return true;
        }
        Object objB2 = null;
        int iC = 0;
        y yVarH = null;
        while (l9Var.o() != Integer.MAX_VALUE) {
            int tag2 = l9Var.getTag();
            if (tag2 == 16) {
                iC = l9Var.c();
                objB2 = u4Var.b(t4Var, o8Var, iC);
            } else if (tag2 == 26) {
                if (objB2 != null) {
                    u4Var.h(l9Var, objB2, t4Var, b5Var);
                } else {
                    yVarH = l9Var.h();
                }
            } else if (!l9Var.r()) {
                break;
            }
        }
        if (l9Var.getTag() != 12) {
            throw y6.a();
        }
        if (yVarH != null) {
            if (objB2 != null) {
                u4Var.i(yVarH, objB2, t4Var, b5Var);
            } else {
                ((ya) qaVar).getClass();
                ((xa) obj).d((iC << 3) | 2, yVarH);
            }
        }
        return true;
    }
}
