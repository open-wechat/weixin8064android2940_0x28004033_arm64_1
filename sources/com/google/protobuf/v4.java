package com.google.protobuf;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public final class v4 extends u4 {

    /* renamed from: a, reason: collision with root package name */
    public static final long f27226a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f27227b = 0;

    static {
        f27226a = ib.q(u5.class.getDeclaredField("d"));
    }

    @Override // com.google.protobuf.u4
    public int a(Map.Entry entry) {
        return ((b4) entry.getKey()).f26525e.f27179f;
    }

    @Override // com.google.protobuf.u4
    public Object b(t4 t4Var, o8 o8Var, int i16) {
        q4 q4Var = (q4) t4Var;
        r3 descriptorForType = ((k8) o8Var).getDescriptorForType();
        q4Var.getClass();
        s.e.a(q4Var.f27063d.get(new o4(descriptorForType, i16)));
        return null;
    }

    @Override // com.google.protobuf.u4
    public b5 c(Object obj) {
        return (b5) ib.o(obj, f27226a);
    }

    @Override // com.google.protobuf.u4
    public b5 d(Object obj) {
        b5 b5VarC = c(obj);
        if (!b5VarC.f26538b) {
            return b5VarC;
        }
        b5 b5VarClone = b5VarC.clone();
        ib.w(obj, f27226a, b5VarClone);
        return b5VarClone;
    }

    @Override // com.google.protobuf.u4
    public boolean e(o8 o8Var) {
        return o8Var instanceof u5;
    }

    @Override // com.google.protobuf.u4
    public void f(Object obj) {
        c(obj).s();
    }

    @Override // com.google.protobuf.u4
    public Object g(l9 l9Var, Object obj, t4 t4Var, b5 b5Var, Object obj2, qa qaVar) {
        s.e.a(obj);
        throw null;
    }

    @Override // com.google.protobuf.u4
    public void h(l9 l9Var, Object obj, t4 t4Var, b5 b5Var) {
        s.e.a(obj);
        t4 t4Var2 = t4.f27159b;
        throw null;
    }

    @Override // com.google.protobuf.u4
    public void i(y yVar, Object obj, t4 t4Var, b5 b5Var) {
        s.e.a(obj);
        throw null;
    }

    @Override // com.google.protobuf.u4
    public void j(bc bcVar, Map.Entry entry) {
        b4 b4Var = (b4) entry.getKey();
        boolean zL1 = b4Var.l1();
        u1 u1Var = b4Var.f26525e;
        if (!zL1) {
            switch (b4Var.K().ordinal()) {
                case 0:
                    ((l0) bcVar).c(u1Var.f27179f, ((Double) entry.getValue()).doubleValue());
                    break;
                case 1:
                    ((l0) bcVar).g(u1Var.f27179f, ((Float) entry.getValue()).floatValue());
                    break;
                case 2:
                    ((l0) bcVar).j(u1Var.f27179f, ((Long) entry.getValue()).longValue());
                    break;
                case 3:
                    ((l0) bcVar).s(u1Var.f27179f, ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    ((l0) bcVar).i(u1Var.f27179f, ((Integer) entry.getValue()).intValue());
                    break;
                case 5:
                    ((l0) bcVar).f(u1Var.f27179f, ((Long) entry.getValue()).longValue());
                    break;
                case 6:
                    ((l0) bcVar).e(u1Var.f27179f, ((Integer) entry.getValue()).intValue());
                    break;
                case 7:
                    ((l0) bcVar).a(u1Var.f27179f, ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 8:
                    ((l0) bcVar).f26889a.O(u1Var.f27179f, (String) entry.getValue());
                    break;
                case 9:
                    int i16 = u1Var.f27179f;
                    Object value = entry.getValue();
                    l0 l0Var = (l0) bcVar;
                    l0Var.getClass();
                    k0 k0Var = l0Var.f26889a;
                    k0Var.Q(i16, 3);
                    ((o8) value).writeTo(k0Var);
                    k0Var.Q(i16, 4);
                    break;
                case 10:
                    ((l0) bcVar).f26889a.J(u1Var.f27179f, (o8) entry.getValue());
                    break;
                case 11:
                    ((l0) bcVar).b(u1Var.f27179f, (y) entry.getValue());
                    break;
                case 12:
                    ((l0) bcVar).r(u1Var.f27179f, ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    ((l0) bcVar).i(u1Var.f27179f, ((y3) entry.getValue()).f27343e.f26836f);
                    break;
                case 14:
                    ((l0) bcVar).m(u1Var.f27179f, ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    ((l0) bcVar).n(u1Var.f27179f, ((Long) entry.getValue()).longValue());
                    break;
                case 16:
                    ((l0) bcVar).o(u1Var.f27179f, ((Integer) entry.getValue()).intValue());
                    break;
                case 17:
                    ((l0) bcVar).p(u1Var.f27179f, ((Long) entry.getValue()).longValue());
                    break;
            }
        }
        int i17 = 0;
        switch (b4Var.K().ordinal()) {
            case 0:
                s9.D(u1Var.f27179f, (List) entry.getValue(), bcVar, b4Var.J1());
                break;
            case 1:
                s9.H(u1Var.f27179f, (List) entry.getValue(), bcVar, b4Var.J1());
                break;
            case 2:
                s9.K(u1Var.f27179f, (List) entry.getValue(), bcVar, b4Var.J1());
                break;
            case 3:
                s9.S(u1Var.f27179f, (List) entry.getValue(), bcVar, b4Var.J1());
                break;
            case 4:
                s9.J(u1Var.f27179f, (List) entry.getValue(), bcVar, b4Var.J1());
                break;
            case 5:
                s9.G(u1Var.f27179f, (List) entry.getValue(), bcVar, b4Var.J1());
                break;
            case 6:
                s9.F(u1Var.f27179f, (List) entry.getValue(), bcVar, b4Var.J1());
                break;
            case 7:
                s9.B(u1Var.f27179f, (List) entry.getValue(), bcVar, b4Var.J1());
                break;
            case 8:
                s9.Q(u1Var.f27179f, (List) entry.getValue(), bcVar);
                break;
            case 9:
                int i18 = u1Var.f27179f;
                List list = (List) entry.getValue();
                Class cls = s9.f27114a;
                if (list != null && !list.isEmpty()) {
                    l0 l0Var2 = (l0) bcVar;
                    l0Var2.getClass();
                    while (i17 < list.size()) {
                        o8 o8Var = (o8) list.get(i17);
                        k0 k0Var2 = l0Var2.f26889a;
                        k0Var2.Q(i18, 3);
                        o8Var.writeTo(k0Var2);
                        k0Var2.Q(i18, 4);
                        i17++;
                    }
                    break;
                }
                break;
            case 10:
                int i19 = u1Var.f27179f;
                List list2 = (List) entry.getValue();
                Class cls2 = s9.f27114a;
                if (list2 != null && !list2.isEmpty()) {
                    l0 l0Var3 = (l0) bcVar;
                    l0Var3.getClass();
                    while (i17 < list2.size()) {
                        l0Var3.f26889a.J(i19, (o8) list2.get(i17));
                        i17++;
                    }
                    break;
                }
                break;
            case 11:
                s9.C(u1Var.f27179f, (List) entry.getValue(), bcVar);
                break;
            case 12:
                s9.R(u1Var.f27179f, (List) entry.getValue(), bcVar, b4Var.J1());
                break;
            case 13:
                List list3 = (List) entry.getValue();
                ArrayList arrayList = new ArrayList();
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((y3) it.next()).f27343e.f26836f));
                }
                s9.J(u1Var.f27179f, arrayList, bcVar, b4Var.J1());
                break;
            case 14:
                s9.M(u1Var.f27179f, (List) entry.getValue(), bcVar, b4Var.J1());
                break;
            case 15:
                s9.N(u1Var.f27179f, (List) entry.getValue(), bcVar, b4Var.J1());
                break;
            case 16:
                s9.O(u1Var.f27179f, (List) entry.getValue(), bcVar, b4Var.J1());
                break;
            case 17:
                s9.P(u1Var.f27179f, (List) entry.getValue(), bcVar, b4Var.J1());
                break;
        }
    }
}
