package com.tencent.mm.storage;

import android.util.Base64;
import wq4.m66;

/* loaded from: classes12.dex */
public class y0 extends gl.j1 {
    public static final ht4.e0 J1 = gl.j1.initAutoDBInfo(y0.class);
    public m66 H1 = null;
    public l0 I1 = null;

    public m66 D0() {
        if (!J0()) {
            return null;
        }
        if (com.tencent.mm.sdk.platformtools.x8.M0(this.K) && com.tencent.mm.sdk.platformtools.x8.K0(this.field_content)) {
            return null;
        }
        m66 m66Var = this.H1;
        if (m66Var != null) {
            return m66Var;
        }
        this.H1 = new m66();
        boolean z16 = false;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.field_content)) {
            try {
                this.H1.parseFrom(Base64.decode(this.field_content, 0));
                z16 = true;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineInfo", "[TRACE_BIZRECCARD] getTLRecCard parseFrom content ex %s", e16.getMessage());
            }
        }
        if (!z16) {
            try {
                this.H1.parseFrom(this.K);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineInfo", "getTLRecCard parseFrom ex %s", e17.getMessage());
                this.H1 = null;
            }
        }
        return this.H1;
    }

    public boolean E0() {
        return this.field_type == 285212721;
    }

    public boolean F0() {
        return this.field_type == 318767153;
    }

    public boolean G0() {
        int i16 = this.field_type;
        return i16 == 3 || i16 == 13 || i16 == 23 || i16 == 33 || i16 == 39;
    }

    public boolean I0() {
        return this.field_type == 10100;
    }

    public boolean J0() {
        return this.field_type == 620757041;
    }

    public boolean K0() {
        int i16 = this.field_type;
        return i16 == 1 || i16 == 11 || i16 == 21 || i16 == 31 || i16 == 36 || i16 == 1107296305;
    }

    @Override // gl.j1, ht4.f0
    public ht4.e0 getDBInfo() {
        return J1;
    }

    public l0 y0() {
        l0 l0Var = this.I1;
        if (l0Var != null) {
            return l0Var;
        }
        l0 l0VarA = xi1.o.f424010a.a(this.field_content);
        this.I1 = l0VarA;
        return l0VarA;
    }
}
