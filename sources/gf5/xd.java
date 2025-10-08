package gf5;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class xd extends com.tencent.mm.protobuf.f {
    public int A;
    public String B;
    public int C;
    public boolean D;
    public cd E;
    public int G;
    public int H;
    public int I;

    /* renamed from: J */
    public int f246108J;
    public String K;
    public int M;
    public String N;
    public boolean P;
    public String Q;
    public String R;
    public ld S;
    public String T;
    public String U;
    public rc V;
    public int W;
    public String X;
    public com.tencent.mm.protobuf.g Y;
    public int Z;

    /* renamed from: d */
    public int f246109d;

    /* renamed from: e */
    public int f246110e;

    /* renamed from: f */
    public String f246111f;

    /* renamed from: g */
    public String f246112g;

    /* renamed from: h */
    public String f246113h;

    /* renamed from: i */
    public String f246114i;

    /* renamed from: m */
    public String f246116m;

    /* renamed from: n */
    public hd f246117n;

    /* renamed from: o */
    public uc f246118o;

    /* renamed from: p */
    public id f246119p;

    /* renamed from: p0 */
    public boolean f246120p0;

    /* renamed from: q */
    public sd f246121q;

    /* renamed from: r */
    public int f246122r;

    /* renamed from: s */
    public int f246123s;

    /* renamed from: t */
    public int f246124t;

    /* renamed from: u */
    public String f246125u;

    /* renamed from: v */
    public String f246126v;

    /* renamed from: w */
    public com.tencent.mm.protobuf.g f246127w;

    /* renamed from: x */
    public zd f246128x;

    /* renamed from: x0 */
    public int f246129x0;

    /* renamed from: y */
    public String f246130y;

    /* renamed from: y0 */
    public boolean f246131y0;

    /* renamed from: z */
    public int f246132z;
    public final LinkedList F = new LinkedList();
    public final LinkedList L = new LinkedList();

    /* renamed from: l1 */
    public final boolean[] f246115l1 = new boolean[54];

    static {
        new xd();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public xd parseFrom(byte[] bArr) {
        return (xd) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xd)) {
            return false;
        }
        xd xdVar = (xd) fVar;
        return oy0.f.a(Integer.valueOf(this.f246109d), Integer.valueOf(xdVar.f246109d)) && oy0.f.a(Integer.valueOf(this.f246110e), Integer.valueOf(xdVar.f246110e)) && oy0.f.a(this.f246111f, xdVar.f246111f) && oy0.f.a(this.f246112g, xdVar.f246112g) && oy0.f.a(this.f246113h, xdVar.f246113h) && oy0.f.a(this.f246114i, xdVar.f246114i) && oy0.f.a(this.f246116m, xdVar.f246116m) && oy0.f.a(this.f246117n, xdVar.f246117n) && oy0.f.a(this.f246118o, xdVar.f246118o) && oy0.f.a(this.f246119p, xdVar.f246119p) && oy0.f.a(this.f246121q, xdVar.f246121q) && oy0.f.a(Integer.valueOf(this.f246122r), Integer.valueOf(xdVar.f246122r)) && oy0.f.a(Integer.valueOf(this.f246123s), Integer.valueOf(xdVar.f246123s)) && oy0.f.a(Integer.valueOf(this.f246124t), Integer.valueOf(xdVar.f246124t)) && oy0.f.a(this.f246125u, xdVar.f246125u) && oy0.f.a(this.f246126v, xdVar.f246126v) && oy0.f.a(this.f246127w, xdVar.f246127w) && oy0.f.a(this.f246128x, xdVar.f246128x) && oy0.f.a(this.f246130y, xdVar.f246130y) && oy0.f.a(Integer.valueOf(this.f246132z), Integer.valueOf(xdVar.f246132z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(xdVar.A)) && oy0.f.a(this.B, xdVar.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(xdVar.C)) && oy0.f.a(Boolean.valueOf(this.D), Boolean.valueOf(xdVar.D)) && oy0.f.a(this.E, xdVar.E) && oy0.f.a(this.F, xdVar.F) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(xdVar.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(xdVar.H)) && oy0.f.a(Integer.valueOf(this.I), Integer.valueOf(xdVar.I)) && oy0.f.a(Integer.valueOf(this.f246108J), Integer.valueOf(xdVar.f246108J)) && oy0.f.a(this.K, xdVar.K) && oy0.f.a(this.L, xdVar.L) && oy0.f.a(Integer.valueOf(this.M), Integer.valueOf(xdVar.M)) && oy0.f.a(this.N, xdVar.N) && oy0.f.a(Boolean.valueOf(this.P), Boolean.valueOf(xdVar.P)) && oy0.f.a(this.Q, xdVar.Q) && oy0.f.a(this.R, xdVar.R) && oy0.f.a(this.S, xdVar.S) && oy0.f.a(this.T, xdVar.T) && oy0.f.a(this.U, xdVar.U) && oy0.f.a(this.V, xdVar.V) && oy0.f.a(Integer.valueOf(this.W), Integer.valueOf(xdVar.W)) && oy0.f.a(this.X, xdVar.X) && oy0.f.a(this.Y, xdVar.Y) && oy0.f.a(Integer.valueOf(this.Z), Integer.valueOf(xdVar.Z)) && oy0.f.a(Boolean.valueOf(this.f246120p0), Boolean.valueOf(xdVar.f246120p0)) && oy0.f.a(Integer.valueOf(this.f246129x0), Integer.valueOf(xdVar.f246129x0)) && oy0.f.a(Boolean.valueOf(this.f246131y0), Boolean.valueOf(xdVar.f246131y0));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xd();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246115l1;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.f(1, this.f246109d);
            }
            if (zArr[2]) {
                aVar.f(2, this.f246110e);
            }
            String str = this.f246111f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f246112g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f246113h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            String str4 = this.f246114i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            String str5 = this.f246116m;
            if (str5 != null && zArr[7]) {
                aVar.j(7, str5);
            }
            hd hdVar = this.f246117n;
            if (hdVar != null && zArr[8]) {
                aVar.i(8, hdVar.computeSize());
                this.f246117n.writeFields(aVar);
            }
            uc ucVar = this.f246118o;
            if (ucVar != null && zArr[9]) {
                aVar.i(9, ucVar.computeSize());
                this.f246118o.writeFields(aVar);
            }
            id idVar = this.f246119p;
            if (idVar != null && zArr[10]) {
                aVar.i(10, idVar.computeSize());
                this.f246119p.writeFields(aVar);
            }
            sd sdVar = this.f246121q;
            if (sdVar != null && zArr[11]) {
                aVar.i(11, sdVar.computeSize());
                this.f246121q.writeFields(aVar);
            }
            if (zArr[12]) {
                aVar.f(12, this.f246122r);
            }
            if (zArr[13]) {
                aVar.f(13, this.f246123s);
            }
            if (zArr[14]) {
                aVar.f(14, this.f246124t);
            }
            String str6 = this.f246125u;
            if (str6 != null && zArr[15]) {
                aVar.j(15, str6);
            }
            String str7 = this.f246126v;
            if (str7 != null && zArr[16]) {
                aVar.j(16, str7);
            }
            com.tencent.mm.protobuf.g gVar = this.f246127w;
            if (gVar != null && zArr[17]) {
                aVar.b(17, gVar);
            }
            zd zdVar = this.f246128x;
            if (zdVar != null && zArr[18]) {
                aVar.i(18, zdVar.computeSize());
                this.f246128x.writeFields(aVar);
            }
            String str8 = this.f246130y;
            if (str8 != null && zArr[19]) {
                aVar.j(19, str8);
            }
            if (zArr[20]) {
                aVar.f(20, this.f246132z);
            }
            if (zArr[21]) {
                aVar.f(21, this.A);
            }
            String str9 = this.B;
            if (str9 != null && zArr[22]) {
                aVar.j(22, str9);
            }
            if (zArr[23]) {
                aVar.f(23, this.C);
            }
            if (zArr[24]) {
                aVar.a(24, this.D);
            }
            cd cdVar = this.E;
            if (cdVar != null && zArr[25]) {
                aVar.i(25, cdVar.computeSize());
                this.E.writeFields(aVar);
            }
            aVar.g(26, 8, this.F);
            if (zArr[27]) {
                aVar.f(27, this.G);
            }
            if (zArr[28]) {
                aVar.f(28, this.H);
            }
            if (zArr[29]) {
                aVar.f(29, this.I);
            }
            if (zArr[30]) {
                aVar.f(30, this.f246108J);
            }
            String str10 = this.K;
            if (str10 != null && zArr[31]) {
                aVar.j(31, str10);
            }
            aVar.g(32, 2, this.L);
            if (zArr[33]) {
                aVar.f(33, this.M);
            }
            String str11 = this.N;
            if (str11 != null && zArr[34]) {
                aVar.j(34, str11);
            }
            if (zArr[37]) {
                aVar.a(37, this.P);
            }
            String str12 = this.Q;
            if (str12 != null && zArr[39]) {
                aVar.j(39, str12);
            }
            String str13 = this.R;
            if (str13 != null && zArr[40]) {
                aVar.j(40, str13);
            }
            ld ldVar = this.S;
            if (ldVar != null && zArr[41]) {
                aVar.i(41, ldVar.computeSize());
                this.S.writeFields(aVar);
            }
            String str14 = this.T;
            if (str14 != null && zArr[42]) {
                aVar.j(42, str14);
            }
            String str15 = this.U;
            if (str15 != null && zArr[43]) {
                aVar.j(43, str15);
            }
            rc rcVar = this.V;
            if (rcVar != null && zArr[45]) {
                aVar.i(45, rcVar.computeSize());
                this.V.writeFields(aVar);
            }
            if (zArr[46]) {
                aVar.f(46, this.W);
            }
            String str16 = this.X;
            if (str16 != null && zArr[47]) {
                aVar.j(47, str16);
            }
            com.tencent.mm.protobuf.g gVar2 = this.Y;
            if (gVar2 != null && zArr[48]) {
                aVar.b(48, gVar2);
            }
            if (zArr[49]) {
                aVar.f(49, this.Z);
            }
            if (zArr[51]) {
                aVar.a(51, this.f246120p0);
            }
            if (zArr[52]) {
                aVar.f(52, this.f246129x0);
            }
            if (zArr[53]) {
                aVar.a(53, this.f246131y0);
            }
            return 0;
        }
        if (i16 == 1) {
            int iF = zArr[1] ? gl5.a.f(1, this.f246109d) + 0 : 0;
            if (zArr[2]) {
                iF += gl5.a.f(2, this.f246110e);
            }
            String str17 = this.f246111f;
            if (str17 != null && zArr[3]) {
                iF += gl5.a.j(3, str17);
            }
            String str18 = this.f246112g;
            if (str18 != null && zArr[4]) {
                iF += gl5.a.j(4, str18);
            }
            String str19 = this.f246113h;
            if (str19 != null && zArr[5]) {
                iF += gl5.a.j(5, str19);
            }
            String str20 = this.f246114i;
            if (str20 != null && zArr[6]) {
                iF += gl5.a.j(6, str20);
            }
            String str21 = this.f246116m;
            if (str21 != null && zArr[7]) {
                iF += gl5.a.j(7, str21);
            }
            hd hdVar2 = this.f246117n;
            if (hdVar2 != null && zArr[8]) {
                iF += gl5.a.i(8, hdVar2.computeSize());
            }
            uc ucVar2 = this.f246118o;
            if (ucVar2 != null && zArr[9]) {
                iF += gl5.a.i(9, ucVar2.computeSize());
            }
            id idVar2 = this.f246119p;
            if (idVar2 != null && zArr[10]) {
                iF += gl5.a.i(10, idVar2.computeSize());
            }
            sd sdVar2 = this.f246121q;
            if (sdVar2 != null && zArr[11]) {
                iF += gl5.a.i(11, sdVar2.computeSize());
            }
            if (zArr[12]) {
                iF += gl5.a.f(12, this.f246122r);
            }
            if (zArr[13]) {
                iF += gl5.a.f(13, this.f246123s);
            }
            if (zArr[14]) {
                iF += gl5.a.f(14, this.f246124t);
            }
            String str22 = this.f246125u;
            if (str22 != null && zArr[15]) {
                iF += gl5.a.j(15, str22);
            }
            String str23 = this.f246126v;
            if (str23 != null && zArr[16]) {
                iF += gl5.a.j(16, str23);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f246127w;
            if (gVar3 != null && zArr[17]) {
                iF += gl5.a.b(17, gVar3);
            }
            zd zdVar2 = this.f246128x;
            if (zdVar2 != null && zArr[18]) {
                iF += gl5.a.i(18, zdVar2.computeSize());
            }
            String str24 = this.f246130y;
            if (str24 != null && zArr[19]) {
                iF += gl5.a.j(19, str24);
            }
            if (zArr[20]) {
                iF += gl5.a.f(20, this.f246132z);
            }
            if (zArr[21]) {
                iF += gl5.a.f(21, this.A);
            }
            String str25 = this.B;
            if (str25 != null && zArr[22]) {
                iF += gl5.a.j(22, str25);
            }
            if (zArr[23]) {
                iF += gl5.a.f(23, this.C);
            }
            if (zArr[24]) {
                iF += gl5.a.a(24, this.D);
            }
            cd cdVar2 = this.E;
            if (cdVar2 != null && zArr[25]) {
                iF += gl5.a.i(25, cdVar2.computeSize());
            }
            int iG = iF + gl5.a.g(26, 8, this.F);
            if (zArr[27]) {
                iG += gl5.a.f(27, this.G);
            }
            if (zArr[28]) {
                iG += gl5.a.f(28, this.H);
            }
            if (zArr[29]) {
                iG += gl5.a.f(29, this.I);
            }
            if (zArr[30]) {
                iG += gl5.a.f(30, this.f246108J);
            }
            String str26 = this.K;
            if (str26 != null && zArr[31]) {
                iG += gl5.a.j(31, str26);
            }
            int iG2 = iG + gl5.a.g(32, 2, this.L);
            if (zArr[33]) {
                iG2 += gl5.a.f(33, this.M);
            }
            String str27 = this.N;
            if (str27 != null && zArr[34]) {
                iG2 += gl5.a.j(34, str27);
            }
            if (zArr[37]) {
                iG2 += gl5.a.a(37, this.P);
            }
            String str28 = this.Q;
            if (str28 != null && zArr[39]) {
                iG2 += gl5.a.j(39, str28);
            }
            String str29 = this.R;
            if (str29 != null && zArr[40]) {
                iG2 += gl5.a.j(40, str29);
            }
            ld ldVar2 = this.S;
            if (ldVar2 != null && zArr[41]) {
                iG2 += gl5.a.i(41, ldVar2.computeSize());
            }
            String str30 = this.T;
            if (str30 != null && zArr[42]) {
                iG2 += gl5.a.j(42, str30);
            }
            String str31 = this.U;
            if (str31 != null && zArr[43]) {
                iG2 += gl5.a.j(43, str31);
            }
            rc rcVar2 = this.V;
            if (rcVar2 != null && zArr[45]) {
                iG2 += gl5.a.i(45, rcVar2.computeSize());
            }
            if (zArr[46]) {
                iG2 += gl5.a.f(46, this.W);
            }
            String str32 = this.X;
            if (str32 != null && zArr[47]) {
                iG2 += gl5.a.j(47, str32);
            }
            com.tencent.mm.protobuf.g gVar4 = this.Y;
            if (gVar4 != null && zArr[48]) {
                iG2 += gl5.a.b(48, gVar4);
            }
            if (zArr[49]) {
                iG2 += gl5.a.f(49, this.Z);
            }
            if (zArr[51]) {
                iG2 += gl5.a.a(51, this.f246120p0);
            }
            if (zArr[52]) {
                iG2 += gl5.a.f(52, this.f246129x0);
            }
            return zArr[53] ? iG2 + gl5.a.a(53, this.f246131y0) : iG2;
        }
        if (i16 == 2) {
            this.F.clear();
            this.L.clear();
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
                this.f246109d = aVar3.h(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246110e = aVar3.h(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f246111f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f246112g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246113h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246114i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f246116m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    hd hdVar3 = new hd();
                    if (bArr != null && bArr.length > 0) {
                        hdVar3.parseFrom(bArr);
                    }
                    this.f246117n = hdVar3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    uc ucVar3 = new uc();
                    if (bArr2 != null && bArr2.length > 0) {
                        ucVar3.parseFrom(bArr2);
                    }
                    this.f246118o = ucVar3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    id idVar3 = new id();
                    if (bArr3 != null && bArr3.length > 0) {
                        idVar3.parseFrom(bArr3);
                    }
                    this.f246119p = idVar3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    sd sdVar3 = new sd();
                    if (bArr4 != null && bArr4.length > 0) {
                        sdVar3.parseFrom(bArr4);
                    }
                    this.f246121q = sdVar3;
                }
                zArr[11] = true;
                return 0;
            case 12:
                this.f246122r = aVar3.h(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f246123s = aVar3.h(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f246124t = aVar3.h(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f246125u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f246126v = aVar3.k(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f246127w = aVar3.d(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    zd zdVar3 = new zd();
                    if (bArr5 != null && bArr5.length > 0) {
                        zdVar3.parseFrom(bArr5);
                    }
                    this.f246128x = zdVar3;
                }
                zArr[18] = true;
                return 0;
            case 19:
                this.f246130y = aVar3.k(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f246132z = aVar3.h(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.A = aVar3.h(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.k(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                this.C = aVar3.h(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                this.D = aVar3.c(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    cd cdVar3 = new cd();
                    if (bArr6 != null && bArr6.length > 0) {
                        cdVar3.parseFrom(bArr6);
                    }
                    this.E = cdVar3;
                }
                zArr[25] = true;
                return 0;
            case 26:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    td tdVar = new td();
                    if (bArr7 != null && bArr7.length > 0) {
                        tdVar.parseFrom(bArr7);
                    }
                    this.F.add(tdVar);
                }
                zArr[26] = true;
                return 0;
            case 27:
                this.G = aVar3.h(iIntValue);
                zArr[27] = true;
                return 0;
            case 28:
                this.H = aVar3.h(iIntValue);
                zArr[28] = true;
                return 0;
            case 29:
                this.I = aVar3.h(iIntValue);
                zArr[29] = true;
                return 0;
            case 30:
                this.f246108J = aVar3.h(iIntValue);
                zArr[30] = true;
                return 0;
            case 31:
                this.K = aVar3.k(iIntValue);
                zArr[31] = true;
                return 0;
            case 32:
                this.L.add(Integer.valueOf(aVar3.h(iIntValue)));
                zArr[32] = true;
                return 0;
            case 33:
                this.M = aVar3.h(iIntValue);
                zArr[33] = true;
                return 0;
            case 34:
                this.N = aVar3.k(iIntValue);
                zArr[34] = true;
                return 0;
            case 35:
            case 36:
            case 38:
            case 44:
            case 50:
            default:
                return -1;
            case 37:
                this.P = aVar3.c(iIntValue);
                zArr[37] = true;
                return 0;
            case 39:
                this.Q = aVar3.k(iIntValue);
                zArr[39] = true;
                return 0;
            case 40:
                this.R = aVar3.k(iIntValue);
                zArr[40] = true;
                return 0;
            case 41:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    ld ldVar3 = new ld();
                    if (bArr8 != null && bArr8.length > 0) {
                        ldVar3.parseFrom(bArr8);
                    }
                    this.S = ldVar3;
                }
                zArr[41] = true;
                return 0;
            case 42:
                this.T = aVar3.k(iIntValue);
                zArr[42] = true;
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                this.U = aVar3.k(iIntValue);
                zArr[43] = true;
                return 0;
            case 45:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    rc rcVar3 = new rc();
                    if (bArr9 != null && bArr9.length > 0) {
                        rcVar3.parseFrom(bArr9);
                    }
                    this.V = rcVar3;
                }
                zArr[45] = true;
                return 0;
            case 46:
                this.W = aVar3.h(iIntValue);
                zArr[46] = true;
                return 0;
            case 47:
                this.X = aVar3.k(iIntValue);
                zArr[47] = true;
                return 0;
            case 48:
                this.Y = aVar3.d(iIntValue);
                zArr[48] = true;
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                this.Z = aVar3.h(iIntValue);
                zArr[49] = true;
                return 0;
            case 51:
                this.f246120p0 = aVar3.c(iIntValue);
                zArr[51] = true;
                return 0;
            case 52:
                this.f246129x0 = aVar3.h(iIntValue);
                zArr[52] = true;
                return 0;
            case 53:
                this.f246131y0 = aVar3.c(iIntValue);
                zArr[53] = true;
                return 0;
        }
    }
}
