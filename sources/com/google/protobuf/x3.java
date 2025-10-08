package com.google.protobuf;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public final class x3 extends e4 implements q6 {

    /* renamed from: d */
    public final d1 f27288d;

    /* renamed from: e */
    public final String f27289e;

    /* renamed from: f */
    public final d4 f27290f;

    /* renamed from: g */
    public final y3[] f27291g;

    /* renamed from: h */
    public final WeakHashMap f27292h;

    public x3(d1 d1Var, d4 d4Var, r3 r3Var, int i16, q3 q3Var) throws w3 {
        super(null);
        this.f27292h = new WeakHashMap();
        this.f27288d = d1Var;
        this.f27289e = i4.a(d4Var, r3Var, d1Var.getName());
        this.f27290f = d4Var;
        if (d1Var.f26615f.size() == 0) {
            throw new w3(this, "Enums must contain at least one value.");
        }
        this.f27291g = new y3[d1Var.f26615f.size()];
        for (int i17 = 0; i17 < d1Var.f26615f.size(); i17++) {
            this.f27291g[i17] = new y3((j1) d1Var.f26615f.get(i17), d4Var, this, i17, null);
        }
        d4Var.f26626m.b(this);
    }

    @Override // com.google.protobuf.e4
    public String getName() {
        return this.f27288d.getName();
    }

    @Override // com.google.protobuf.e4
    public d4 h() {
        return this.f27290f;
    }

    @Override // com.google.protobuf.e4
    public String i() {
        return this.f27289e;
    }

    @Override // com.google.protobuf.e4
    public k8 j() {
        return this.f27288d;
    }

    public y3 k(String str) {
        v3 v3Var = this.f27290f.f26626m;
        String str2 = this.f27289e;
        StringBuilder sb6 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
        sb6.append(str2);
        sb6.append('.');
        sb6.append(str);
        e4 e4VarC = v3Var.c(sb6.toString(), u3.ALL_SYMBOLS);
        if (e4VarC == null || !(e4VarC instanceof y3)) {
            return null;
        }
        return (y3) e4VarC;
    }

    @Override // com.google.protobuf.q6
    /* renamed from: l */
    public y3 findValueByNumber(int i16) {
        return (y3) ((HashMap) this.f27290f.f26626m.f27225e).get(new s3(this, i16));
    }

    public y3 m(int i16) {
        y3 y3VarFindValueByNumber = findValueByNumber(i16);
        if (y3VarFindValueByNumber != null) {
            return y3VarFindValueByNumber;
        }
        synchronized (this) {
            Integer num = new Integer(i16);
            WeakReference weakReference = (WeakReference) this.f27292h.get(num);
            if (weakReference != null) {
                y3VarFindValueByNumber = (y3) weakReference.get();
            }
            if (y3VarFindValueByNumber == null) {
                y3VarFindValueByNumber = new y3(this.f27290f, this, num, null);
                this.f27292h.put(num, new WeakReference(y3VarFindValueByNumber));
            }
        }
        return y3VarFindValueByNumber;
    }
}
