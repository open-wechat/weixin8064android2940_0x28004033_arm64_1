package gf5;

import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes2.dex */
public class ab extends df5 {
    public wa A;
    public xa C;
    public uf D;
    public nf E;
    public int F;
    public int G;
    public int H;
    public sa0 I;

    /* renamed from: J */
    public hw f238240J;
    public x8 K;
    public int L;
    public com.tencent.mm.protobuf.g M;
    public com.tencent.mm.protobuf.g N;
    public String P;
    public ya Q;
    public com.tencent.mm.protobuf.g R;
    public long S;
    public xo T;

    /* renamed from: d */
    public a8 f238241d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f238242e;

    /* renamed from: f */
    public long f238243f;

    /* renamed from: g */
    public float f238244g;

    /* renamed from: h */
    public float f238245h;

    /* renamed from: i */
    public int f238246i;

    /* renamed from: m */
    public String f238247m;

    /* renamed from: n */
    public String f238248n;

    /* renamed from: o */
    public int f238249o;

    /* renamed from: p */
    public String f238250p;

    /* renamed from: q */
    public vo f238251q;

    /* renamed from: r */
    public g8 f238252r;

    /* renamed from: s */
    public com.tencent.mm.protobuf.g f238253s;

    /* renamed from: t */
    public o8 f238254t;

    /* renamed from: u */
    public String f238255u;

    /* renamed from: v */
    public String f238256v;

    /* renamed from: w */
    public va f238257w;

    /* renamed from: x */
    public String f238258x;

    /* renamed from: y */
    public com.tencent.mm.protobuf.g f238259y;

    /* renamed from: z */
    public za f238260z;
    public final LinkedList B = new LinkedList();
    public final boolean[] U = new boolean[57];

    static {
        new ab();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public ab parseFrom(byte[] bArr) {
        return (ab) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ab)) {
            return false;
        }
        ab abVar = (ab) fVar;
        return oy0.f.a(this.BaseRequest, abVar.BaseRequest) && oy0.f.a(this.f238241d, abVar.f238241d) && oy0.f.a(this.f238242e, abVar.f238242e) && oy0.f.a(Long.valueOf(this.f238243f), Long.valueOf(abVar.f238243f)) && oy0.f.a(Float.valueOf(this.f238244g), Float.valueOf(abVar.f238244g)) && oy0.f.a(Float.valueOf(this.f238245h), Float.valueOf(abVar.f238245h)) && oy0.f.a(Integer.valueOf(this.f238246i), Integer.valueOf(abVar.f238246i)) && oy0.f.a(this.f238247m, abVar.f238247m) && oy0.f.a(this.f238248n, abVar.f238248n) && oy0.f.a(Integer.valueOf(this.f238249o), Integer.valueOf(abVar.f238249o)) && oy0.f.a(this.f238250p, abVar.f238250p) && oy0.f.a(this.f238251q, abVar.f238251q) && oy0.f.a(this.f238252r, abVar.f238252r) && oy0.f.a(this.f238253s, abVar.f238253s) && oy0.f.a(this.f238254t, abVar.f238254t) && oy0.f.a(this.f238255u, abVar.f238255u) && oy0.f.a(this.f238256v, abVar.f238256v) && oy0.f.a(this.f238257w, abVar.f238257w) && oy0.f.a(this.f238258x, abVar.f238258x) && oy0.f.a(this.f238259y, abVar.f238259y) && oy0.f.a(this.f238260z, abVar.f238260z) && oy0.f.a(this.A, abVar.A) && oy0.f.a(this.B, abVar.B) && oy0.f.a(this.C, abVar.C) && oy0.f.a(this.D, abVar.D) && oy0.f.a(this.E, abVar.E) && oy0.f.a(Integer.valueOf(this.F), Integer.valueOf(abVar.F)) && oy0.f.a(Integer.valueOf(this.G), Integer.valueOf(abVar.G)) && oy0.f.a(Integer.valueOf(this.H), Integer.valueOf(abVar.H)) && oy0.f.a(this.I, abVar.I) && oy0.f.a(this.f238240J, abVar.f238240J) && oy0.f.a(this.K, abVar.K) && oy0.f.a(Integer.valueOf(this.L), Integer.valueOf(abVar.L)) && oy0.f.a(this.M, abVar.M) && oy0.f.a(this.N, abVar.N) && oy0.f.a(this.P, abVar.P) && oy0.f.a(this.Q, abVar.Q) && oy0.f.a(this.R, abVar.R) && oy0.f.a(Long.valueOf(this.S), Long.valueOf(abVar.S)) && oy0.f.a(this.T, abVar.T);
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.U[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ab();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.U;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            a8 a8Var = this.f238241d;
            if (a8Var != null && zArr[2]) {
                aVar.i(2, a8Var.computeSize());
                this.f238241d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f238242e;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            if (zArr[4]) {
                aVar.h(4, this.f238243f);
            }
            if (zArr[6]) {
                aVar.d(6, this.f238244g);
            }
            if (zArr[7]) {
                aVar.d(7, this.f238245h);
            }
            if (zArr[5]) {
                aVar.f(5, this.f238246i);
            }
            String str = this.f238247m;
            if (str != null && zArr[8]) {
                aVar.j(8, str);
            }
            String str2 = this.f238248n;
            if (str2 != null && zArr[9]) {
                aVar.j(9, str2);
            }
            if (zArr[10]) {
                aVar.f(10, this.f238249o);
            }
            String str3 = this.f238250p;
            if (str3 != null && zArr[11]) {
                aVar.j(11, str3);
            }
            vo voVar = this.f238251q;
            if (voVar != null && zArr[12]) {
                aVar.i(12, voVar.computeSize());
                this.f238251q.writeFields(aVar);
            }
            g8 g8Var = this.f238252r;
            if (g8Var != null && zArr[13]) {
                aVar.i(13, g8Var.computeSize());
                this.f238252r.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f238253s;
            if (gVar2 != null && zArr[14]) {
                aVar.b(14, gVar2);
            }
            o8 o8Var = this.f238254t;
            if (o8Var != null && zArr[15]) {
                aVar.i(15, o8Var.computeSize());
                this.f238254t.writeFields(aVar);
            }
            String str4 = this.f238255u;
            if (str4 != null && zArr[16]) {
                aVar.j(16, str4);
            }
            String str5 = this.f238256v;
            if (str5 != null && zArr[17]) {
                aVar.j(17, str5);
            }
            va vaVar = this.f238257w;
            if (vaVar != null && zArr[18]) {
                aVar.i(18, vaVar.computeSize());
                this.f238257w.writeFields(aVar);
            }
            String str6 = this.f238258x;
            if (str6 != null && zArr[19]) {
                aVar.j(19, str6);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f238259y;
            if (gVar3 != null && zArr[20]) {
                aVar.b(20, gVar3);
            }
            za zaVar = this.f238260z;
            if (zaVar != null && zArr[21]) {
                aVar.i(21, zaVar.computeSize());
                this.f238260z.writeFields(aVar);
            }
            wa waVar = this.A;
            if (waVar != null && zArr[22]) {
                aVar.i(22, waVar.computeSize());
                this.A.writeFields(aVar);
            }
            aVar.g(23, 8, this.B);
            xa xaVar = this.C;
            if (xaVar != null && zArr[24]) {
                aVar.i(24, xaVar.computeSize());
                this.C.writeFields(aVar);
            }
            uf ufVar = this.D;
            if (ufVar != null && zArr[25]) {
                aVar.i(25, ufVar.computeSize());
                this.D.writeFields(aVar);
            }
            nf nfVar = this.E;
            if (nfVar != null && zArr[26]) {
                aVar.i(26, nfVar.computeSize());
                this.E.writeFields(aVar);
            }
            if (zArr[27]) {
                aVar.f(27, this.F);
            }
            if (zArr[28]) {
                aVar.f(28, this.G);
            }
            if (zArr[29]) {
                aVar.f(29, this.H);
            }
            sa0 sa0Var = this.I;
            if (sa0Var != null && zArr[30]) {
                aVar.i(30, sa0Var.computeSize());
                this.I.writeFields(aVar);
            }
            hw hwVar = this.f238240J;
            if (hwVar != null && zArr[31]) {
                aVar.i(31, hwVar.computeSize());
                this.f238240J.writeFields(aVar);
            }
            x8 x8Var = this.K;
            if (x8Var != null && zArr[46]) {
                aVar.i(46, x8Var.computeSize());
                this.K.writeFields(aVar);
            }
            if (zArr[47]) {
                aVar.f(47, this.L);
            }
            com.tencent.mm.protobuf.g gVar4 = this.M;
            if (gVar4 != null && zArr[48]) {
                aVar.b(48, gVar4);
            }
            com.tencent.mm.protobuf.g gVar5 = this.N;
            if (gVar5 != null && zArr[49]) {
                aVar.b(49, gVar5);
            }
            String str7 = this.P;
            if (str7 != null && zArr[50]) {
                aVar.j(50, str7);
            }
            ya yaVar = this.Q;
            if (yaVar != null && zArr[51]) {
                aVar.i(51, yaVar.computeSize());
                this.Q.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar6 = this.R;
            if (gVar6 != null && zArr[52]) {
                aVar.b(52, gVar6);
            }
            if (zArr[55]) {
                aVar.h(55, this.S);
            }
            xo xoVar = this.T;
            if (xoVar != null && zArr[56]) {
                aVar.i(56, xoVar.computeSize());
                this.T.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                i17 = gl5.a.i(1, jdVar2.computeSize()) + 0;
            }
            a8 a8Var2 = this.f238241d;
            if (a8Var2 != null && zArr[2]) {
                i17 += gl5.a.i(2, a8Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar7 = this.f238242e;
            if (gVar7 != null && zArr[3]) {
                i17 += gl5.a.b(3, gVar7);
            }
            if (zArr[4]) {
                i17 += gl5.a.h(4, this.f238243f);
            }
            if (zArr[6]) {
                i17 += gl5.a.d(6, this.f238244g);
            }
            if (zArr[7]) {
                i17 += gl5.a.d(7, this.f238245h);
            }
            if (zArr[5]) {
                i17 += gl5.a.f(5, this.f238246i);
            }
            String str8 = this.f238247m;
            if (str8 != null && zArr[8]) {
                i17 += gl5.a.j(8, str8);
            }
            String str9 = this.f238248n;
            if (str9 != null && zArr[9]) {
                i17 += gl5.a.j(9, str9);
            }
            if (zArr[10]) {
                i17 += gl5.a.f(10, this.f238249o);
            }
            String str10 = this.f238250p;
            if (str10 != null && zArr[11]) {
                i17 += gl5.a.j(11, str10);
            }
            vo voVar2 = this.f238251q;
            if (voVar2 != null && zArr[12]) {
                i17 += gl5.a.i(12, voVar2.computeSize());
            }
            g8 g8Var2 = this.f238252r;
            if (g8Var2 != null && zArr[13]) {
                i17 += gl5.a.i(13, g8Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar8 = this.f238253s;
            if (gVar8 != null && zArr[14]) {
                i17 += gl5.a.b(14, gVar8);
            }
            o8 o8Var2 = this.f238254t;
            if (o8Var2 != null && zArr[15]) {
                i17 += gl5.a.i(15, o8Var2.computeSize());
            }
            String str11 = this.f238255u;
            if (str11 != null && zArr[16]) {
                i17 += gl5.a.j(16, str11);
            }
            String str12 = this.f238256v;
            if (str12 != null && zArr[17]) {
                i17 += gl5.a.j(17, str12);
            }
            va vaVar2 = this.f238257w;
            if (vaVar2 != null && zArr[18]) {
                i17 += gl5.a.i(18, vaVar2.computeSize());
            }
            String str13 = this.f238258x;
            if (str13 != null && zArr[19]) {
                i17 += gl5.a.j(19, str13);
            }
            com.tencent.mm.protobuf.g gVar9 = this.f238259y;
            if (gVar9 != null && zArr[20]) {
                i17 += gl5.a.b(20, gVar9);
            }
            za zaVar2 = this.f238260z;
            if (zaVar2 != null && zArr[21]) {
                i17 += gl5.a.i(21, zaVar2.computeSize());
            }
            wa waVar2 = this.A;
            if (waVar2 != null && zArr[22]) {
                i17 += gl5.a.i(22, waVar2.computeSize());
            }
            int iG = i17 + gl5.a.g(23, 8, this.B);
            xa xaVar2 = this.C;
            if (xaVar2 != null && zArr[24]) {
                iG += gl5.a.i(24, xaVar2.computeSize());
            }
            uf ufVar2 = this.D;
            if (ufVar2 != null && zArr[25]) {
                iG += gl5.a.i(25, ufVar2.computeSize());
            }
            nf nfVar2 = this.E;
            if (nfVar2 != null && zArr[26]) {
                iG += gl5.a.i(26, nfVar2.computeSize());
            }
            if (zArr[27]) {
                iG += gl5.a.f(27, this.F);
            }
            if (zArr[28]) {
                iG += gl5.a.f(28, this.G);
            }
            if (zArr[29]) {
                iG += gl5.a.f(29, this.H);
            }
            sa0 sa0Var2 = this.I;
            if (sa0Var2 != null && zArr[30]) {
                iG += gl5.a.i(30, sa0Var2.computeSize());
            }
            hw hwVar2 = this.f238240J;
            if (hwVar2 != null && zArr[31]) {
                iG += gl5.a.i(31, hwVar2.computeSize());
            }
            x8 x8Var2 = this.K;
            if (x8Var2 != null && zArr[46]) {
                iG += gl5.a.i(46, x8Var2.computeSize());
            }
            if (zArr[47]) {
                iG += gl5.a.f(47, this.L);
            }
            com.tencent.mm.protobuf.g gVar10 = this.M;
            if (gVar10 != null && zArr[48]) {
                iG += gl5.a.b(48, gVar10);
            }
            com.tencent.mm.protobuf.g gVar11 = this.N;
            if (gVar11 != null && zArr[49]) {
                iG += gl5.a.b(49, gVar11);
            }
            String str14 = this.P;
            if (str14 != null && zArr[50]) {
                iG += gl5.a.j(50, str14);
            }
            ya yaVar2 = this.Q;
            if (yaVar2 != null && zArr[51]) {
                iG += gl5.a.i(51, yaVar2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar12 = this.R;
            if (gVar12 != null && zArr[52]) {
                iG += gl5.a.b(52, gVar12);
            }
            if (zArr[55]) {
                iG += gl5.a.h(55, this.S);
            }
            xo xoVar2 = this.T;
            return (xoVar2 == null || !zArr[56]) ? iG : iG + gl5.a.i(56, xoVar2.computeSize());
        }
        if (i16 == 2) {
            this.B.clear();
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
        if (iIntValue == 55) {
            this.S = aVar3.i(iIntValue);
            zArr[55] = true;
            return 0;
        }
        if (iIntValue == 56) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                xo xoVar3 = new xo();
                if (bArr != null && bArr.length > 0) {
                    xoVar3.parseFrom(bArr);
                }
                this.T = xoVar3;
            }
            zArr[56] = true;
            return 0;
        }
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    wq4.jd jdVar3 = new wq4.jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    this.BaseRequest = jdVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    a8 a8Var3 = new a8();
                    if (bArr3 != null && bArr3.length > 0) {
                        a8Var3.parseFrom(bArr3);
                    }
                    this.f238241d = a8Var3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f238242e = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238243f = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238246i = aVar3.h(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238244g = aVar3.f(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f238245h = aVar3.f(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f238247m = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f238248n = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f238249o = aVar3.h(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f238250p = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    vo voVar3 = new vo();
                    if (bArr4 != null && bArr4.length > 0) {
                        voVar3.parseFrom(bArr4);
                    }
                    this.f238251q = voVar3;
                }
                zArr[12] = true;
                return 0;
            case 13:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    g8 g8Var3 = new g8();
                    if (bArr5 != null && bArr5.length > 0) {
                        g8Var3.parseFrom(bArr5);
                    }
                    this.f238252r = g8Var3;
                }
                zArr[13] = true;
                return 0;
            case 14:
                this.f238253s = aVar3.d(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    o8 o8Var3 = new o8();
                    if (bArr6 != null && bArr6.length > 0) {
                        o8Var3.parseFrom(bArr6);
                    }
                    this.f238254t = o8Var3;
                }
                zArr[15] = true;
                return 0;
            case 16:
                this.f238255u = aVar3.k(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f238256v = aVar3.k(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    va vaVar3 = new va();
                    if (bArr7 != null && bArr7.length > 0) {
                        vaVar3.parseFrom(bArr7);
                    }
                    this.f238257w = vaVar3;
                }
                zArr[18] = true;
                return 0;
            case 19:
                this.f238258x = aVar3.k(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                this.f238259y = aVar3.d(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    za zaVar3 = new za();
                    if (bArr8 != null && bArr8.length > 0) {
                        zaVar3.parseFrom(bArr8);
                    }
                    this.f238260z = zaVar3;
                }
                zArr[21] = true;
                return 0;
            case 22:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    wa waVar3 = new wa();
                    if (bArr9 != null && bArr9.length > 0) {
                        waVar3.parseFrom(bArr9);
                    }
                    this.A = waVar3;
                }
                zArr[22] = true;
                return 0;
            case 23:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    c80 c80Var = new c80();
                    if (bArr10 != null && bArr10.length > 0) {
                        c80Var.parseFrom(bArr10);
                    }
                    this.B.add(c80Var);
                }
                zArr[23] = true;
                return 0;
            case 24:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    xa xaVar3 = new xa();
                    if (bArr11 != null && bArr11.length > 0) {
                        xaVar3.parseFrom(bArr11);
                    }
                    this.C = xaVar3;
                }
                zArr[24] = true;
                return 0;
            case 25:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i47);
                    uf ufVar3 = new uf();
                    if (bArr12 != null && bArr12.length > 0) {
                        ufVar3.parseFrom(bArr12);
                    }
                    this.D = ufVar3;
                }
                zArr[25] = true;
                return 0;
            case 26:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i48);
                    nf nfVar3 = new nf();
                    if (bArr13 != null && bArr13.length > 0) {
                        nfVar3.parseFrom(bArr13);
                    }
                    this.E = nfVar3;
                }
                zArr[26] = true;
                return 0;
            case 27:
                this.F = aVar3.h(iIntValue);
                zArr[27] = true;
                return 0;
            case 28:
                this.G = aVar3.h(iIntValue);
                zArr[28] = true;
                return 0;
            case 29:
                this.H = aVar3.h(iIntValue);
                zArr[29] = true;
                return 0;
            case 30:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i49);
                    sa0 sa0Var3 = new sa0();
                    if (bArr14 != null && bArr14.length > 0) {
                        sa0Var3.parseFrom(bArr14);
                    }
                    this.I = sa0Var3;
                }
                zArr[30] = true;
                return 0;
            case 31:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i56 = 0; i56 < size15; i56++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i56);
                    hw hwVar3 = new hw();
                    if (bArr15 != null && bArr15.length > 0) {
                        hwVar3.parseFrom(bArr15);
                    }
                    this.f238240J = hwVar3;
                }
                zArr[31] = true;
                return 0;
            default:
                switch (iIntValue) {
                    case 46:
                        LinkedList linkedListJ16 = aVar3.j(iIntValue);
                        int size16 = linkedListJ16.size();
                        for (int i57 = 0; i57 < size16; i57++) {
                            byte[] bArr16 = (byte[]) linkedListJ16.get(i57);
                            x8 x8Var3 = new x8();
                            if (bArr16 != null && bArr16.length > 0) {
                                x8Var3.parseFrom(bArr16);
                            }
                            this.K = x8Var3;
                        }
                        zArr[46] = true;
                        return 0;
                    case 47:
                        this.L = aVar3.h(iIntValue);
                        zArr[47] = true;
                        return 0;
                    case 48:
                        this.M = aVar3.d(iIntValue);
                        zArr[48] = true;
                        return 0;
                    case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                        this.N = aVar3.d(iIntValue);
                        zArr[49] = true;
                        return 0;
                    case 50:
                        this.P = aVar3.k(iIntValue);
                        zArr[50] = true;
                        return 0;
                    case 51:
                        LinkedList linkedListJ17 = aVar3.j(iIntValue);
                        int size17 = linkedListJ17.size();
                        for (int i58 = 0; i58 < size17; i58++) {
                            byte[] bArr17 = (byte[]) linkedListJ17.get(i58);
                            ya yaVar3 = new ya();
                            if (bArr17 != null && bArr17.length > 0) {
                                yaVar3.parseFrom(bArr17);
                            }
                            this.Q = yaVar3;
                        }
                        zArr[51] = true;
                        return 0;
                    case 52:
                        this.R = aVar3.d(iIntValue);
                        zArr[52] = true;
                        return 0;
                    default:
                        return -1;
                }
        }
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.U[1] = true;
        return this;
    }
}
