package vv2;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class y0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f386896d;

    /* renamed from: e, reason: collision with root package name */
    public int f386897e;

    /* renamed from: f, reason: collision with root package name */
    public String f386898f;

    /* renamed from: g, reason: collision with root package name */
    public String f386899g;

    /* renamed from: h, reason: collision with root package name */
    public String f386900h;

    /* renamed from: i, reason: collision with root package name */
    public m3 f386901i;

    /* renamed from: m, reason: collision with root package name */
    public z5 f386902m;

    /* renamed from: n, reason: collision with root package name */
    public w3 f386903n;

    /* renamed from: o, reason: collision with root package name */
    public x3 f386904o;

    /* renamed from: p, reason: collision with root package name */
    public s1 f386905p;

    /* renamed from: q, reason: collision with root package name */
    public k4 f386906q;

    /* renamed from: r, reason: collision with root package name */
    public m1 f386907r;

    /* renamed from: s, reason: collision with root package name */
    public x f386908s;

    /* renamed from: t, reason: collision with root package name */
    public e4 f386909t;

    /* renamed from: u, reason: collision with root package name */
    public v4 f386910u;

    /* renamed from: v, reason: collision with root package name */
    public w f386911v;

    /* renamed from: w, reason: collision with root package name */
    public w f386912w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) fVar;
        return oy0.f.a(Integer.valueOf(this.f386896d), Integer.valueOf(y0Var.f386896d)) && oy0.f.a(Integer.valueOf(this.f386897e), Integer.valueOf(y0Var.f386897e)) && oy0.f.a(this.f386898f, y0Var.f386898f) && oy0.f.a(this.f386899g, y0Var.f386899g) && oy0.f.a(this.f386900h, y0Var.f386900h) && oy0.f.a(this.f386901i, y0Var.f386901i) && oy0.f.a(this.f386902m, y0Var.f386902m) && oy0.f.a(this.f386903n, y0Var.f386903n) && oy0.f.a(this.f386904o, y0Var.f386904o) && oy0.f.a(this.f386905p, y0Var.f386905p) && oy0.f.a(this.f386906q, y0Var.f386906q) && oy0.f.a(this.f386907r, y0Var.f386907r) && oy0.f.a(this.f386908s, y0Var.f386908s) && oy0.f.a(this.f386909t, y0Var.f386909t) && oy0.f.a(this.f386910u, y0Var.f386910u) && oy0.f.a(this.f386911v, y0Var.f386911v) && oy0.f.a(this.f386912w, y0Var.f386912w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386896d);
            aVar.e(2, this.f386897e);
            String str = this.f386898f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f386899g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f386900h;
            if (str3 != null) {
                aVar.j(17, str3);
            }
            m3 m3Var = this.f386901i;
            if (m3Var != null) {
                aVar.i(5, m3Var.computeSize());
                this.f386901i.writeFields(aVar);
            }
            z5 z5Var = this.f386902m;
            if (z5Var != null) {
                aVar.i(6, z5Var.computeSize());
                this.f386902m.writeFields(aVar);
            }
            w3 w3Var = this.f386903n;
            if (w3Var != null) {
                aVar.i(7, w3Var.computeSize());
                this.f386903n.writeFields(aVar);
            }
            x3 x3Var = this.f386904o;
            if (x3Var != null) {
                aVar.i(8, x3Var.computeSize());
                this.f386904o.writeFields(aVar);
            }
            s1 s1Var = this.f386905p;
            if (s1Var != null) {
                aVar.i(9, s1Var.computeSize());
                this.f386905p.writeFields(aVar);
            }
            k4 k4Var = this.f386906q;
            if (k4Var != null) {
                aVar.i(10, k4Var.computeSize());
                this.f386906q.writeFields(aVar);
            }
            m1 m1Var = this.f386907r;
            if (m1Var != null) {
                aVar.i(11, m1Var.computeSize());
                this.f386907r.writeFields(aVar);
            }
            x xVar = this.f386908s;
            if (xVar != null) {
                aVar.i(12, xVar.computeSize());
                this.f386908s.writeFields(aVar);
            }
            e4 e4Var = this.f386909t;
            if (e4Var != null) {
                aVar.i(13, e4Var.computeSize());
                this.f386909t.writeFields(aVar);
            }
            v4 v4Var = this.f386910u;
            if (v4Var != null) {
                aVar.i(14, v4Var.computeSize());
                this.f386910u.writeFields(aVar);
            }
            w wVar = this.f386911v;
            if (wVar != null) {
                aVar.i(15, wVar.computeSize());
                this.f386911v.writeFields(aVar);
            }
            w wVar2 = this.f386912w;
            if (wVar2 != null) {
                aVar.i(16, wVar2.computeSize());
                this.f386912w.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f386896d) + 0 + gl5.a.e(2, this.f386897e);
            String str4 = this.f386898f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            String str5 = this.f386899g;
            if (str5 != null) {
                iE += gl5.a.j(4, str5);
            }
            String str6 = this.f386900h;
            if (str6 != null) {
                iE += gl5.a.j(17, str6);
            }
            m3 m3Var2 = this.f386901i;
            if (m3Var2 != null) {
                iE += gl5.a.i(5, m3Var2.computeSize());
            }
            z5 z5Var2 = this.f386902m;
            if (z5Var2 != null) {
                iE += gl5.a.i(6, z5Var2.computeSize());
            }
            w3 w3Var2 = this.f386903n;
            if (w3Var2 != null) {
                iE += gl5.a.i(7, w3Var2.computeSize());
            }
            x3 x3Var2 = this.f386904o;
            if (x3Var2 != null) {
                iE += gl5.a.i(8, x3Var2.computeSize());
            }
            s1 s1Var2 = this.f386905p;
            if (s1Var2 != null) {
                iE += gl5.a.i(9, s1Var2.computeSize());
            }
            k4 k4Var2 = this.f386906q;
            if (k4Var2 != null) {
                iE += gl5.a.i(10, k4Var2.computeSize());
            }
            m1 m1Var2 = this.f386907r;
            if (m1Var2 != null) {
                iE += gl5.a.i(11, m1Var2.computeSize());
            }
            x xVar2 = this.f386908s;
            if (xVar2 != null) {
                iE += gl5.a.i(12, xVar2.computeSize());
            }
            e4 e4Var2 = this.f386909t;
            if (e4Var2 != null) {
                iE += gl5.a.i(13, e4Var2.computeSize());
            }
            v4 v4Var2 = this.f386910u;
            if (v4Var2 != null) {
                iE += gl5.a.i(14, v4Var2.computeSize());
            }
            w wVar3 = this.f386911v;
            if (wVar3 != null) {
                iE += gl5.a.i(15, wVar3.computeSize());
            }
            w wVar4 = this.f386912w;
            return wVar4 != null ? iE + gl5.a.i(16, wVar4.computeSize()) : iE;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        y0 y0Var = (y0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                y0Var.f386896d = aVar3.g(iIntValue);
                return 0;
            case 2:
                y0Var.f386897e = aVar3.g(iIntValue);
                return 0;
            case 3:
                y0Var.f386898f = aVar3.k(iIntValue);
                return 0;
            case 4:
                y0Var.f386899g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    m3 m3Var3 = new m3();
                    if (bArr != null && bArr.length > 0) {
                        m3Var3.parseFrom(bArr);
                    }
                    y0Var.f386901i = m3Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    z5 z5Var3 = new z5();
                    if (bArr2 != null && bArr2.length > 0) {
                        z5Var3.parseFrom(bArr2);
                    }
                    y0Var.f386902m = z5Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    w3 w3Var3 = new w3();
                    if (bArr3 != null && bArr3.length > 0) {
                        w3Var3.parseFrom(bArr3);
                    }
                    y0Var.f386903n = w3Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    x3 x3Var3 = new x3();
                    if (bArr4 != null && bArr4.length > 0) {
                        x3Var3.parseFrom(bArr4);
                    }
                    y0Var.f386904o = x3Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    s1 s1Var3 = new s1();
                    if (bArr5 != null && bArr5.length > 0) {
                        s1Var3.parseFrom(bArr5);
                    }
                    y0Var.f386905p = s1Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    k4 k4Var3 = new k4();
                    if (bArr6 != null && bArr6.length > 0) {
                        k4Var3.parseFrom(bArr6);
                    }
                    y0Var.f386906q = k4Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    m1 m1Var3 = new m1();
                    if (bArr7 != null && bArr7.length > 0) {
                        m1Var3.parseFrom(bArr7);
                    }
                    y0Var.f386907r = m1Var3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    x xVar3 = new x();
                    if (bArr8 != null && bArr8.length > 0) {
                        xVar3.parseFrom(bArr8);
                    }
                    y0Var.f386908s = xVar3;
                }
                return 0;
            case 13:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    e4 e4Var3 = new e4();
                    if (bArr9 != null && bArr9.length > 0) {
                        e4Var3.parseFrom(bArr9);
                    }
                    y0Var.f386909t = e4Var3;
                }
                return 0;
            case 14:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    v4 v4Var3 = new v4();
                    if (bArr10 != null && bArr10.length > 0) {
                        v4Var3.parseFrom(bArr10);
                    }
                    y0Var.f386910u = v4Var3;
                }
                return 0;
            case 15:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    w wVar5 = new w();
                    if (bArr11 != null && bArr11.length > 0) {
                        wVar5.parseFrom(bArr11);
                    }
                    y0Var.f386911v = wVar5;
                }
                return 0;
            case 16:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i46);
                    w wVar6 = new w();
                    if (bArr12 != null && bArr12.length > 0) {
                        wVar6.parseFrom(bArr12);
                    }
                    y0Var.f386912w = wVar6;
                }
                return 0;
            case 17:
                y0Var.f386900h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
