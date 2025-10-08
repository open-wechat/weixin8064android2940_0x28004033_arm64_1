package com.google.protobuf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes14.dex */
public final class r3 extends e4 {

    /* renamed from: d */
    public final x0 f27082d;

    /* renamed from: e */
    public final String f27083e;

    /* renamed from: f */
    public final d4 f27084f;

    /* renamed from: g */
    public final r3[] f27085g;

    /* renamed from: h */
    public final x3[] f27086h;

    /* renamed from: i */
    public final b4[] f27087i;

    /* renamed from: m */
    public final b4[] f27088m;

    /* renamed from: n */
    public final g4[] f27089n;

    public r3(String str) {
        String strSubstring;
        String strSubstring2;
        super(null);
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf != -1) {
            strSubstring2 = str.substring(iLastIndexOf + 1);
            strSubstring = str.substring(0, iLastIndexOf);
        } else {
            strSubstring = "";
            strSubstring2 = str;
        }
        q0 builder = x0.f27269s.toBuilder();
        strSubstring2.getClass();
        builder.f27036d |= 1;
        builder.f27037e = strSubstring2;
        builder.onChanged();
        s0 builder2 = t0.f27123i.toBuilder();
        builder2.f27092d |= 1;
        builder2.f27093e = 1;
        builder2.onChanged();
        builder2.f27092d |= 2;
        builder2.f27094f = 536870912;
        builder2.onChanged();
        t0 t0VarBuildPartial = builder2.buildPartial();
        if (!t0VarBuildPartial.isInitialized()) {
            throw a.newUninitializedMessageException((k8) t0VarBuildPartial);
        }
        p9 p9Var = builder.f27047r;
        if (p9Var == null) {
            if ((builder.f27036d & 32) == 0) {
                builder.f27046q = new ArrayList(builder.f27046q);
                builder.f27036d |= 32;
            }
            builder.f27046q.add(t0VarBuildPartial);
            builder.onChanged();
        } else {
            p9Var.f(t0VarBuildPartial);
        }
        x0 x0VarBuildPartial = builder.buildPartial();
        if (!x0VarBuildPartial.isInitialized()) {
            throw a.newUninitializedMessageException((k8) x0VarBuildPartial);
        }
        this.f27082d = x0VarBuildPartial;
        this.f27083e = str;
        this.f27085g = new r3[0];
        this.f27086h = new x3[0];
        this.f27087i = new b4[0];
        this.f27088m = new b4[0];
        this.f27089n = new g4[0];
        this.f27084f = new d4(strSubstring, this);
    }

    @Override // com.google.protobuf.e4
    public String getName() {
        return this.f27082d.getName();
    }

    @Override // com.google.protobuf.e4
    public d4 h() {
        return this.f27084f;
    }

    @Override // com.google.protobuf.e4
    public String i() {
        return this.f27083e;
    }

    @Override // com.google.protobuf.e4
    public k8 j() {
        return this.f27082d;
    }

    public final void k() {
        for (r3 r3Var : this.f27085g) {
            r3Var.k();
        }
        for (b4 b4Var : this.f27087i) {
            b4.k(b4Var);
        }
        for (b4 b4Var2 : this.f27088m) {
            b4.k(b4Var2);
        }
    }

    public b4 l(String str) {
        v3 v3Var = this.f27084f.f26626m;
        String str2 = this.f27083e;
        StringBuilder sb6 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
        sb6.append(str2);
        sb6.append('.');
        sb6.append(str);
        e4 e4VarC = v3Var.c(sb6.toString(), u3.ALL_SYMBOLS);
        if (e4VarC == null || !(e4VarC instanceof b4)) {
            return null;
        }
        return (b4) e4VarC;
    }

    public b4 m(int i16) {
        return (b4) ((HashMap) this.f27084f.f26626m.f27224d).get(new s3(this, i16));
    }

    public List n() {
        return Collections.unmodifiableList(Arrays.asList(this.f27087i));
    }

    public List o() {
        return Collections.unmodifiableList(Arrays.asList(this.f27085g));
    }

    public List p() {
        return Collections.unmodifiableList(Arrays.asList(this.f27089n));
    }

    public j2 q() {
        return this.f27082d.g();
    }

    public boolean r(int i16) {
        for (t0 t0Var : this.f27082d.f27277m) {
            if (t0Var.f27126e <= i16 && i16 < t0Var.f27127f) {
                return true;
            }
        }
        return false;
    }

    public r3(x0 x0Var, d4 d4Var, r3 r3Var, int i16) throws w3 {
        super(null);
        this.f27082d = x0Var;
        this.f27083e = i4.a(d4Var, r3Var, x0Var.getName());
        this.f27084f = d4Var;
        this.f27089n = new g4[x0Var.f()];
        for (int i17 = 0; i17 < x0Var.f(); i17++) {
            this.f27089n[i17] = new g4((t2) x0Var.f27278n.get(i17), d4Var, this, i17, null);
        }
        this.f27085g = new r3[x0Var.f27275h.size()];
        for (int i18 = 0; i18 < x0Var.f27275h.size(); i18++) {
            this.f27085g[i18] = new r3((x0) x0Var.f27275h.get(i18), d4Var, this, i18);
        }
        this.f27086h = new x3[x0Var.f27276i.size()];
        for (int i19 = 0; i19 < x0Var.f27276i.size(); i19++) {
            this.f27086h[i19] = new x3((d1) x0Var.f27276i.get(i19), d4Var, this, i19, null);
        }
        this.f27087i = new b4[x0Var.f27273f.size()];
        for (int i26 = 0; i26 < x0Var.f27273f.size(); i26++) {
            this.f27087i[i26] = new b4((u1) x0Var.f27273f.get(i26), d4Var, this, i26, false, null);
        }
        this.f27088m = new b4[x0Var.f27274g.size()];
        for (int i27 = 0; i27 < x0Var.f27274g.size(); i27++) {
            this.f27088m[i27] = new b4((u1) x0Var.f27274g.get(i27), d4Var, this, i27, true, null);
        }
        for (int i28 = 0; i28 < x0Var.f(); i28++) {
            g4 g4Var = this.f27089n[i28];
            g4Var.f26749m = new b4[g4Var.f26748i];
            g4Var.f26748i = 0;
        }
        for (int i29 = 0; i29 < x0Var.f27273f.size(); i29++) {
            b4 b4Var = this.f27087i[i29];
            g4 g4Var2 = b4Var.f26533p;
            if (g4Var2 != null) {
                b4[] b4VarArr = g4Var2.f26749m;
                int i36 = g4Var2.f26748i;
                g4Var2.f26748i = i36 + 1;
                b4VarArr[i36] = b4Var;
            }
        }
        int i37 = 0;
        for (g4 g4Var3 : this.f27089n) {
            b4[] b4VarArr2 = g4Var3.f26749m;
            if (b4VarArr2.length == 1 && b4VarArr2[0].f26529i) {
                i37++;
            } else if (i37 > 0) {
                throw new w3(this, "Synthetic oneofs must come last.");
            }
        }
        int length = this.f27089n.length;
        d4Var.f26626m.b(this);
    }
}
