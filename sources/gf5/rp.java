package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class rp extends yf5 {
    public com.tencent.mm.protobuf.g A;
    public String B;
    public int C;
    public tp D;
    public to E;
    public np F;
    public oa0 G;
    public ra0 H;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f244063e;

    /* renamed from: f, reason: collision with root package name */
    public String f244064f;

    /* renamed from: g, reason: collision with root package name */
    public String f244065g;

    /* renamed from: h, reason: collision with root package name */
    public int f244066h;

    /* renamed from: i, reason: collision with root package name */
    public int f244067i;

    /* renamed from: m, reason: collision with root package name */
    public int f244068m;

    /* renamed from: n, reason: collision with root package name */
    public int f244069n;

    /* renamed from: o, reason: collision with root package name */
    public ao f244070o;

    /* renamed from: p, reason: collision with root package name */
    public n9 f244071p;

    /* renamed from: q, reason: collision with root package name */
    public int f244072q;

    /* renamed from: s, reason: collision with root package name */
    public yr f244074s;

    /* renamed from: t, reason: collision with root package name */
    public h8 f244075t;

    /* renamed from: u, reason: collision with root package name */
    public String f244076u;

    /* renamed from: v, reason: collision with root package name */
    public vo f244077v;

    /* renamed from: w, reason: collision with root package name */
    public op f244078w;

    /* renamed from: x, reason: collision with root package name */
    public kp f244079x;

    /* renamed from: y, reason: collision with root package name */
    public String f244080y;

    /* renamed from: z, reason: collision with root package name */
    public zh f244081z;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f244062d = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f244073r = new LinkedList();
    public final boolean[] I = new boolean[32];

    static {
        new rp();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public rp parseFrom(byte[] bArr) {
        return (rp) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rp)) {
            return false;
        }
        rp rpVar = (rp) fVar;
        return oy0.f.a(this.BaseResponse, rpVar.BaseResponse) && oy0.f.a(this.f244062d, rpVar.f244062d) && oy0.f.a(this.f244063e, rpVar.f244063e) && oy0.f.a(this.f244064f, rpVar.f244064f) && oy0.f.a(this.f244065g, rpVar.f244065g) && oy0.f.a(Integer.valueOf(this.f244066h), Integer.valueOf(rpVar.f244066h)) && oy0.f.a(Integer.valueOf(this.f244067i), Integer.valueOf(rpVar.f244067i)) && oy0.f.a(Integer.valueOf(this.f244068m), Integer.valueOf(rpVar.f244068m)) && oy0.f.a(Integer.valueOf(this.f244069n), Integer.valueOf(rpVar.f244069n)) && oy0.f.a(this.f244070o, rpVar.f244070o) && oy0.f.a(this.f244071p, rpVar.f244071p) && oy0.f.a(Integer.valueOf(this.f244072q), Integer.valueOf(rpVar.f244072q)) && oy0.f.a(this.f244073r, rpVar.f244073r) && oy0.f.a(this.f244074s, rpVar.f244074s) && oy0.f.a(this.f244075t, rpVar.f244075t) && oy0.f.a(this.f244076u, rpVar.f244076u) && oy0.f.a(this.f244077v, rpVar.f244077v) && oy0.f.a(this.f244078w, rpVar.f244078w) && oy0.f.a(this.f244079x, rpVar.f244079x) && oy0.f.a(this.f244080y, rpVar.f244080y) && oy0.f.a(this.f244081z, rpVar.f244081z) && oy0.f.a(this.A, rpVar.A) && oy0.f.a(this.B, rpVar.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(rpVar.C)) && oy0.f.a(this.D, rpVar.D) && oy0.f.a(this.E, rpVar.E) && oy0.f.a(this.F, rpVar.F) && oy0.f.a(this.G, rpVar.G) && oy0.f.a(this.H, rpVar.H);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.I[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new rp();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.I;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, this.f244062d);
            com.tencent.mm.protobuf.g gVar = this.f244063e;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            String str = this.f244064f;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            String str2 = this.f244065g;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            if (zArr[6]) {
                aVar.e(6, this.f244066h);
            }
            if (zArr[7]) {
                aVar.e(7, this.f244067i);
            }
            if (zArr[8]) {
                aVar.e(8, this.f244068m);
            }
            if (zArr[9]) {
                aVar.e(9, this.f244069n);
            }
            ao aoVar = this.f244070o;
            if (aoVar != null && zArr[10]) {
                aVar.i(10, aoVar.computeSize());
                this.f244070o.writeFields(aVar);
            }
            n9 n9Var = this.f244071p;
            if (n9Var != null && zArr[11]) {
                aVar.i(11, n9Var.computeSize());
                this.f244071p.writeFields(aVar);
            }
            if (zArr[12]) {
                aVar.e(12, this.f244072q);
            }
            aVar.g(13, 8, this.f244073r);
            yr yrVar = this.f244074s;
            if (yrVar != null && zArr[14]) {
                aVar.i(14, yrVar.computeSize());
                this.f244074s.writeFields(aVar);
            }
            h8 h8Var = this.f244075t;
            if (h8Var != null && zArr[15]) {
                aVar.i(15, h8Var.computeSize());
                this.f244075t.writeFields(aVar);
            }
            String str3 = this.f244076u;
            if (str3 != null && zArr[16]) {
                aVar.j(16, str3);
            }
            vo voVar = this.f244077v;
            if (voVar != null && zArr[17]) {
                aVar.i(17, voVar.computeSize());
                this.f244077v.writeFields(aVar);
            }
            op opVar = this.f244078w;
            if (opVar != null && zArr[18]) {
                aVar.i(18, opVar.computeSize());
                this.f244078w.writeFields(aVar);
            }
            kp kpVar = this.f244079x;
            if (kpVar != null && zArr[19]) {
                aVar.i(19, kpVar.computeSize());
                this.f244079x.writeFields(aVar);
            }
            String str4 = this.f244080y;
            if (str4 != null && zArr[20]) {
                aVar.j(20, str4);
            }
            zh zhVar = this.f244081z;
            if (zhVar != null && zArr[21]) {
                aVar.i(21, zhVar.computeSize());
                this.f244081z.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.A;
            if (gVar2 != null && zArr[22]) {
                aVar.b(22, gVar2);
            }
            String str5 = this.B;
            if (str5 != null && zArr[23]) {
                aVar.j(23, str5);
            }
            if (zArr[24]) {
                aVar.e(24, this.C);
            }
            tp tpVar = this.D;
            if (tpVar != null && zArr[25]) {
                aVar.i(25, tpVar.computeSize());
                this.D.writeFields(aVar);
            }
            to toVar = this.E;
            if (toVar != null && zArr[28]) {
                aVar.i(28, toVar.computeSize());
                this.E.writeFields(aVar);
            }
            np npVar = this.F;
            if (npVar != null && zArr[29]) {
                aVar.i(29, npVar.computeSize());
                this.F.writeFields(aVar);
            }
            oa0 oa0Var = this.G;
            if (oa0Var != null && zArr[30]) {
                aVar.i(30, oa0Var.computeSize());
                this.G.writeFields(aVar);
            }
            ra0 ra0Var = this.H;
            if (ra0Var != null && zArr[31]) {
                aVar.i(31, ra0Var.computeSize());
                this.H.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                i17 = gl5.a.i(1, kdVar2.computeSize()) + 0;
            }
            int iG = i17 + gl5.a.g(2, 8, this.f244062d);
            com.tencent.mm.protobuf.g gVar3 = this.f244063e;
            if (gVar3 != null && zArr[3]) {
                iG += gl5.a.b(3, gVar3);
            }
            String str6 = this.f244064f;
            if (str6 != null && zArr[4]) {
                iG += gl5.a.j(4, str6);
            }
            String str7 = this.f244065g;
            if (str7 != null && zArr[5]) {
                iG += gl5.a.j(5, str7);
            }
            if (zArr[6]) {
                iG += gl5.a.e(6, this.f244066h);
            }
            if (zArr[7]) {
                iG += gl5.a.e(7, this.f244067i);
            }
            if (zArr[8]) {
                iG += gl5.a.e(8, this.f244068m);
            }
            if (zArr[9]) {
                iG += gl5.a.e(9, this.f244069n);
            }
            ao aoVar2 = this.f244070o;
            if (aoVar2 != null && zArr[10]) {
                iG += gl5.a.i(10, aoVar2.computeSize());
            }
            n9 n9Var2 = this.f244071p;
            if (n9Var2 != null && zArr[11]) {
                iG += gl5.a.i(11, n9Var2.computeSize());
            }
            if (zArr[12]) {
                iG += gl5.a.e(12, this.f244072q);
            }
            int iG2 = iG + gl5.a.g(13, 8, this.f244073r);
            yr yrVar2 = this.f244074s;
            if (yrVar2 != null && zArr[14]) {
                iG2 += gl5.a.i(14, yrVar2.computeSize());
            }
            h8 h8Var2 = this.f244075t;
            if (h8Var2 != null && zArr[15]) {
                iG2 += gl5.a.i(15, h8Var2.computeSize());
            }
            String str8 = this.f244076u;
            if (str8 != null && zArr[16]) {
                iG2 += gl5.a.j(16, str8);
            }
            vo voVar2 = this.f244077v;
            if (voVar2 != null && zArr[17]) {
                iG2 += gl5.a.i(17, voVar2.computeSize());
            }
            op opVar2 = this.f244078w;
            if (opVar2 != null && zArr[18]) {
                iG2 += gl5.a.i(18, opVar2.computeSize());
            }
            kp kpVar2 = this.f244079x;
            if (kpVar2 != null && zArr[19]) {
                iG2 += gl5.a.i(19, kpVar2.computeSize());
            }
            String str9 = this.f244080y;
            if (str9 != null && zArr[20]) {
                iG2 += gl5.a.j(20, str9);
            }
            zh zhVar2 = this.f244081z;
            if (zhVar2 != null && zArr[21]) {
                iG2 += gl5.a.i(21, zhVar2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar4 = this.A;
            if (gVar4 != null && zArr[22]) {
                iG2 += gl5.a.b(22, gVar4);
            }
            String str10 = this.B;
            if (str10 != null && zArr[23]) {
                iG2 += gl5.a.j(23, str10);
            }
            if (zArr[24]) {
                iG2 += gl5.a.e(24, this.C);
            }
            tp tpVar2 = this.D;
            if (tpVar2 != null && zArr[25]) {
                iG2 += gl5.a.i(25, tpVar2.computeSize());
            }
            to toVar2 = this.E;
            if (toVar2 != null && zArr[28]) {
                iG2 += gl5.a.i(28, toVar2.computeSize());
            }
            np npVar2 = this.F;
            if (npVar2 != null && zArr[29]) {
                iG2 += gl5.a.i(29, npVar2.computeSize());
            }
            oa0 oa0Var2 = this.G;
            if (oa0Var2 != null && zArr[30]) {
                iG2 += gl5.a.i(30, oa0Var2.computeSize());
            }
            ra0 ra0Var2 = this.H;
            return (ra0Var2 == null || !zArr[31]) ? iG2 : iG2 + gl5.a.i(31, ra0Var2.computeSize());
        }
        if (i16 == 2) {
            this.f244062d.clear();
            this.f244073r.clear();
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    wq4.kd kdVar3 = new wq4.kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    this.BaseResponse = kdVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    sl slVar = new sl();
                    if (bArr2 != null && bArr2.length > 0) {
                        slVar.parseFrom(bArr2);
                    }
                    this.f244062d.add(slVar);
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f244063e = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244064f = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244065g = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244066h = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244067i = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f244068m = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f244069n = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    ao aoVar3 = new ao();
                    if (bArr3 != null && bArr3.length > 0) {
                        aoVar3.parseFrom(bArr3);
                    }
                    this.f244070o = aoVar3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    n9 n9Var3 = new n9();
                    if (bArr4 != null && bArr4.length > 0) {
                        n9Var3.parseFrom(bArr4);
                    }
                    this.f244071p = n9Var3;
                }
                zArr[11] = true;
                return 0;
            case 12:
                this.f244072q = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    sl slVar2 = new sl();
                    if (bArr5 != null && bArr5.length > 0) {
                        slVar2.parseFrom(bArr5);
                    }
                    this.f244073r.add(slVar2);
                }
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    yr yrVar3 = new yr();
                    if (bArr6 != null && bArr6.length > 0) {
                        yrVar3.parseFrom(bArr6);
                    }
                    this.f244074s = yrVar3;
                }
                zArr[14] = true;
                return 0;
            case 15:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    h8 h8Var3 = new h8();
                    if (bArr7 != null && bArr7.length > 0) {
                        h8Var3.parseFrom(bArr7);
                    }
                    this.f244075t = h8Var3;
                }
                zArr[15] = true;
                return 0;
            case 16:
                this.f244076u = aVar3.k(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    vo voVar3 = new vo();
                    if (bArr8 != null && bArr8.length > 0) {
                        voVar3.parseFrom(bArr8);
                    }
                    this.f244077v = voVar3;
                }
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    op opVar3 = new op();
                    if (bArr9 != null && bArr9.length > 0) {
                        opVar3.parseFrom(bArr9);
                    }
                    this.f244078w = opVar3;
                }
                zArr[18] = true;
                return 0;
            case 19:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    kp kpVar3 = new kp();
                    if (bArr10 != null && bArr10.length > 0) {
                        kpVar3.parseFrom(bArr10);
                    }
                    this.f244079x = kpVar3;
                }
                zArr[19] = true;
                return 0;
            case 20:
                this.f244080y = aVar3.k(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    zh zhVar3 = new zh();
                    if (bArr11 != null && bArr11.length > 0) {
                        zhVar3.parseFrom(bArr11);
                    }
                    this.f244081z = zhVar3;
                }
                zArr[21] = true;
                return 0;
            case 22:
                this.A = aVar3.d(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                this.B = aVar3.k(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                this.C = aVar3.g(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i47);
                    tp tpVar3 = new tp();
                    if (bArr12 != null && bArr12.length > 0) {
                        tpVar3.parseFrom(bArr12);
                    }
                    this.D = tpVar3;
                }
                zArr[25] = true;
                return 0;
            case 26:
            case 27:
            default:
                return -1;
            case 28:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i48);
                    to toVar3 = new to();
                    if (bArr13 != null && bArr13.length > 0) {
                        toVar3.parseFrom(bArr13);
                    }
                    this.E = toVar3;
                }
                zArr[28] = true;
                return 0;
            case 29:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i49);
                    np npVar3 = new np();
                    if (bArr14 != null && bArr14.length > 0) {
                        npVar3.parseFrom(bArr14);
                    }
                    this.F = npVar3;
                }
                zArr[29] = true;
                return 0;
            case 30:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i56 = 0; i56 < size15; i56++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i56);
                    oa0 oa0Var3 = new oa0();
                    if (bArr15 != null && bArr15.length > 0) {
                        oa0Var3.parseFrom(bArr15);
                    }
                    this.G = oa0Var3;
                }
                zArr[30] = true;
                return 0;
            case 31:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i57 = 0; i57 < size16; i57++) {
                    byte[] bArr16 = (byte[]) linkedListJ16.get(i57);
                    ra0 ra0Var3 = new ra0();
                    if (bArr16 != null && bArr16.length > 0) {
                        ra0Var3.parseFrom(bArr16);
                    }
                    this.H = ra0Var3;
                }
                zArr[31] = true;
                return 0;
        }
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.I[1] = true;
        return this;
    }
}
