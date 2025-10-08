package com.google.protobuf;

import java.util.Map;

/* loaded from: classes14.dex */
public class h8 implements f8 {
    @Override // com.google.protobuf.f8
    public Object a(Object obj, Object obj2) {
        e8 e8VarF = (e8) obj;
        e8 e8Var = (e8) obj2;
        if (!e8Var.isEmpty()) {
            if (!e8VarF.f26679d) {
                e8VarF = e8VarF.f();
            }
            e8VarF.d();
            if (!e8Var.isEmpty()) {
                e8VarF.putAll(e8Var);
            }
        }
        return e8VarF;
    }

    @Override // com.google.protobuf.f8
    public u7 b(Object obj) {
        return ((v7) obj).f27228a;
    }

    @Override // com.google.protobuf.f8
    public Object c(Object obj) {
        ((e8) obj).f26679d = false;
        return obj;
    }

    @Override // com.google.protobuf.f8
    public int d(int i16, Object obj, Object obj2) {
        e8 e8Var = (e8) obj;
        v7 v7Var = (v7) obj2;
        int iR = 0;
        if (!e8Var.isEmpty()) {
            for (Map.Entry entry : e8Var.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                v7Var.getClass();
                int iP = k0.p(i16);
                int iA = v7.a(v7Var.f27228a, key, value);
                iR += iP + k0.r(iA) + iA;
            }
        }
        return iR;
    }

    @Override // com.google.protobuf.f8
    public Map e(Object obj) {
        return (e8) obj;
    }

    @Override // com.google.protobuf.f8
    public Object f(Object obj) {
        return e8.f26678e.f();
    }

    @Override // com.google.protobuf.f8
    public Map g(Object obj) {
        return (e8) obj;
    }

    @Override // com.google.protobuf.f8
    public boolean h(Object obj) {
        return !((e8) obj).f26679d;
    }
}
