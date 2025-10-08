package com.google.protobuf;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes14.dex */
public final class d4 extends e4 {

    /* renamed from: d */
    public final c2 f26620d;

    /* renamed from: e */
    public final r3[] f26621e;

    /* renamed from: f */
    public final x3[] f26622f;

    /* renamed from: g */
    public final h4[] f26623g;

    /* renamed from: h */
    public final b4[] f26624h;

    /* renamed from: i */
    public final d4[] f26625i;

    /* renamed from: m */
    public final v3 f26626m;

    public d4(c2 c2Var, d4[] d4VarArr, v3 v3Var, boolean z16) throws w3, CloneNotSupportedException {
        super(null);
        this.f26626m = v3Var;
        this.f26620d = c2Var;
        d4VarArr.clone();
        HashMap map = new HashMap();
        for (d4 d4Var : d4VarArr) {
            map.put(d4Var.getName(), d4Var);
        }
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        while (true) {
            t6 t6Var = c2Var.f26573h;
            if (i16 >= ((m6) t6Var).f26945f) {
                d4[] d4VarArr2 = new d4[arrayList.size()];
                this.f26625i = d4VarArr2;
                arrayList.toArray(d4VarArr2);
                v3Var.a(this.f26620d.g(), this);
                this.f26621e = new r3[c2Var.f26575m.size()];
                for (int i17 = 0; i17 < c2Var.f26575m.size(); i17++) {
                    this.f26621e[i17] = new r3((x0) c2Var.f26575m.get(i17), this, null, i17);
                }
                this.f26622f = new x3[c2Var.f26576n.size()];
                for (int i18 = 0; i18 < c2Var.f26576n.size(); i18++) {
                    this.f26622f[i18] = new x3((d1) c2Var.f26576n.get(i18), this, null, i18, null);
                }
                this.f26623g = new h4[c2Var.f26577o.size()];
                for (int i19 = 0; i19 < c2Var.f26577o.size(); i19++) {
                    this.f26623g[i19] = new h4((z2) c2Var.f26577o.get(i19), this, i19, null);
                }
                this.f26624h = new b4[c2Var.f26578p.size()];
                for (int i26 = 0; i26 < c2Var.f26578p.size(); i26++) {
                    this.f26624h[i26] = new b4((u1) c2Var.f26578p.get(i26), this, null, i26, true, null);
                }
                return;
            }
            int iH = ((m6) t6Var).h(i16);
            if (iH < 0 || iH >= c2Var.f26572g.size()) {
                break;
            }
            String str = (String) c2Var.f26572g.get(iH);
            d4 d4Var2 = (d4) map.get(str);
            if (d4Var2 != null) {
                arrayList.add(d4Var2);
            } else if (!z16) {
                String strValueOf = String.valueOf(str);
                throw new w3(this, strValueOf.length() != 0 ? "Invalid public dependency: ".concat(strValueOf) : new String("Invalid public dependency: "), null);
            }
            i16++;
        }
        throw new w3(this, "Invalid public dependency index.", null);
    }

    public static d4 k(c2 c2Var, d4[] d4VarArr, boolean z16) throws w3 {
        d4 d4Var = new d4(c2Var, d4VarArr, new v3(d4VarArr, z16), z16);
        for (r3 r3Var : d4Var.f26621e) {
            r3Var.k();
        }
        for (h4 h4Var : d4Var.f26623g) {
            for (f4 f4Var : h4Var.f26779g) {
                d4 d4Var2 = f4Var.f26692f;
                v3 v3Var = d4Var2.f26626m;
                m2 m2Var = f4Var.f26690d;
                String strF = m2Var.f();
                u3 u3Var = u3.TYPES_ONLY;
                e4 e4VarE = v3Var.e(strF, f4Var, u3Var);
                if (!(e4VarE instanceof r3)) {
                    String strF2 = m2Var.f();
                    StringBuilder sb6 = new StringBuilder(String.valueOf(strF2).length() + 25);
                    sb6.append('\"');
                    sb6.append(strF2);
                    sb6.append("\" is not a message type.");
                    throw new w3(f4Var, sb6.toString());
                }
                e4 e4VarE2 = d4Var2.f26626m.e(m2Var.h(), f4Var, u3Var);
                if (!(e4VarE2 instanceof r3)) {
                    String strH = m2Var.h();
                    StringBuilder sb7 = new StringBuilder(String.valueOf(strH).length() + 25);
                    sb7.append('\"');
                    sb7.append(strH);
                    sb7.append("\" is not a message type.");
                    throw new w3(f4Var, sb7.toString());
                }
            }
        }
        for (b4 b4Var : d4Var.f26624h) {
            b4.k(b4Var);
        }
        return d4Var;
    }

    public static d4 n(String[] strArr, d4[] d4VarArr) {
        byte[] bytes;
        if (strArr.length == 1) {
            bytes = strArr[0].getBytes(w6.f27265b);
        } else {
            StringBuilder sb6 = new StringBuilder();
            for (String str : strArr) {
                sb6.append(str);
            }
            bytes = sb6.toString().getBytes(w6.f27265b);
        }
        try {
            c2 c2Var = (c2) c2.f26568v.parseFrom(bytes);
            try {
                return k(c2Var, d4VarArr, true);
            } catch (w3 e16) {
                String name = c2Var.getName();
                StringBuilder sb7 = new StringBuilder(String.valueOf(name).length() + 35);
                sb7.append("Invalid embedded descriptor for \"");
                sb7.append(name);
                sb7.append("\".");
                throw new IllegalArgumentException(sb7.toString(), e16);
            }
        } catch (y6 e17) {
            throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e17);
        }
    }

    @Override // com.google.protobuf.e4
    public String getName() {
        return this.f26620d.getName();
    }

    @Override // com.google.protobuf.e4
    public d4 h() {
        return this;
    }

    @Override // com.google.protobuf.e4
    public String i() {
        return this.f26620d.getName();
    }

    @Override // com.google.protobuf.e4
    public k8 j() {
        return this.f26620d;
    }

    public List l() {
        return Collections.unmodifiableList(Arrays.asList(this.f26621e));
    }

    public c4 m() {
        return "proto3".equals(this.f26620d.i()) ? c4.PROTO3 : c4.PROTO2;
    }

    public d4(String str, r3 r3Var) {
        super(null);
        v3 v3Var = new v3(new d4[0], true);
        this.f26626m = v3Var;
        b2 builder = c2.f26567u.toBuilder();
        String strConcat = String.valueOf(r3Var.f27083e).concat(".placeholder.proto");
        strConcat.getClass();
        builder.f26500d = 1 | builder.f26500d;
        builder.f26501e = strConcat;
        builder.onChanged();
        str.getClass();
        builder.f26500d |= 2;
        builder.f26502f = str;
        builder.onChanged();
        p9 p9Var = builder.f26507n;
        x0 x0Var = r3Var.f27082d;
        if (p9Var == null) {
            x0Var.getClass();
            if ((builder.f26500d & 32) == 0) {
                builder.f26506m = new ArrayList(builder.f26506m);
                builder.f26500d |= 32;
            }
            builder.f26506m.add(x0Var);
            builder.onChanged();
        } else {
            p9Var.f(x0Var);
        }
        c2 c2VarBuildPartial = builder.buildPartial();
        if (c2VarBuildPartial.isInitialized()) {
            this.f26620d = c2VarBuildPartial;
            this.f26625i = new d4[0];
            this.f26621e = new r3[]{r3Var};
            this.f26622f = new x3[0];
            this.f26623g = new h4[0];
            this.f26624h = new b4[0];
            v3Var.a(str, this);
            v3Var.b(r3Var);
            return;
        }
        throw a.newUninitializedMessageException((k8) c2VarBuildPartial);
    }
}
