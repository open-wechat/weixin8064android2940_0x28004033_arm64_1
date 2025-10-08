package com.google.protobuf;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public final class w4 extends u4 {
    @Override // com.google.protobuf.u4
    public int a(Map.Entry entry) {
        return ((j5) entry.getKey()).f26852e;
    }

    @Override // com.google.protobuf.u4
    public Object b(t4 t4Var, o8 o8Var, int i16) {
        t4Var.getClass();
        return (k5) t4Var.f27161a.get(new s4(o8Var, i16));
    }

    @Override // com.google.protobuf.u4
    public b5 c(Object obj) {
        s.e.a(obj);
        throw null;
    }

    @Override // com.google.protobuf.u4
    public b5 d(Object obj) {
        s.e.a(obj);
        throw null;
    }

    @Override // com.google.protobuf.u4
    public boolean e(o8 o8Var) {
        return false;
    }

    @Override // com.google.protobuf.u4
    public void f(Object obj) {
        s.e.a(obj);
        throw null;
    }

    @Override // com.google.protobuf.u4
    public Object g(l9 l9Var, Object obj, t4 t4Var, b5 b5Var, Object obj2, qa qaVar) {
        Object objValueOf;
        Object objJ;
        ArrayList arrayList;
        k5 k5Var = (k5) obj;
        j5 j5Var = k5Var.f26880c;
        int i16 = j5Var.f26852e;
        boolean z16 = j5Var.f26854g;
        ub ubVar = j5Var.f26853f;
        if (z16 && j5Var.f26855h) {
            switch (ubVar.ordinal()) {
                case 0:
                    arrayList = new ArrayList();
                    l9Var.t(arrayList);
                    break;
                case 1:
                    arrayList = new ArrayList();
                    l9Var.q(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    l9Var.B(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    l9Var.A(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    l9Var.m(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    l9Var.G(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    l9Var.n(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    l9Var.f(arrayList);
                    break;
                case 8:
                case 9:
                case 10:
                case 11:
                default:
                    String strValueOf = String.valueOf(j5Var.f26853f);
                    StringBuilder sb6 = new StringBuilder(strValueOf.length() + 23);
                    sb6.append("Type cannot be packed: ");
                    sb6.append(strValueOf);
                    throw new IllegalStateException(sb6.toString());
                case 12:
                    arrayList = new ArrayList();
                    l9Var.H(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    l9Var.C(arrayList);
                    q6 q6Var = j5Var.f26851d;
                    Class cls = s9.f27114a;
                    if (q6Var != null) {
                        int size = arrayList.size();
                        int i17 = 0;
                        for (int i18 = 0; i18 < size; i18++) {
                            int iIntValue = ((Integer) arrayList.get(i18)).intValue();
                            if (q6Var.findValueByNumber(iIntValue) != null) {
                                if (i18 != i17) {
                                    arrayList.set(i17, Integer.valueOf(iIntValue));
                                }
                                i17++;
                            } else {
                                obj2 = s9.A(i16, iIntValue, obj2, qaVar);
                            }
                        }
                        if (i17 != size) {
                            arrayList.subList(i17, size).clear();
                            break;
                        }
                    }
                    break;
                case 14:
                    arrayList = new ArrayList();
                    l9Var.w(arrayList);
                    break;
                case 15:
                    arrayList = new ArrayList();
                    l9Var.l(arrayList);
                    break;
                case 16:
                    arrayList = new ArrayList();
                    l9Var.i(arrayList);
                    break;
                case 17:
                    arrayList = new ArrayList();
                    l9Var.a(arrayList);
                    break;
            }
            b5Var.v(j5Var, arrayList);
        } else {
            if (ubVar != ub.f27211m) {
                int iOrdinal = ubVar.ordinal();
                o8 o8Var = k5Var.f26879b;
                switch (iOrdinal) {
                    case 0:
                        objValueOf = Double.valueOf(l9Var.readDouble());
                        break;
                    case 1:
                        objValueOf = Float.valueOf(l9Var.readFloat());
                        break;
                    case 2:
                        objValueOf = Long.valueOf(l9Var.u());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(l9Var.j());
                        break;
                    case 4:
                        objValueOf = Integer.valueOf(l9Var.F());
                        break;
                    case 5:
                        objValueOf = Long.valueOf(l9Var.v());
                        break;
                    case 6:
                        objValueOf = Integer.valueOf(l9Var.J());
                        break;
                    case 7:
                        objValueOf = Boolean.valueOf(l9Var.y());
                        break;
                    case 8:
                        objValueOf = l9Var.L();
                        break;
                    case 9:
                        objValueOf = l9Var.D(o8Var.getClass(), t4Var);
                        break;
                    case 10:
                        objValueOf = l9Var.I(o8Var.getClass(), t4Var);
                        break;
                    case 11:
                        objValueOf = l9Var.h();
                        break;
                    case 12:
                        objValueOf = Integer.valueOf(l9Var.c());
                        break;
                    case 13:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 14:
                        objValueOf = Integer.valueOf(l9Var.N());
                        break;
                    case 15:
                        objValueOf = Long.valueOf(l9Var.b());
                        break;
                    case 16:
                        objValueOf = Integer.valueOf(l9Var.e());
                        break;
                    case 17:
                        objValueOf = Long.valueOf(l9Var.K());
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                int iF = l9Var.F();
                if (j5Var.f26851d.findValueByNumber(iF) == null) {
                    return s9.A(i16, iF, obj2, qaVar);
                }
                objValueOf = Integer.valueOf(iF);
            }
            if (j5Var.f26854g) {
                b5Var.a(j5Var, objValueOf);
            } else {
                int iOrdinal2 = j5Var.f26853f.ordinal();
                if ((iOrdinal2 == 9 || iOrdinal2 == 10) && (objJ = b5Var.j(j5Var)) != null) {
                    objValueOf = w6.c(objJ, objValueOf);
                }
                b5Var.v(j5Var, objValueOf);
            }
        }
        return obj2;
    }

    @Override // com.google.protobuf.u4
    public void h(l9 l9Var, Object obj, t4 t4Var, b5 b5Var) {
        k5 k5Var = (k5) obj;
        b5Var.v(k5Var.f26880c, l9Var.I(k5Var.f26879b.getClass(), t4Var));
    }

    @Override // com.google.protobuf.u4
    public void i(y yVar, Object obj, t4 t4Var, b5 b5Var) throws y6 {
        k5 k5Var = (k5) obj;
        o8 o8VarBuildPartial = k5Var.f26879b.newBuilderForType().buildPartial();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(yVar.q());
        if (!byteBufferWrap.hasArray()) {
            throw new IllegalArgumentException("Direct buffers not yet supported");
        }
        m mVar = new m(byteBufferWrap, true);
        h9 h9Var = h9.f26782c;
        h9Var.getClass();
        h9Var.a(o8VarBuildPartial.getClass()).h(o8VarBuildPartial, mVar, t4Var);
        b5Var.v(k5Var.f26880c, o8VarBuildPartial);
        if (mVar.o() != Integer.MAX_VALUE) {
            throw y6.a();
        }
    }

    @Override // com.google.protobuf.u4
    public void j(bc bcVar, Map.Entry entry) {
        j5 j5Var = (j5) entry.getKey();
        boolean z16 = j5Var.f26854g;
        ub ubVar = j5Var.f26853f;
        int i16 = j5Var.f26852e;
        if (z16) {
            int iOrdinal = ubVar.ordinal();
            boolean z17 = j5Var.f26855h;
            switch (iOrdinal) {
                case 0:
                    s9.D(i16, (List) entry.getValue(), bcVar, z17);
                    break;
                case 1:
                    s9.H(i16, (List) entry.getValue(), bcVar, z17);
                    break;
                case 2:
                    s9.K(i16, (List) entry.getValue(), bcVar, z17);
                    break;
                case 3:
                    s9.S(i16, (List) entry.getValue(), bcVar, z17);
                    break;
                case 4:
                    s9.J(i16, (List) entry.getValue(), bcVar, z17);
                    break;
                case 5:
                    s9.G(i16, (List) entry.getValue(), bcVar, z17);
                    break;
                case 6:
                    s9.F(i16, (List) entry.getValue(), bcVar, z17);
                    break;
                case 7:
                    s9.B(i16, (List) entry.getValue(), bcVar, z17);
                    break;
                case 8:
                    s9.Q(i16, (List) entry.getValue(), bcVar);
                    break;
                case 9:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        s9.I(i16, (List) entry.getValue(), bcVar, h9.f26782c.a(list.get(0).getClass()));
                        break;
                    }
                    break;
                case 10:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        s9.L(i16, (List) entry.getValue(), bcVar, h9.f26782c.a(list2.get(0).getClass()));
                        break;
                    }
                    break;
                case 11:
                    s9.C(i16, (List) entry.getValue(), bcVar);
                    break;
                case 12:
                    s9.R(i16, (List) entry.getValue(), bcVar, z17);
                    break;
                case 13:
                    s9.J(i16, (List) entry.getValue(), bcVar, z17);
                    break;
                case 14:
                    s9.M(i16, (List) entry.getValue(), bcVar, z17);
                    break;
                case 15:
                    s9.N(i16, (List) entry.getValue(), bcVar, z17);
                    break;
                case 16:
                    s9.O(i16, (List) entry.getValue(), bcVar, z17);
                    break;
                case 17:
                    s9.P(i16, (List) entry.getValue(), bcVar, z17);
                    break;
            }
        }
        switch (ubVar.ordinal()) {
            case 0:
                ((l0) bcVar).c(i16, ((Double) entry.getValue()).doubleValue());
                break;
            case 1:
                ((l0) bcVar).g(i16, ((Float) entry.getValue()).floatValue());
                break;
            case 2:
                ((l0) bcVar).j(i16, ((Long) entry.getValue()).longValue());
                break;
            case 3:
                ((l0) bcVar).s(i16, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                ((l0) bcVar).i(i16, ((Integer) entry.getValue()).intValue());
                break;
            case 5:
                ((l0) bcVar).f(i16, ((Long) entry.getValue()).longValue());
                break;
            case 6:
                ((l0) bcVar).e(i16, ((Integer) entry.getValue()).intValue());
                break;
            case 7:
                ((l0) bcVar).a(i16, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 8:
                ((l0) bcVar).f26889a.O(i16, (String) entry.getValue());
                break;
            case 9:
                ((l0) bcVar).h(i16, entry.getValue(), h9.f26782c.a(entry.getValue().getClass()));
                break;
            case 10:
                ((l0) bcVar).k(i16, entry.getValue(), h9.f26782c.a(entry.getValue().getClass()));
                break;
            case 11:
                ((l0) bcVar).b(i16, (y) entry.getValue());
                break;
            case 12:
                ((l0) bcVar).r(i16, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                ((l0) bcVar).i(i16, ((Integer) entry.getValue()).intValue());
                break;
            case 14:
                ((l0) bcVar).m(i16, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                ((l0) bcVar).n(i16, ((Long) entry.getValue()).longValue());
                break;
            case 16:
                ((l0) bcVar).o(i16, ((Integer) entry.getValue()).intValue());
                break;
            case 17:
                ((l0) bcVar).p(i16, ((Long) entry.getValue()).longValue());
                break;
        }
    }
}
