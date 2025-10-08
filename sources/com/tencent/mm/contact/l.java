package com.tencent.mm.contact;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.j7;
import com.tencent.mm.app.k7;
import com.tencent.mm.feature.emoji.api.j6;
import com.tencent.mm.feature.emoji.z1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import gl.b2;
import ht4.e0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import rj.v;
import wq4.j50;
import wq4.t4;

/* loaded from: classes7.dex */
public class l extends b2 {

    /* renamed from: x2 */
    public long f61774x2;

    /* renamed from: y2 */
    public int f61775y2;

    /* renamed from: z2 */
    public static final e0 f61773z2 = b2.initAutoDBInfo(l.class);
    public static k A2 = null;
    public static j B2 = null;

    public l() {
        this.f61775y2 = 0;
        super.c2("");
        super.U1("");
        super.W1("");
        super.X1("");
        super.u1("");
        super.y1("");
        super.C1("");
        super.A1("");
        super.M1("");
        super.f2(0);
        super.g2("");
        super.Y1(0);
        super.setType(0);
        super.b2(0L);
        super.e2(0);
        super.v1(0);
        super.H1("");
        this.I = 0;
        this.Y = "";
        this.Z = 0;
        this.L = 0;
        this.M = "";
        this.N = "";
        this.P = 0;
        this.Q = 0;
        this.R = "";
        this.S = "";
        this.T = 1;
        this.H = 0;
        this.U = 0;
        this.V = "";
        this.W = "";
        this.X = "";
        this.f248405p0 = 0;
        this.f248425y0 = "";
        this.f248422x0 = "";
        this.K = 0L;
        this.f248393J = "";
        this.f248400l1 = "";
        this.f248406p1 = 0;
        this.f248414t1 = "";
        this.f248416u1 = "";
        this.f248418v1 = "";
        this.f248426y1 = "";
        this.f248415u = true;
        L1("");
        super.V1("");
        d2(0L);
        super.P1("");
        this.f248428z1 = 0;
        this.f248415u = true;
        this.f61775y2 = 0;
    }

    public static String q3(String str) {
        k kVar;
        if (str == null || str.isEmpty() || (kVar = A2) == null) {
            return str;
        }
        ((k7) kVar).getClass();
        return !((z1) ((j6) n0.c(j6.class))).da() ? str : com.tencent.mm.smiley.g.b().a(str);
    }

    @Override // gl.b2
    public void A1(String str) {
        if (x8.D0(G0(), str)) {
            return;
        }
        super.A1(str);
        n2();
    }

    public boolean A2() {
        return (getType() & 256) != 0;
    }

    public boolean B2() {
        return (8388608 & getType()) != 0;
    }

    @Override // gl.b2
    public void C1(String str) {
        if (x8.D0(I0(), str)) {
            return;
        }
        super.C1(str);
        n2();
    }

    public boolean C2() {
        return (268435456 & getType()) != 0;
    }

    public boolean D2() {
        return (128 & g1()) != 0;
    }

    public boolean E2() {
        return (getType() & 1024) == 0;
    }

    public void F2(String str) {
        if (x8.D0(this.f248426y1, str)) {
            return;
        }
        this.f248426y1 = str;
        this.f248415u = true;
        n2();
    }

    public void G2(int i16) {
        int i17 = this.f248408q1;
        boolean z16 = x8.f182599a;
        if (i17 == i16) {
            return;
        }
        this.f248408q1 = i16;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2
    public void H1(String str) {
        if (x8.D0(K0(), str)) {
            return;
        }
        super.H1(str);
        n2();
    }

    public void H2() {
        setType(getType() | 8);
    }

    public void I2(long j16) {
        if (x8.B0(this.E1, j16)) {
            return;
        }
        this.E1 = j16;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2
    public void J1(long j16) {
        if (x8.B0(getCreateTime(), j16)) {
            return;
        }
        super.J1(j16);
        n2();
    }

    public void J2() {
        setType(getType() | 4);
    }

    @Override // gl.b2
    public void K1(int i16) {
        int iL0 = L0();
        boolean z16 = x8.f182599a;
        if (iL0 == i16) {
            return;
        }
        super.K1(i16);
        n2();
    }

    public void K2(int i16, int i17) {
        int iD0 = (i16 & i17) | (D0() & (~i16));
        int iD02 = D0();
        boolean z16 = x8.f182599a;
        if (iD02 == iD0) {
            return;
        }
        super.v1(iD0);
        n2();
    }

    public void L2(long j16) {
        if (x8.B0(this.F1, j16)) {
            return;
        }
        this.F1 = j16;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2
    public void M1(String str) {
        if (x8.D0(P0(), str)) {
            return;
        }
        super.M1(str);
        n2();
    }

    public void M2(int i16) {
        int i17 = this.T;
        boolean z16 = x8.f182599a;
        if (i17 == i16) {
            return;
        }
        this.T = i16;
        this.f248415u = true;
        n2();
    }

    public void N2(int i16) {
        int i17 = this.f248406p1;
        boolean z16 = x8.f182599a;
        if (i17 == i16) {
            return;
        }
        this.f248406p1 = i16;
        this.f248415u = true;
        n2();
    }

    public void O2(String str) {
        if (x8.D0(E0(), str)) {
            return;
        }
        this.X = str;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2
    public void P1(String str) {
        if (x8.D0(Q0(), str)) {
            return;
        }
        super.P1(str);
        n2();
    }

    public void P2(int i16) {
        int i17 = this.Q;
        boolean z16 = x8.f182599a;
        if (i17 == i16) {
            return;
        }
        this.Q = i16;
        this.f248415u = true;
        n2();
    }

    public void Q2() {
        setType(getType() | 1);
    }

    public void R2(j50 j50Var) {
        j50 j50VarJ0 = J0();
        boolean z16 = (j50Var == null && j50VarJ0 == null) ? false : true;
        if (j50Var != null && j50VarJ0 != null) {
            LinkedList linkedList = j50VarJ0.f402101d;
            LinkedList linkedList2 = j50Var.f402101d;
            if (linkedList != null && linkedList2 != null && linkedList.size() > 0 && linkedList2.size() > 0 && linkedList.size() == linkedList2.size()) {
                z16 = false;
                for (int i16 = 0; i16 < linkedList.size(); i16++) {
                    if (!((t4) linkedList.get(i16)).f410450d.equals(((t4) linkedList2.get(i16)).f410450d)) {
                        z16 = true;
                    }
                }
            }
        }
        if (!z16) {
            m2.j("MicroMsg.RContact", "setContactExtraInfo not need Upate!", null);
            return;
        }
        m2.j("MicroMsg.RContact", "setContactExtraInfo need Upate!", null);
        G1(j50Var);
        n2();
    }

    @Override // gl.b2
    public String S0() {
        return v2() ? a3.f181960a.getString(R.string.bbe) : super.S0();
    }

    public void S2(String str) {
        if (x8.D0(this.Y, str)) {
            return;
        }
        this.Y = str;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2
    public void T1(byte[] bArr) {
        byte[] bArrR0 = R0();
        boolean z16 = x8.f182599a;
        if (Arrays.equals(bArrR0, bArr)) {
            return;
        }
        super.T1(bArr);
        n2();
    }

    public void T2(long j16) {
        if (x8.B0(this.K, j16)) {
            return;
        }
        this.K = j16;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2
    public void U1(String str) {
        if (x8.D0(S0(), str)) {
            return;
        }
        super.U1(str);
        n2();
    }

    public void U2(String str) {
        if (x8.D0(this.f248393J, str)) {
            return;
        }
        this.f248393J = str;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2
    public void V1(String str) {
        if (x8.D0(V0(), str)) {
            return;
        }
        super.V1(str);
        n2();
    }

    public void V2() {
        setType(getType() | 32);
    }

    @Override // gl.b2
    public void W1(String str) {
        if (x8.D0(Y0(), str)) {
            return;
        }
        super.W1(str);
        n2();
    }

    public void W2(int i16) {
        int i17 = this.H;
        boolean z16 = x8.f182599a;
        if (i17 == i16) {
            return;
        }
        this.H = i16;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2
    public void X1(String str) {
        if (x8.D0(Z0(), str)) {
            return;
        }
        super.X1(str);
        n2();
    }

    public void X2(String str) {
        if (x8.D0(this.f248414t1, str)) {
            return;
        }
        this.f248414t1 = str;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2
    public String Y0() {
        return v2() ? "YZXDWXYH" : (super.Y0() == null || super.Y0().length() < 0) ? Z0() : super.Y0();
    }

    @Override // gl.b2
    public void Y1(int i16) {
        int iC1 = c1();
        boolean z16 = x8.f182599a;
        if (iC1 == i16) {
            return;
        }
        super.Y1(i16);
        n2();
    }

    public void Y2(String str) {
        if (x8.D0(this.f248416u1, str)) {
            return;
        }
        this.f248416u1 = str;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2
    public String Z0() {
        return v2() ? "YIZHUXIAODEWEIXINYONGHU" : (super.Z0() == null || super.Z0().length() < 0) ? S0() : super.Z0();
    }

    @Override // gl.b2
    public void Z1(String str) {
        if (x8.D0(e1(), str)) {
            return;
        }
        super.Z1(str);
        n2();
    }

    public void Z2(String str) {
        if (x8.D0(this.f248418v1, str)) {
            return;
        }
        this.f248418v1 = str;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2
    public void a2(String str) {
        if (x8.D0(f1(), str)) {
            return;
        }
        super.a2(str);
        n2();
    }

    public void a3(int i16) {
        int i17 = this.U;
        boolean z16 = x8.f182599a;
        if (i17 == i16) {
            return;
        }
        this.U = i16;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2
    public void b2(long j16) {
        if (x8.B0(g1(), j16)) {
            return;
        }
        Object[] objArr = new Object[3];
        String strH1 = h1();
        if (strH1 == null) {
            strH1 = "null";
        }
        objArr[0] = strH1;
        objArr[1] = Long.valueOf(g1());
        objArr[2] = Long.valueOf(j16);
        m2.j("MicroMsg.RContact", "setUiType %s old:%s new:%s", objArr);
        super.b2(j16);
        n2();
    }

    public void b3(String str) {
        if (x8.D0(this.f248423x1, str)) {
            return;
        }
        this.f248423x1 = str;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2
    public int c1() {
        return v2() ? h2() : super.c1();
    }

    @Override // gl.b2
    public void c2(String str) {
        if (!x8.D0(h1(), str)) {
            super.c2(str);
            n2();
        }
        n3(i2());
    }

    public void c3(String str) {
        if (x8.D0(W0(), str)) {
            return;
        }
        this.W = str;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2, ht4.f0
    public void convertFrom(Cursor cursor) {
        super.convertFrom(cursor);
        this.f61774x2 = this.systemRowid;
        super.T1(null);
    }

    public void d3(String str) {
        if (x8.D0(this.f248400l1, str)) {
            return;
        }
        this.f248400l1 = str;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2
    public void e2(int i16) {
        int iL1 = l1();
        boolean z16 = x8.f182599a;
        if (iL1 == i16) {
            return;
        }
        super.e2(i16);
        n2();
    }

    public void e3(String str) {
        if (x8.D0(this.f248410r1, str)) {
            return;
        }
        this.f248410r1 = str;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2
    public void f2(int i16) {
        int iP1 = p1();
        boolean z16 = x8.f182599a;
        if (iP1 == i16) {
            return;
        }
        super.f2(i16);
        n2();
    }

    public void f3(String str) {
        if (x8.D0(this.f248412s1, str)) {
            return;
        }
        this.f248412s1 = str;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2
    public void g2(String str) {
        if (x8.D0(r1(), str)) {
            return;
        }
        super.g2(str);
        n2();
    }

    public void g3(int i16) {
        int i17 = this.I;
        boolean z16 = x8.f182599a;
        if (i17 == i16) {
            return;
        }
        this.I = i16;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2, ht4.f0
    public e0 getDBInfo() {
        return f61773z2;
    }

    public int getSource() {
        return this.f248405p0 % 1000000;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int h2() {
        /*
            r8 = this;
            java.lang.String r0 = r8.I0()
            r1 = 90
            r2 = 122(0x7a, float:1.71E-43)
            r3 = 65
            r4 = 97
            java.lang.String r5 = ""
            r6 = 0
            if (r0 == 0) goto L25
            java.lang.String r0 = r8.I0()
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L25
            java.lang.String r0 = r8.I0()
            char r0 = r0.charAt(r6)
            goto Lda
        L25:
            java.lang.String r0 = r8.G0()
            if (r0 == 0) goto L3f
            java.lang.String r0 = r8.G0()
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L3f
            java.lang.String r0 = r8.G0()
            char r0 = r0.charAt(r6)
            goto Lda
        L3f:
            boolean r0 = r8.v2()
            if (r0 == 0) goto L49
            r0 = 89
            goto Lda
        L49:
            java.lang.String r0 = super.Y0()
            if (r0 == 0) goto L63
            java.lang.String r0 = super.Y0()
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L63
            java.lang.String r0 = super.Y0()
            char r0 = r0.charAt(r6)
            goto Lda
        L63:
            java.lang.String r0 = super.Z0()
            if (r0 == 0) goto L7c
            java.lang.String r0 = super.Z0()
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L7c
            java.lang.String r0 = super.Z0()
            char r0 = r0.charAt(r6)
            goto Lda
        L7c:
            java.lang.String r0 = super.S0()
            r7 = 1
            if (r0 == 0) goto Lab
            java.lang.String r0 = super.S0()
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto Lab
            java.lang.String r0 = super.S0()
            char r0 = r0.charAt(r6)
            if (r0 < r3) goto L99
            if (r0 <= r1) goto L9d
        L99:
            if (r0 < r4) goto L9f
            if (r0 > r2) goto L9f
        L9d:
            r0 = r7
            goto La0
        L9f:
            r0 = r6
        La0:
            if (r0 == 0) goto Lab
            java.lang.String r0 = super.S0()
            char r0 = r0.charAt(r6)
            goto Lda
        Lab:
            java.lang.String r0 = r8.h1()
            if (r0 == 0) goto Ld8
            java.lang.String r0 = r8.h1()
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto Ld8
            java.lang.String r0 = r8.h1()
            char r0 = r0.charAt(r6)
            if (r0 < r3) goto Lc7
            if (r0 <= r1) goto Lcd
        Lc7:
            if (r0 < r4) goto Lcc
            if (r0 > r2) goto Lcc
            goto Lcd
        Lcc:
            r7 = r6
        Lcd:
            if (r7 == 0) goto Ld8
            java.lang.String r0 = r8.h1()
            char r0 = r0.charAt(r6)
            goto Lda
        Ld8:
            r0 = 32
        Lda:
            if (r0 < r4) goto Le2
            if (r0 > r2) goto Le2
            int r0 = r0 + (-32)
            char r0 = (char) r0
            goto Le8
        Le2:
            if (r0 < r3) goto Le6
            if (r0 <= r1) goto Le8
        Le6:
            r0 = 123(0x7b, float:1.72E-43)
        Le8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.contact.l.h2():int");
    }

    public void h3(String str) {
        if (x8.D0(this.V, str)) {
            return;
        }
        this.V = str;
        this.f248415u = true;
        n2();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long i2() {
        /*
            r3 = this;
            java.lang.String r0 = r3.h1()
            java.lang.String r1 = com.tencent.mm.storage.z2.f184811a
            if (r0 == 0) goto L20
            int r1 = r0.length()
            if (r1 > 0) goto Lf
            goto L20
        Lf:
            java.lang.String r1 = "@"
            boolean r2 = r0.contains(r1)
            if (r2 == 0) goto L28
            int r1 = r0.indexOf(r1)
            java.lang.String r0 = r0.substring(r1)
            goto L2a
        L20:
            java.lang.String r0 = "calculateReverseUserName failed"
            r1 = 0
            java.lang.String r2 = "MicroMsg.ConstantsStorage"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r1)
        L28:
            java.lang.String r0 = ""
        L2a:
            java.util.HashMap r1 = com.tencent.mm.storage.z2.f184814d
            boolean r2 = r1.containsKey(r0)
            if (r2 == 0) goto L3d
            java.lang.Object r0 = r1.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            goto L49
        L3d:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto L47
            r0 = 33554432(0x2000000, double:1.6578092E-316)
            goto L49
        L47:
            r0 = 0
        L49:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.contact.l.i2():long");
    }

    public void i3() {
        setType(getType() | 8388608);
    }

    public int j2() {
        return (int) this.f61774x2;
    }

    public void j3(int i16) {
        int i17 = this.f248405p0;
        boolean z16 = x8.f182599a;
        if (i17 == i16) {
            return;
        }
        this.f248405p0 = i16;
        this.f248415u = true;
        n2();
    }

    public String k2() {
        j jVar = B2;
        String strA = jVar != null ? ((j7) jVar).a(h1()) : null;
        return strA != null ? strA : (S0() == null || S0().length() <= 0) ? m2() : q3(S0());
    }

    public final void k3(boolean z16) {
        if (z16) {
            setType(getType() | 268435456);
        } else {
            setType(getType() & (-268435457));
        }
    }

    public String l2() {
        return (F0() == null || F0().trim().equals("")) ? k2() : q3(F0());
    }

    public void l3(int i16) {
        int type = getType();
        boolean z16 = x8.f182599a;
        if (type == i16) {
            return;
        }
        super.setType(i16);
        n2();
    }

    public String m2() {
        String strY0 = y0();
        if (!x8.K0(strY0)) {
            return strY0;
        }
        String strH1 = h1();
        if (strH1 == null) {
            strH1 = null;
        } else if (strH1.toLowerCase().endsWith("@t.qq.com")) {
            strH1 = "@" + strH1.replace("@t.qq.com", "");
        } else if (strH1.toLowerCase().endsWith("@qqim")) {
            strH1 = strH1.replace("@qqim", "");
            long jLongValue = Long.valueOf(strH1).longValue();
            if (jLongValue < 0) {
                strH1 = new v(jLongValue).toString();
            }
        } else if (d3.I4(strH1)) {
            strH1 = a3.f181960a.getString(R.string.nb8);
        } else if (strH1.toLowerCase().endsWith("@stranger")) {
            strH1 = " ";
        }
        return (strH1 == null || strH1.length() == 0) ? h1() : strH1;
    }

    public void m3(int i16) {
        int i17 = this.L;
        boolean z16 = x8.f182599a;
        if (i17 == i16) {
            return;
        }
        this.L = i16;
        this.f248415u = true;
        n2();
    }

    public final int n2() {
        int i16 = this.f61775y2 + 1;
        this.f61775y2 = i16;
        return i16;
    }

    public void n3(long j16) {
        if (x8.B0(i1(), j16)) {
            return;
        }
        d2(j16);
        n2();
    }

    public boolean o2() {
        return (l1() & 8) > 0;
    }

    public void o3(String str) {
        if (x8.D0(this.f248425y0, str)) {
            return;
        }
        this.f248425y0 = str;
        this.f248415u = true;
        n2();
    }

    public boolean p2() {
        return this.f248408q1 == 1;
    }

    public void p3(String str) {
        if (x8.D0(this.f248422x0, str)) {
            return;
        }
        this.f248422x0 = str;
        this.f248415u = true;
        n2();
    }

    public boolean q2() {
        return o2() && this.f248408q1 == 0;
    }

    public boolean r2() {
        return (getType() & 8) != 0;
    }

    public void r3() {
        setType(getType() & (-9));
    }

    public boolean s2() {
        return (32768 & getType()) != 0;
    }

    public void s3() {
        String strH1 = h1();
        Integer numValueOf = Integer.valueOf(getType());
        boolean z16 = x8.f182599a;
        m2.s("MicroMsg.RContact", "unSetContact!! user:%s oldType:%d [%s]", strH1, numValueOf, new c4());
        setType(getType() & (-2));
    }

    public void setFromType(int i16) {
        int i17 = this.Z;
        boolean z16 = x8.f182599a;
        if (i17 == i16) {
            return;
        }
        this.Z = i16;
        this.f248415u = true;
        n2();
    }

    @Override // gl.b2
    public void setType(int i16) {
        int type = getType();
        boolean z16 = x8.f182599a;
        if (type == i16) {
            return;
        }
        Object[] objArr = new Object[3];
        String strH1 = h1();
        if (strH1 == null) {
            strH1 = "null";
        }
        objArr[0] = strH1;
        objArr[1] = Integer.valueOf(getType());
        objArr[2] = Integer.valueOf(i16);
        m2.j("MicroMsg.RContact", "setType %s old:%s new:%s", objArr);
        super.setType(i16);
        n2();
    }

    public boolean t2() {
        return (getType() & 4) != 0;
    }

    @Override // gl.b2
    public void u1(String str) {
        if (x8.D0(y0(), str)) {
            return;
        }
        super.u1(str);
        n2();
    }

    public boolean u2() {
        return (getType() & 1) != 0;
    }

    public boolean v2() {
        return L0() == 1;
    }

    public boolean w2() {
        return (getType() & 64) != 0;
    }

    public boolean x2() {
        return (getType() & 32) != 0;
    }

    @Override // gl.b2
    public String y0() {
        if (v2()) {
            return "";
        }
        j jVar = B2;
        String string = null;
        if (jVar != null) {
            String strH1 = h1();
            j7 j7Var = (j7) jVar;
            HashMap map = (HashMap) j7Var.f50890b;
            if (map.containsKey(strH1)) {
                string = j7Var.f50891c.getString(((Integer) map.get(strH1)).intValue());
            }
        }
        return string == null ? super.y0() : string;
    }

    @Override // gl.b2
    public void y1(String str) {
        if (x8.D0(F0(), str)) {
            return;
        }
        super.y1(str);
        n2();
    }

    public boolean y2() {
        return d3.E4(h1()) ? C2() : D2();
    }

    public boolean z2() {
        return (getType() & 2048) != 0;
    }
}
