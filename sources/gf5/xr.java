package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class xr extends com.tencent.mm.protobuf.f {
    public wr A;
    public bl B;
    public xt C;
    public at D;
    public ml E;
    public int F;
    public t8 G;
    public final boolean[] H = new boolean[28];

    /* renamed from: d, reason: collision with root package name */
    public String f246179d;

    /* renamed from: e, reason: collision with root package name */
    public long f246180e;

    /* renamed from: f, reason: collision with root package name */
    public int f246181f;

    /* renamed from: g, reason: collision with root package name */
    public String f246182g;

    /* renamed from: h, reason: collision with root package name */
    public int f246183h;

    /* renamed from: i, reason: collision with root package name */
    public int f246184i;

    /* renamed from: m, reason: collision with root package name */
    public String f246185m;

    /* renamed from: n, reason: collision with root package name */
    public int f246186n;

    /* renamed from: o, reason: collision with root package name */
    public int f246187o;

    /* renamed from: p, reason: collision with root package name */
    public int f246188p;

    /* renamed from: q, reason: collision with root package name */
    public al f246189q;

    /* renamed from: r, reason: collision with root package name */
    public int f246190r;

    /* renamed from: s, reason: collision with root package name */
    public sr f246191s;

    /* renamed from: t, reason: collision with root package name */
    public int f246192t;

    /* renamed from: u, reason: collision with root package name */
    public hr f246193u;

    /* renamed from: v, reason: collision with root package name */
    public int f246194v;

    /* renamed from: w, reason: collision with root package name */
    public ca f246195w;

    /* renamed from: x, reason: collision with root package name */
    public int f246196x;

    /* renamed from: y, reason: collision with root package name */
    public String f246197y;

    /* renamed from: z, reason: collision with root package name */
    public fl f246198z;

    static {
        new xr();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public xr parseFrom(byte[] bArr) {
        return (xr) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xr)) {
            return false;
        }
        xr xrVar = (xr) fVar;
        return oy0.f.a(this.f246179d, xrVar.f246179d) && oy0.f.a(Long.valueOf(this.f246180e), Long.valueOf(xrVar.f246180e)) && oy0.f.a(Integer.valueOf(this.f246181f), Integer.valueOf(xrVar.f246181f)) && oy0.f.a(this.f246182g, xrVar.f246182g) && oy0.f.a(Integer.valueOf(this.f246183h), Integer.valueOf(xrVar.f246183h)) && oy0.f.a(Integer.valueOf(this.f246184i), Integer.valueOf(xrVar.f246184i)) && oy0.f.a(this.f246185m, xrVar.f246185m) && oy0.f.a(Integer.valueOf(this.f246186n), Integer.valueOf(xrVar.f246186n)) && oy0.f.a(Integer.valueOf(this.f246187o), Integer.valueOf(xrVar.f246187o)) && oy0.f.a(Integer.valueOf(this.f246188p), Integer.valueOf(xrVar.f246188p)) && oy0.f.a(this.f246189q, xrVar.f246189q) && oy0.f.a(Integer.valueOf(this.f246190r), Integer.valueOf(xrVar.f246190r)) && oy0.f.a(this.f246191s, xrVar.f246191s) && oy0.f.a(Integer.valueOf(this.f246192t), Integer.valueOf(xrVar.f246192t)) && oy0.f.a(this.f246193u, xrVar.f246193u) && oy0.f.a(Integer.valueOf(this.f246194v), Integer.valueOf(xrVar.f246194v)) && oy0.f.a(this.f246195w, xrVar.f246195w) && oy0.f.a(Integer.valueOf(this.f246196x), Integer.valueOf(xrVar.f246196x)) && oy0.f.a(this.f246197y, xrVar.f246197y) && oy0.f.a(this.f246198z, xrVar.f246198z) && oy0.f.a(this.A, xrVar.A) && oy0.f.a(this.B, xrVar.B) && oy0.f.a(this.C, xrVar.C) && oy0.f.a(this.D, xrVar.D) && oy0.f.a(this.E, xrVar.E) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(xrVar.F)) && oy0.f.a(this.G, xrVar.G);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xr();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.H;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246179d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.h(2, this.f246180e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f246181f);
            }
            String str2 = this.f246182g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            if (zArr[5]) {
                aVar.e(5, this.f246183h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f246184i);
            }
            String str3 = this.f246185m;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            if (zArr[8]) {
                aVar.e(8, this.f246186n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f246187o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f246188p);
            }
            al alVar = this.f246189q;
            if (alVar != null && zArr[11]) {
                aVar.i(11, alVar.computeSize());
                this.f246189q.writeFields(aVar);
            }
            if (zArr[12]) {
                aVar.e(12, this.f246190r);
            }
            sr srVar = this.f246191s;
            if (srVar != null && zArr[13]) {
                aVar.i(13, srVar.computeSize());
                this.f246191s.writeFields(aVar);
            }
            if (zArr[14]) {
                aVar.e(14, this.f246192t);
            }
            hr hrVar = this.f246193u;
            if (hrVar != null && zArr[15]) {
                aVar.i(15, hrVar.computeSize());
                this.f246193u.writeFields(aVar);
            }
            if (zArr[16]) {
                aVar.e(16, this.f246194v);
            }
            ca caVar = this.f246195w;
            if (caVar != null && zArr[17]) {
                aVar.i(17, caVar.computeSize());
                this.f246195w.writeFields(aVar);
            }
            if (zArr[18]) {
                aVar.e(18, this.f246196x);
            }
            String str4 = this.f246197y;
            if (str4 != null && zArr[19]) {
                aVar.j(19, str4);
            }
            fl flVar = this.f246198z;
            if (flVar != null && zArr[20]) {
                aVar.i(20, flVar.computeSize());
                this.f246198z.writeFields(aVar);
            }
            wr wrVar = this.A;
            if (wrVar != null && zArr[21]) {
                aVar.i(21, wrVar.computeSize());
                this.A.writeFields(aVar);
            }
            bl blVar = this.B;
            if (blVar != null && zArr[22]) {
                aVar.i(22, blVar.computeSize());
                this.B.writeFields(aVar);
            }
            xt xtVar = this.C;
            if (xtVar != null && zArr[23]) {
                aVar.i(23, xtVar.computeSize());
                this.C.writeFields(aVar);
            }
            at atVar = this.D;
            if (atVar != null && zArr[24]) {
                aVar.i(24, atVar.computeSize());
                this.D.writeFields(aVar);
            }
            ml mlVar = this.E;
            if (mlVar != null && zArr[25]) {
                aVar.i(25, mlVar.computeSize());
                this.E.writeFields(aVar);
            }
            if (zArr[26]) {
                aVar.e(26, this.F);
            }
            t8 t8Var = this.G;
            if (t8Var != null && zArr[27]) {
                aVar.i(27, t8Var.computeSize());
                this.G.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f246179d;
            if (str5 != null && zArr[1]) {
                iE = gl5.a.j(1, str5) + 0;
            }
            if (zArr[2]) {
                iE += gl5.a.h(2, this.f246180e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f246181f);
            }
            String str6 = this.f246182g;
            if (str6 != null && zArr[4]) {
                iE += gl5.a.j(4, str6);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f246183h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f246184i);
            }
            String str7 = this.f246185m;
            if (str7 != null && zArr[7]) {
                iE += gl5.a.j(7, str7);
            }
            if (zArr[8]) {
                iE += gl5.a.e(8, this.f246186n);
            }
            if (zArr[9]) {
                iE += gl5.a.e(9, this.f246187o);
            }
            if (zArr[10]) {
                iE += gl5.a.e(10, this.f246188p);
            }
            al alVar2 = this.f246189q;
            if (alVar2 != null && zArr[11]) {
                iE += gl5.a.i(11, alVar2.computeSize());
            }
            if (zArr[12]) {
                iE += gl5.a.e(12, this.f246190r);
            }
            sr srVar2 = this.f246191s;
            if (srVar2 != null && zArr[13]) {
                iE += gl5.a.i(13, srVar2.computeSize());
            }
            if (zArr[14]) {
                iE += gl5.a.e(14, this.f246192t);
            }
            hr hrVar2 = this.f246193u;
            if (hrVar2 != null && zArr[15]) {
                iE += gl5.a.i(15, hrVar2.computeSize());
            }
            if (zArr[16]) {
                iE += gl5.a.e(16, this.f246194v);
            }
            ca caVar2 = this.f246195w;
            if (caVar2 != null && zArr[17]) {
                iE += gl5.a.i(17, caVar2.computeSize());
            }
            if (zArr[18]) {
                iE += gl5.a.e(18, this.f246196x);
            }
            String str8 = this.f246197y;
            if (str8 != null && zArr[19]) {
                iE += gl5.a.j(19, str8);
            }
            fl flVar2 = this.f246198z;
            if (flVar2 != null && zArr[20]) {
                iE += gl5.a.i(20, flVar2.computeSize());
            }
            wr wrVar2 = this.A;
            if (wrVar2 != null && zArr[21]) {
                iE += gl5.a.i(21, wrVar2.computeSize());
            }
            bl blVar2 = this.B;
            if (blVar2 != null && zArr[22]) {
                iE += gl5.a.i(22, blVar2.computeSize());
            }
            xt xtVar2 = this.C;
            if (xtVar2 != null && zArr[23]) {
                iE += gl5.a.i(23, xtVar2.computeSize());
            }
            at atVar2 = this.D;
            if (atVar2 != null && zArr[24]) {
                iE += gl5.a.i(24, atVar2.computeSize());
            }
            ml mlVar2 = this.E;
            if (mlVar2 != null && zArr[25]) {
                iE += gl5.a.i(25, mlVar2.computeSize());
            }
            if (zArr[26]) {
                iE += gl5.a.e(26, this.F);
            }
            t8 t8Var2 = this.G;
            return (t8Var2 == null || !zArr[27]) ? iE : iE + gl5.a.i(27, t8Var2.computeSize());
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f246179d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246180e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246181f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246182g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246183h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246184i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f246185m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f246186n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f246187o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f246188p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    al alVar3 = new al();
                    if (bArr != null && bArr.length > 0) {
                        alVar3.parseFrom(bArr);
                    }
                    this.f246189q = alVar3;
                }
                zArr[11] = true;
                return 0;
            case 12:
                this.f246190r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    sr srVar3 = new sr();
                    if (bArr2 != null && bArr2.length > 0) {
                        srVar3.parseFrom(bArr2);
                    }
                    this.f246191s = srVar3;
                }
                zArr[13] = true;
                return 0;
            case 14:
                this.f246192t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    hr hrVar3 = new hr();
                    if (bArr3 != null && bArr3.length > 0) {
                        hrVar3.parseFrom(bArr3);
                    }
                    this.f246193u = hrVar3;
                }
                zArr[15] = true;
                return 0;
            case 16:
                this.f246194v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    ca caVar3 = new ca();
                    if (bArr4 != null && bArr4.length > 0) {
                        caVar3.parseFrom(bArr4);
                    }
                    this.f246195w = caVar3;
                }
                zArr[17] = true;
                return 0;
            case 18:
                this.f246196x = aVar3.g(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
                this.f246197y = aVar3.k(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    fl flVar3 = new fl();
                    if (bArr5 != null && bArr5.length > 0) {
                        flVar3.parseFrom(bArr5);
                    }
                    this.f246198z = flVar3;
                }
                zArr[20] = true;
                return 0;
            case 21:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    wr wrVar3 = new wr();
                    if (bArr6 != null && bArr6.length > 0) {
                        wrVar3.parseFrom(bArr6);
                    }
                    this.A = wrVar3;
                }
                zArr[21] = true;
                return 0;
            case 22:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    bl blVar3 = new bl();
                    if (bArr7 != null && bArr7.length > 0) {
                        blVar3.parseFrom(bArr7);
                    }
                    this.B = blVar3;
                }
                zArr[22] = true;
                return 0;
            case 23:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    xt xtVar3 = new xt();
                    if (bArr8 != null && bArr8.length > 0) {
                        xtVar3.parseFrom(bArr8);
                    }
                    this.C = xtVar3;
                }
                zArr[23] = true;
                return 0;
            case 24:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    at atVar3 = new at();
                    if (bArr9 != null && bArr9.length > 0) {
                        atVar3.parseFrom(bArr9);
                    }
                    this.D = atVar3;
                }
                zArr[24] = true;
                return 0;
            case 25:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    ml mlVar3 = new ml();
                    if (bArr10 != null && bArr10.length > 0) {
                        mlVar3.parseFrom(bArr10);
                    }
                    this.E = mlVar3;
                }
                zArr[25] = true;
                return 0;
            case 26:
                this.F = aVar3.g(iIntValue);
                zArr[26] = true;
                return 0;
            case 27:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    t8 t8Var3 = new t8();
                    if (bArr11 != null && bArr11.length > 0) {
                        t8Var3.parseFrom(bArr11);
                    }
                    this.G = t8Var3;
                }
                zArr[27] = true;
                return 0;
            default:
                return -1;
        }
    }
}
