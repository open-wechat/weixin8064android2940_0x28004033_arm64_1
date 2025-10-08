package com.google.protobuf;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes14.dex */
public class g8 implements f8 {
    @Override // com.google.protobuf.f8
    public Object a(Object obj, Object obj2) {
        d8 d8Var = (d8) obj;
        d8 d8Var2 = (d8) obj2;
        if (!d8Var.f26641a) {
            new d8(d8Var.f26645e, c8.MAP, e8.c(d8Var.e()));
        }
        ((b8) d8Var.g()).putAll(e8.c(d8Var2.e()));
        return d8Var;
    }

    @Override // com.google.protobuf.f8
    public u7 b(Object obj) {
        return ((t7) obj).f27167f;
    }

    @Override // com.google.protobuf.f8
    public Object c(Object obj) {
        ((d8) obj).f26641a = false;
        return obj;
    }

    @Override // com.google.protobuf.f8
    public int d(int i16, Object obj, Object obj2) {
        int iR = 0;
        if (obj != null) {
            Map mapE = ((d8) obj).e();
            t7 t7Var = (t7) obj2;
            if (!mapE.isEmpty()) {
                for (Map.Entry entry : mapE.entrySet()) {
                    int iP = k0.p(i16);
                    int iA = v7.a(t7Var.f27167f, entry.getKey(), entry.getValue());
                    iR += iP + k0.r(iA) + iA;
                }
            }
        }
        return iR;
    }

    @Override // com.google.protobuf.f8
    public Map e(Object obj) {
        return ((d8) obj).g();
    }

    @Override // com.google.protobuf.f8
    public Object f(Object obj) {
        return new d8((t7) obj, c8.MAP, new LinkedHashMap());
    }

    @Override // com.google.protobuf.f8
    public Map g(Object obj) {
        return ((d8) obj).e();
    }

    @Override // com.google.protobuf.f8
    public boolean h(Object obj) {
        return !((d8) obj).f26641a;
    }
}
