package com.google.protobuf;

import java.util.HashMap;

/* loaded from: classes14.dex */
public final class y3 extends e4 implements p6 {

    /* renamed from: d */
    public final int f27342d;

    /* renamed from: e */
    public final j1 f27343e;

    /* renamed from: f */
    public final String f27344f;

    /* renamed from: g */
    public final d4 f27345g;

    /* renamed from: h */
    public final x3 f27346h;

    public y3(j1 j1Var, d4 d4Var, x3 x3Var, int i16, q3 q3Var) {
        super(null);
        this.f27342d = i16;
        this.f27343e = j1Var;
        this.f27345g = d4Var;
        this.f27346h = x3Var;
        String str = x3Var.f27289e;
        String name = j1Var.getName();
        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(name).length());
        sb6.append(str);
        sb6.append('.');
        sb6.append(name);
        this.f27344f = sb6.toString();
        d4Var.f26626m.b(this);
        v3 v3Var = d4Var.f26626m;
        v3Var.getClass();
        s3 s3Var = new s3(x3Var, j1Var.f26836f);
        HashMap map = (HashMap) v3Var.f27225e;
        y3 y3Var = (y3) map.put(s3Var, this);
        if (y3Var != null) {
            map.put(s3Var, y3Var);
        }
    }

    @Override // com.google.protobuf.e4
    public String getName() {
        return this.f27343e.getName();
    }

    @Override // com.google.protobuf.p6
    public int getNumber() {
        return this.f27343e.f26836f;
    }

    @Override // com.google.protobuf.e4
    public d4 h() {
        return this.f27345g;
    }

    @Override // com.google.protobuf.e4
    public String i() {
        return this.f27344f;
    }

    @Override // com.google.protobuf.e4
    public k8 j() {
        return this.f27343e;
    }

    public String toString() {
        return this.f27343e.getName();
    }

    public y3(d4 d4Var, x3 x3Var, Integer num, q3 q3Var) {
        super(null);
        String name = x3Var.getName();
        String strValueOf = String.valueOf(num);
        StringBuilder sb6 = new StringBuilder(String.valueOf(name).length() + 20 + strValueOf.length());
        sb6.append("UNKNOWN_ENUM_VALUE_");
        sb6.append(name);
        sb6.append("_");
        sb6.append(strValueOf);
        String string = sb6.toString();
        i1 builder = j1.f26832i.toBuilder();
        string.getClass();
        builder.f26791d |= 1;
        builder.f26792e = string;
        builder.onChanged();
        int iIntValue = num.intValue();
        builder.f26791d |= 2;
        builder.f26793f = iIntValue;
        builder.onChanged();
        j1 j1VarBuildPartial = builder.buildPartial();
        if (j1VarBuildPartial.isInitialized()) {
            this.f27342d = -1;
            this.f27343e = j1VarBuildPartial;
            this.f27345g = d4Var;
            this.f27346h = x3Var;
            String name2 = j1VarBuildPartial.getName();
            String str = x3Var.f27289e;
            StringBuilder sb7 = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(name2).length());
            sb7.append(str);
            sb7.append('.');
            sb7.append(name2);
            this.f27344f = sb7.toString();
            return;
        }
        throw a.newUninitializedMessageException((k8) j1VarBuildPartial);
    }
}
