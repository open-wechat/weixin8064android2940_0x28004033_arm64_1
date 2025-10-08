package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class wg4 extends df5 {
    public j43 A;
    public final LinkedList B = new LinkedList();
    public hd3 C;
    public lh1 D;

    /* renamed from: d, reason: collision with root package name */
    public rq0 f413359d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413360e;

    /* renamed from: f, reason: collision with root package name */
    public long f413361f;

    /* renamed from: g, reason: collision with root package name */
    public float f413362g;

    /* renamed from: h, reason: collision with root package name */
    public float f413363h;

    /* renamed from: i, reason: collision with root package name */
    public int f413364i;

    /* renamed from: m, reason: collision with root package name */
    public String f413365m;

    /* renamed from: n, reason: collision with root package name */
    public String f413366n;

    /* renamed from: o, reason: collision with root package name */
    public int f413367o;

    /* renamed from: p, reason: collision with root package name */
    public String f413368p;

    /* renamed from: q, reason: collision with root package name */
    public hm2 f413369q;

    /* renamed from: r, reason: collision with root package name */
    public sr0 f413370r;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413371s;

    /* renamed from: t, reason: collision with root package name */
    public is0 f413372t;

    /* renamed from: u, reason: collision with root package name */
    public String f413373u;

    /* renamed from: v, reason: collision with root package name */
    public String f413374v;

    /* renamed from: w, reason: collision with root package name */
    public n41 f413375w;

    /* renamed from: x, reason: collision with root package name */
    public String f413376x;

    /* renamed from: y, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413377y;

    /* renamed from: z, reason: collision with root package name */
    public h56 f413378z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wg4)) {
            return false;
        }
        wg4 wg4Var = (wg4) fVar;
        return oy0.f.a(this.BaseRequest, wg4Var.BaseRequest) && oy0.f.a(this.f413359d, wg4Var.f413359d) && oy0.f.a(this.f413360e, wg4Var.f413360e) && oy0.f.a(Long.valueOf(this.f413361f), Long.valueOf(wg4Var.f413361f)) && oy0.f.a(Float.valueOf(this.f413362g), Float.valueOf(wg4Var.f413362g)) && oy0.f.a(Float.valueOf(this.f413363h), Float.valueOf(wg4Var.f413363h)) && oy0.f.a(Integer.valueOf(this.f413364i), Integer.valueOf(wg4Var.f413364i)) && oy0.f.a(this.f413365m, wg4Var.f413365m) && oy0.f.a(this.f413366n, wg4Var.f413366n) && oy0.f.a(Integer.valueOf(this.f413367o), Integer.valueOf(wg4Var.f413367o)) && oy0.f.a(this.f413368p, wg4Var.f413368p) && oy0.f.a(this.f413369q, wg4Var.f413369q) && oy0.f.a(this.f413370r, wg4Var.f413370r) && oy0.f.a(this.f413371s, wg4Var.f413371s) && oy0.f.a(this.f413372t, wg4Var.f413372t) && oy0.f.a(this.f413373u, wg4Var.f413373u) && oy0.f.a(this.f413374v, wg4Var.f413374v) && oy0.f.a(this.f413375w, wg4Var.f413375w) && oy0.f.a(this.f413376x, wg4Var.f413376x) && oy0.f.a(this.f413377y, wg4Var.f413377y) && oy0.f.a(this.f413378z, wg4Var.f413378z) && oy0.f.a(this.A, wg4Var.A) && oy0.f.a(this.B, wg4Var.B) && oy0.f.a(this.C, wg4Var.C) && oy0.f.a(this.D, wg4Var.D);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.B;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            rq0 rq0Var = this.f413359d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f413359d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f413360e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.h(4, this.f413361f);
            aVar.d(6, this.f413362g);
            aVar.d(7, this.f413363h);
            aVar.e(5, this.f413364i);
            String str = this.f413365m;
            if (str != null) {
                aVar.j(8, str);
            }
            String str2 = this.f413366n;
            if (str2 != null) {
                aVar.j(9, str2);
            }
            aVar.e(10, this.f413367o);
            String str3 = this.f413368p;
            if (str3 != null) {
                aVar.j(11, str3);
            }
            hm2 hm2Var = this.f413369q;
            if (hm2Var != null) {
                aVar.i(12, hm2Var.computeSize());
                this.f413369q.writeFields(aVar);
            }
            sr0 sr0Var = this.f413370r;
            if (sr0Var != null) {
                aVar.i(13, sr0Var.computeSize());
                this.f413370r.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f413371s;
            if (gVar2 != null) {
                aVar.b(14, gVar2);
            }
            is0 is0Var = this.f413372t;
            if (is0Var != null) {
                aVar.i(15, is0Var.computeSize());
                this.f413372t.writeFields(aVar);
            }
            String str4 = this.f413373u;
            if (str4 != null) {
                aVar.j(16, str4);
            }
            String str5 = this.f413374v;
            if (str5 != null) {
                aVar.j(17, str5);
            }
            n41 n41Var = this.f413375w;
            if (n41Var != null) {
                aVar.i(18, n41Var.computeSize());
                this.f413375w.writeFields(aVar);
            }
            String str6 = this.f413376x;
            if (str6 != null) {
                aVar.j(19, str6);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f413377y;
            if (gVar3 != null) {
                aVar.b(20, gVar3);
            }
            h56 h56Var = this.f413378z;
            if (h56Var != null) {
                aVar.i(21, h56Var.computeSize());
                this.f413378z.writeFields(aVar);
            }
            j43 j43Var = this.A;
            if (j43Var != null) {
                aVar.i(22, j43Var.computeSize());
                this.A.writeFields(aVar);
            }
            aVar.g(23, 8, linkedList);
            hd3 hd3Var = this.C;
            if (hd3Var != null) {
                aVar.i(24, hd3Var.computeSize());
                this.C.writeFields(aVar);
            }
            lh1 lh1Var = this.D;
            if (lh1Var != null) {
                aVar.i(25, lh1Var.computeSize());
                this.D.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            rq0 rq0Var2 = this.f413359d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar4 = this.f413360e;
            if (gVar4 != null) {
                i17 += gl5.a.b(3, gVar4);
            }
            int iH = i17 + gl5.a.h(4, this.f413361f) + gl5.a.d(6, this.f413362g) + gl5.a.d(7, this.f413363h) + gl5.a.e(5, this.f413364i);
            String str7 = this.f413365m;
            if (str7 != null) {
                iH += gl5.a.j(8, str7);
            }
            String str8 = this.f413366n;
            if (str8 != null) {
                iH += gl5.a.j(9, str8);
            }
            int iE = iH + gl5.a.e(10, this.f413367o);
            String str9 = this.f413368p;
            if (str9 != null) {
                iE += gl5.a.j(11, str9);
            }
            hm2 hm2Var2 = this.f413369q;
            if (hm2Var2 != null) {
                iE += gl5.a.i(12, hm2Var2.computeSize());
            }
            sr0 sr0Var2 = this.f413370r;
            if (sr0Var2 != null) {
                iE += gl5.a.i(13, sr0Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar5 = this.f413371s;
            if (gVar5 != null) {
                iE += gl5.a.b(14, gVar5);
            }
            is0 is0Var2 = this.f413372t;
            if (is0Var2 != null) {
                iE += gl5.a.i(15, is0Var2.computeSize());
            }
            String str10 = this.f413373u;
            if (str10 != null) {
                iE += gl5.a.j(16, str10);
            }
            String str11 = this.f413374v;
            if (str11 != null) {
                iE += gl5.a.j(17, str11);
            }
            n41 n41Var2 = this.f413375w;
            if (n41Var2 != null) {
                iE += gl5.a.i(18, n41Var2.computeSize());
            }
            String str12 = this.f413376x;
            if (str12 != null) {
                iE += gl5.a.j(19, str12);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f413377y;
            if (gVar6 != null) {
                iE += gl5.a.b(20, gVar6);
            }
            h56 h56Var2 = this.f413378z;
            if (h56Var2 != null) {
                iE += gl5.a.i(21, h56Var2.computeSize());
            }
            j43 j43Var2 = this.A;
            if (j43Var2 != null) {
                iE += gl5.a.i(22, j43Var2.computeSize());
            }
            int iG = iE + gl5.a.g(23, 8, linkedList);
            hd3 hd3Var2 = this.C;
            if (hd3Var2 != null) {
                iG += gl5.a.i(24, hd3Var2.computeSize());
            }
            lh1 lh1Var2 = this.D;
            return lh1Var2 != null ? iG + gl5.a.i(25, lh1Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        wg4 wg4Var = (wg4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    wg4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    rq0 rq0Var3 = new rq0();
                    if (bArr3 != null && bArr3.length > 0) {
                        rq0Var3.parseFrom(bArr3);
                    }
                    wg4Var.f413359d = rq0Var3;
                }
                return 0;
            case 3:
                wg4Var.f413360e = aVar3.d(iIntValue);
                return 0;
            case 4:
                wg4Var.f413361f = aVar3.i(iIntValue);
                return 0;
            case 5:
                wg4Var.f413364i = aVar3.g(iIntValue);
                return 0;
            case 6:
                wg4Var.f413362g = aVar3.f(iIntValue);
                return 0;
            case 7:
                wg4Var.f413363h = aVar3.f(iIntValue);
                return 0;
            case 8:
                wg4Var.f413365m = aVar3.k(iIntValue);
                return 0;
            case 9:
                wg4Var.f413366n = aVar3.k(iIntValue);
                return 0;
            case 10:
                wg4Var.f413367o = aVar3.g(iIntValue);
                return 0;
            case 11:
                wg4Var.f413368p = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    hm2 hm2Var3 = new hm2();
                    if (bArr4 != null && bArr4.length > 0) {
                        hm2Var3.parseFrom(bArr4);
                    }
                    wg4Var.f413369q = hm2Var3;
                }
                return 0;
            case 13:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    sr0 sr0Var3 = new sr0();
                    if (bArr5 != null && bArr5.length > 0) {
                        sr0Var3.parseFrom(bArr5);
                    }
                    wg4Var.f413370r = sr0Var3;
                }
                return 0;
            case 14:
                wg4Var.f413371s = aVar3.d(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    is0 is0Var3 = new is0();
                    if (bArr6 != null && bArr6.length > 0) {
                        is0Var3.parseFrom(bArr6);
                    }
                    wg4Var.f413372t = is0Var3;
                }
                return 0;
            case 16:
                wg4Var.f413373u = aVar3.k(iIntValue);
                return 0;
            case 17:
                wg4Var.f413374v = aVar3.k(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    n41 n41Var3 = new n41();
                    if (bArr7 != null && bArr7.length > 0) {
                        n41Var3.parseFrom(bArr7);
                    }
                    wg4Var.f413375w = n41Var3;
                }
                return 0;
            case 19:
                wg4Var.f413376x = aVar3.k(iIntValue);
                return 0;
            case 20:
                wg4Var.f413377y = aVar3.d(iIntValue);
                return 0;
            case 21:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    h56 h56Var3 = new h56();
                    if (bArr8 != null && bArr8.length > 0) {
                        h56Var3.parseFrom(bArr8);
                    }
                    wg4Var.f413378z = h56Var3;
                }
                return 0;
            case 22:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    j43 j43Var3 = new j43();
                    if (bArr9 != null && bArr9.length > 0) {
                        j43Var3.parseFrom(bArr9);
                    }
                    wg4Var.A = j43Var3;
                }
                return 0;
            case 23:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    u06 u06Var = new u06();
                    if (bArr10 != null && bArr10.length > 0) {
                        u06Var.parseFrom(bArr10);
                    }
                    wg4Var.B.add(u06Var);
                }
                return 0;
            case 24:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    hd3 hd3Var3 = new hd3();
                    if (bArr11 != null && bArr11.length > 0) {
                        hd3Var3.parseFrom(bArr11);
                    }
                    wg4Var.C = hd3Var3;
                }
                return 0;
            case 25:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i46);
                    lh1 lh1Var3 = new lh1();
                    if (bArr12 != null && bArr12.length > 0) {
                        lh1Var3.parseFrom(bArr12);
                    }
                    wg4Var.D = lh1Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
