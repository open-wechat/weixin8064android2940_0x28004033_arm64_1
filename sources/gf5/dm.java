package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class dm extends com.tencent.mm.protobuf.f {
    public al A;
    public zs B;
    public ua C;
    public e60 D;
    public oj E;
    public ia G;
    public ln H;
    public kl I;

    /* renamed from: J, reason: collision with root package name */
    public pk f239357J;
    public mk K;
    public tr L;
    public qa M;
    public String N;
    public uk P;
    public ap Q;

    /* renamed from: d, reason: collision with root package name */
    public String f239358d;

    /* renamed from: f, reason: collision with root package name */
    public int f239360f;

    /* renamed from: g, reason: collision with root package name */
    public jk f239361g;

    /* renamed from: h, reason: collision with root package name */
    public oj f239362h;

    /* renamed from: i, reason: collision with root package name */
    public ha f239363i;

    /* renamed from: m, reason: collision with root package name */
    public rr f239364m;

    /* renamed from: o, reason: collision with root package name */
    public yf f239366o;

    /* renamed from: p, reason: collision with root package name */
    public oj f239367p;

    /* renamed from: r, reason: collision with root package name */
    public pj f239369r;

    /* renamed from: s, reason: collision with root package name */
    public al f239370s;

    /* renamed from: t, reason: collision with root package name */
    public vl f239371t;

    /* renamed from: u, reason: collision with root package name */
    public ta f239372u;

    /* renamed from: v, reason: collision with root package name */
    public hr f239373v;

    /* renamed from: w, reason: collision with root package name */
    public im f239374w;

    /* renamed from: x, reason: collision with root package name */
    public ek f239375x;

    /* renamed from: y, reason: collision with root package name */
    public long f239376y;

    /* renamed from: z, reason: collision with root package name */
    public l8 f239377z;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f239359e = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f239365n = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f239368q = new LinkedList();
    public final LinkedList F = new LinkedList();
    public final boolean[] R = new boolean[37];

    static {
        new dm();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public dm parseFrom(byte[] bArr) {
        return (dm) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dm)) {
            return false;
        }
        dm dmVar = (dm) fVar;
        return oy0.f.a(this.f239358d, dmVar.f239358d) && oy0.f.a(this.f239359e, dmVar.f239359e) && oy0.f.a(Integer.valueOf(this.f239360f), Integer.valueOf(dmVar.f239360f)) && oy0.f.a(this.f239361g, dmVar.f239361g) && oy0.f.a(this.f239362h, dmVar.f239362h) && oy0.f.a(this.f239363i, dmVar.f239363i) && oy0.f.a(this.f239364m, dmVar.f239364m) && oy0.f.a(this.f239365n, dmVar.f239365n) && oy0.f.a(this.f239366o, dmVar.f239366o) && oy0.f.a(this.f239367p, dmVar.f239367p) && oy0.f.a(this.f239368q, dmVar.f239368q) && oy0.f.a(this.f239369r, dmVar.f239369r) && oy0.f.a(this.f239370s, dmVar.f239370s) && oy0.f.a(this.f239371t, dmVar.f239371t) && oy0.f.a(this.f239372u, dmVar.f239372u) && oy0.f.a(this.f239373v, dmVar.f239373v) && oy0.f.a(this.f239374w, dmVar.f239374w) && oy0.f.a(this.f239375x, dmVar.f239375x) && oy0.f.a(Long.valueOf(this.f239376y), Long.valueOf(dmVar.f239376y)) && oy0.f.a(this.f239377z, dmVar.f239377z) && oy0.f.a(this.A, dmVar.A) && oy0.f.a(this.B, dmVar.B) && oy0.f.a(this.C, dmVar.C) && oy0.f.a(this.D, dmVar.D) && oy0.f.a(this.E, dmVar.E) && oy0.f.a(this.F, dmVar.F) && oy0.f.a(this.G, dmVar.G) && oy0.f.a(this.H, dmVar.H) && oy0.f.a(this.I, dmVar.I) && oy0.f.a(this.f239357J, dmVar.f239357J) && oy0.f.a(this.K, dmVar.K) && oy0.f.a(this.L, dmVar.L) && oy0.f.a(this.M, dmVar.M) && oy0.f.a(this.N, dmVar.N) && oy0.f.a(this.P, dmVar.P) && oy0.f.a(this.Q, dmVar.Q);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new dm();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.R;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239358d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, this.f239359e);
            if (zArr[3]) {
                aVar.f(3, this.f239360f);
            }
            jk jkVar = this.f239361g;
            if (jkVar != null && zArr[4]) {
                aVar.i(4, jkVar.computeSize());
                this.f239361g.writeFields(aVar);
            }
            oj ojVar = this.f239362h;
            if (ojVar != null && zArr[5]) {
                aVar.i(5, ojVar.computeSize());
                this.f239362h.writeFields(aVar);
            }
            ha haVar = this.f239363i;
            if (haVar != null && zArr[6]) {
                aVar.i(6, haVar.computeSize());
                this.f239363i.writeFields(aVar);
            }
            rr rrVar = this.f239364m;
            if (rrVar != null && zArr[7]) {
                aVar.i(7, rrVar.computeSize());
                this.f239364m.writeFields(aVar);
            }
            aVar.g(8, 8, this.f239365n);
            yf yfVar = this.f239366o;
            if (yfVar != null && zArr[9]) {
                aVar.i(9, yfVar.computeSize());
                this.f239366o.writeFields(aVar);
            }
            oj ojVar2 = this.f239367p;
            if (ojVar2 != null && zArr[10]) {
                aVar.i(10, ojVar2.computeSize());
                this.f239367p.writeFields(aVar);
            }
            aVar.g(11, 8, this.f239368q);
            pj pjVar = this.f239369r;
            if (pjVar != null && zArr[12]) {
                aVar.i(12, pjVar.computeSize());
                this.f239369r.writeFields(aVar);
            }
            al alVar = this.f239370s;
            if (alVar != null && zArr[13]) {
                aVar.i(13, alVar.computeSize());
                this.f239370s.writeFields(aVar);
            }
            vl vlVar = this.f239371t;
            if (vlVar != null && zArr[14]) {
                aVar.i(14, vlVar.computeSize());
                this.f239371t.writeFields(aVar);
            }
            ta taVar = this.f239372u;
            if (taVar != null && zArr[15]) {
                aVar.i(15, taVar.computeSize());
                this.f239372u.writeFields(aVar);
            }
            hr hrVar = this.f239373v;
            if (hrVar != null && zArr[16]) {
                aVar.i(16, hrVar.computeSize());
                this.f239373v.writeFields(aVar);
            }
            im imVar = this.f239374w;
            if (imVar != null && zArr[17]) {
                aVar.i(17, imVar.computeSize());
                this.f239374w.writeFields(aVar);
            }
            ek ekVar = this.f239375x;
            if (ekVar != null && zArr[18]) {
                aVar.i(18, ekVar.computeSize());
                this.f239375x.writeFields(aVar);
            }
            if (zArr[19]) {
                aVar.h(19, this.f239376y);
            }
            l8 l8Var = this.f239377z;
            if (l8Var != null && zArr[20]) {
                aVar.i(20, l8Var.computeSize());
                this.f239377z.writeFields(aVar);
            }
            al alVar2 = this.A;
            if (alVar2 != null && zArr[21]) {
                aVar.i(21, alVar2.computeSize());
                this.A.writeFields(aVar);
            }
            zs zsVar = this.B;
            if (zsVar != null && zArr[22]) {
                aVar.i(22, zsVar.computeSize());
                this.B.writeFields(aVar);
            }
            ua uaVar = this.C;
            if (uaVar != null && zArr[23]) {
                aVar.i(23, uaVar.computeSize());
                this.C.writeFields(aVar);
            }
            e60 e60Var = this.D;
            if (e60Var != null && zArr[24]) {
                aVar.i(24, e60Var.computeSize());
                this.D.writeFields(aVar);
            }
            oj ojVar3 = this.E;
            if (ojVar3 != null && zArr[25]) {
                aVar.i(25, ojVar3.computeSize());
                this.E.writeFields(aVar);
            }
            aVar.g(26, 8, this.F);
            ia iaVar = this.G;
            if (iaVar != null && zArr[27]) {
                aVar.i(27, iaVar.computeSize());
                this.G.writeFields(aVar);
            }
            ln lnVar = this.H;
            if (lnVar != null && zArr[28]) {
                aVar.i(28, lnVar.computeSize());
                this.H.writeFields(aVar);
            }
            kl klVar = this.I;
            if (klVar != null && zArr[29]) {
                aVar.i(29, klVar.computeSize());
                this.I.writeFields(aVar);
            }
            pk pkVar = this.f239357J;
            if (pkVar != null && zArr[30]) {
                aVar.i(30, pkVar.computeSize());
                this.f239357J.writeFields(aVar);
            }
            mk mkVar = this.K;
            if (mkVar != null && zArr[31]) {
                aVar.i(31, mkVar.computeSize());
                this.K.writeFields(aVar);
            }
            tr trVar = this.L;
            if (trVar != null && zArr[32]) {
                aVar.i(32, trVar.computeSize());
                this.L.writeFields(aVar);
            }
            qa qaVar = this.M;
            if (qaVar != null && zArr[33]) {
                aVar.i(33, qaVar.computeSize());
                this.M.writeFields(aVar);
            }
            String str2 = this.N;
            if (str2 != null && zArr[34]) {
                aVar.j(34, str2);
            }
            uk ukVar = this.P;
            if (ukVar != null && zArr[35]) {
                aVar.i(35, ukVar.computeSize());
                this.P.writeFields(aVar);
            }
            ap apVar = this.Q;
            if (apVar != null && zArr[36]) {
                aVar.i(36, apVar.computeSize());
                this.Q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f239358d;
            if (str3 != null && zArr[1]) {
                iJ = gl5.a.j(1, str3) + 0;
            }
            int iG = iJ + gl5.a.g(2, 8, this.f239359e);
            if (zArr[3]) {
                iG += gl5.a.f(3, this.f239360f);
            }
            jk jkVar2 = this.f239361g;
            if (jkVar2 != null && zArr[4]) {
                iG += gl5.a.i(4, jkVar2.computeSize());
            }
            oj ojVar4 = this.f239362h;
            if (ojVar4 != null && zArr[5]) {
                iG += gl5.a.i(5, ojVar4.computeSize());
            }
            ha haVar2 = this.f239363i;
            if (haVar2 != null && zArr[6]) {
                iG += gl5.a.i(6, haVar2.computeSize());
            }
            rr rrVar2 = this.f239364m;
            if (rrVar2 != null && zArr[7]) {
                iG += gl5.a.i(7, rrVar2.computeSize());
            }
            int iG2 = iG + gl5.a.g(8, 8, this.f239365n);
            yf yfVar2 = this.f239366o;
            if (yfVar2 != null && zArr[9]) {
                iG2 += gl5.a.i(9, yfVar2.computeSize());
            }
            oj ojVar5 = this.f239367p;
            if (ojVar5 != null && zArr[10]) {
                iG2 += gl5.a.i(10, ojVar5.computeSize());
            }
            int iG3 = iG2 + gl5.a.g(11, 8, this.f239368q);
            pj pjVar2 = this.f239369r;
            if (pjVar2 != null && zArr[12]) {
                iG3 += gl5.a.i(12, pjVar2.computeSize());
            }
            al alVar3 = this.f239370s;
            if (alVar3 != null && zArr[13]) {
                iG3 += gl5.a.i(13, alVar3.computeSize());
            }
            vl vlVar2 = this.f239371t;
            if (vlVar2 != null && zArr[14]) {
                iG3 += gl5.a.i(14, vlVar2.computeSize());
            }
            ta taVar2 = this.f239372u;
            if (taVar2 != null && zArr[15]) {
                iG3 += gl5.a.i(15, taVar2.computeSize());
            }
            hr hrVar2 = this.f239373v;
            if (hrVar2 != null && zArr[16]) {
                iG3 += gl5.a.i(16, hrVar2.computeSize());
            }
            im imVar2 = this.f239374w;
            if (imVar2 != null && zArr[17]) {
                iG3 += gl5.a.i(17, imVar2.computeSize());
            }
            ek ekVar2 = this.f239375x;
            if (ekVar2 != null && zArr[18]) {
                iG3 += gl5.a.i(18, ekVar2.computeSize());
            }
            if (zArr[19]) {
                iG3 += gl5.a.h(19, this.f239376y);
            }
            l8 l8Var2 = this.f239377z;
            if (l8Var2 != null && zArr[20]) {
                iG3 += gl5.a.i(20, l8Var2.computeSize());
            }
            al alVar4 = this.A;
            if (alVar4 != null && zArr[21]) {
                iG3 += gl5.a.i(21, alVar4.computeSize());
            }
            zs zsVar2 = this.B;
            if (zsVar2 != null && zArr[22]) {
                iG3 += gl5.a.i(22, zsVar2.computeSize());
            }
            ua uaVar2 = this.C;
            if (uaVar2 != null && zArr[23]) {
                iG3 += gl5.a.i(23, uaVar2.computeSize());
            }
            e60 e60Var2 = this.D;
            if (e60Var2 != null && zArr[24]) {
                iG3 += gl5.a.i(24, e60Var2.computeSize());
            }
            oj ojVar6 = this.E;
            if (ojVar6 != null && zArr[25]) {
                iG3 += gl5.a.i(25, ojVar6.computeSize());
            }
            int iG4 = iG3 + gl5.a.g(26, 8, this.F);
            ia iaVar2 = this.G;
            if (iaVar2 != null && zArr[27]) {
                iG4 += gl5.a.i(27, iaVar2.computeSize());
            }
            ln lnVar2 = this.H;
            if (lnVar2 != null && zArr[28]) {
                iG4 += gl5.a.i(28, lnVar2.computeSize());
            }
            kl klVar2 = this.I;
            if (klVar2 != null && zArr[29]) {
                iG4 += gl5.a.i(29, klVar2.computeSize());
            }
            pk pkVar2 = this.f239357J;
            if (pkVar2 != null && zArr[30]) {
                iG4 += gl5.a.i(30, pkVar2.computeSize());
            }
            mk mkVar2 = this.K;
            if (mkVar2 != null && zArr[31]) {
                iG4 += gl5.a.i(31, mkVar2.computeSize());
            }
            tr trVar2 = this.L;
            if (trVar2 != null && zArr[32]) {
                iG4 += gl5.a.i(32, trVar2.computeSize());
            }
            qa qaVar2 = this.M;
            if (qaVar2 != null && zArr[33]) {
                iG4 += gl5.a.i(33, qaVar2.computeSize());
            }
            String str4 = this.N;
            if (str4 != null && zArr[34]) {
                iG4 += gl5.a.j(34, str4);
            }
            uk ukVar2 = this.P;
            if (ukVar2 != null && zArr[35]) {
                iG4 += gl5.a.i(35, ukVar2.computeSize());
            }
            ap apVar2 = this.Q;
            return (apVar2 == null || !zArr[36]) ? iG4 : iG4 + gl5.a.i(36, apVar2.computeSize());
        }
        if (i16 == 2) {
            this.f239359e.clear();
            this.f239365n.clear();
            this.f239368q.clear();
            this.F.clear();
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
                this.f239358d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    fk fkVar = new fk();
                    if (bArr != null && bArr.length > 0) {
                        fkVar.parseFrom(bArr);
                    }
                    this.f239359e.add(fkVar);
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f239360f = aVar3.h(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    jk jkVar3 = new jk();
                    if (bArr2 != null && bArr2.length > 0) {
                        jkVar3.parseFrom(bArr2);
                    }
                    this.f239361g = jkVar3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    oj ojVar7 = new oj();
                    if (bArr3 != null && bArr3.length > 0) {
                        ojVar7.parseFrom(bArr3);
                    }
                    this.f239362h = ojVar7;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    ha haVar3 = new ha();
                    if (bArr4 != null && bArr4.length > 0) {
                        haVar3.parseFrom(bArr4);
                    }
                    this.f239363i = haVar3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    rr rrVar3 = new rr();
                    if (bArr5 != null && bArr5.length > 0) {
                        rrVar3.parseFrom(bArr5);
                    }
                    this.f239364m = rrVar3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    rk rkVar = new rk();
                    if (bArr6 != null && bArr6.length > 0) {
                        rkVar.parseFrom(bArr6);
                    }
                    this.f239365n.add(rkVar);
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    yf yfVar3 = new yf();
                    if (bArr7 != null && bArr7.length > 0) {
                        yfVar3.parseFrom(bArr7);
                    }
                    this.f239366o = yfVar3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    oj ojVar8 = new oj();
                    if (bArr8 != null && bArr8.length > 0) {
                        ojVar8.parseFrom(bArr8);
                    }
                    this.f239367p = ojVar8;
                }
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    qk qkVar = new qk();
                    if (bArr9 != null && bArr9.length > 0) {
                        qkVar.parseFrom(bArr9);
                    }
                    this.f239368q.add(qkVar);
                }
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    pj pjVar3 = new pj();
                    if (bArr10 != null && bArr10.length > 0) {
                        pjVar3.parseFrom(bArr10);
                    }
                    this.f239369r = pjVar3;
                }
                zArr[12] = true;
                return 0;
            case 13:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    al alVar5 = new al();
                    if (bArr11 != null && bArr11.length > 0) {
                        alVar5.parseFrom(bArr11);
                    }
                    this.f239370s = alVar5;
                }
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i46);
                    vl vlVar3 = new vl();
                    if (bArr12 != null && bArr12.length > 0) {
                        vlVar3.parseFrom(bArr12);
                    }
                    this.f239371t = vlVar3;
                }
                zArr[14] = true;
                return 0;
            case 15:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i47 = 0; i47 < size13; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i47);
                    ta taVar3 = new ta();
                    if (bArr13 != null && bArr13.length > 0) {
                        taVar3.parseFrom(bArr13);
                    }
                    this.f239372u = taVar3;
                }
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i48 = 0; i48 < size14; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i48);
                    hr hrVar3 = new hr();
                    if (bArr14 != null && bArr14.length > 0) {
                        hrVar3.parseFrom(bArr14);
                    }
                    this.f239373v = hrVar3;
                }
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i49 = 0; i49 < size15; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i49);
                    im imVar3 = new im();
                    if (bArr15 != null && bArr15.length > 0) {
                        imVar3.parseFrom(bArr15);
                    }
                    this.f239374w = imVar3;
                }
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i56 = 0; i56 < size16; i56++) {
                    byte[] bArr16 = (byte[]) linkedListJ16.get(i56);
                    ek ekVar3 = new ek();
                    if (bArr16 != null && bArr16.length > 0) {
                        ekVar3.parseFrom(bArr16);
                    }
                    this.f239375x = ekVar3;
                }
                zArr[18] = true;
                return 0;
            case 19:
                this.f239376y = aVar3.i(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                LinkedList linkedListJ17 = aVar3.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i57 = 0; i57 < size17; i57++) {
                    byte[] bArr17 = (byte[]) linkedListJ17.get(i57);
                    l8 l8Var3 = new l8();
                    if (bArr17 != null && bArr17.length > 0) {
                        l8Var3.parseFrom(bArr17);
                    }
                    this.f239377z = l8Var3;
                }
                zArr[20] = true;
                return 0;
            case 21:
                LinkedList linkedListJ18 = aVar3.j(iIntValue);
                int size18 = linkedListJ18.size();
                for (int i58 = 0; i58 < size18; i58++) {
                    byte[] bArr18 = (byte[]) linkedListJ18.get(i58);
                    al alVar6 = new al();
                    if (bArr18 != null && bArr18.length > 0) {
                        alVar6.parseFrom(bArr18);
                    }
                    this.A = alVar6;
                }
                zArr[21] = true;
                return 0;
            case 22:
                LinkedList linkedListJ19 = aVar3.j(iIntValue);
                int size19 = linkedListJ19.size();
                for (int i59 = 0; i59 < size19; i59++) {
                    byte[] bArr19 = (byte[]) linkedListJ19.get(i59);
                    zs zsVar3 = new zs();
                    if (bArr19 != null && bArr19.length > 0) {
                        zsVar3.parseFrom(bArr19);
                    }
                    this.B = zsVar3;
                }
                zArr[22] = true;
                return 0;
            case 23:
                LinkedList linkedListJ20 = aVar3.j(iIntValue);
                int size20 = linkedListJ20.size();
                for (int i66 = 0; i66 < size20; i66++) {
                    byte[] bArr20 = (byte[]) linkedListJ20.get(i66);
                    ua uaVar3 = new ua();
                    if (bArr20 != null && bArr20.length > 0) {
                        uaVar3.parseFrom(bArr20);
                    }
                    this.C = uaVar3;
                }
                zArr[23] = true;
                return 0;
            case 24:
                LinkedList linkedListJ21 = aVar3.j(iIntValue);
                int size21 = linkedListJ21.size();
                for (int i67 = 0; i67 < size21; i67++) {
                    byte[] bArr21 = (byte[]) linkedListJ21.get(i67);
                    e60 e60Var3 = new e60();
                    if (bArr21 != null && bArr21.length > 0) {
                        e60Var3.parseFrom(bArr21);
                    }
                    this.D = e60Var3;
                }
                zArr[24] = true;
                return 0;
            case 25:
                LinkedList linkedListJ22 = aVar3.j(iIntValue);
                int size22 = linkedListJ22.size();
                for (int i68 = 0; i68 < size22; i68++) {
                    byte[] bArr22 = (byte[]) linkedListJ22.get(i68);
                    oj ojVar9 = new oj();
                    if (bArr22 != null && bArr22.length > 0) {
                        ojVar9.parseFrom(bArr22);
                    }
                    this.E = ojVar9;
                }
                zArr[25] = true;
                return 0;
            case 26:
                LinkedList linkedListJ23 = aVar3.j(iIntValue);
                int size23 = linkedListJ23.size();
                for (int i69 = 0; i69 < size23; i69++) {
                    byte[] bArr23 = (byte[]) linkedListJ23.get(i69);
                    yo yoVar = new yo();
                    if (bArr23 != null && bArr23.length > 0) {
                        yoVar.parseFrom(bArr23);
                    }
                    this.F.add(yoVar);
                }
                zArr[26] = true;
                return 0;
            case 27:
                LinkedList linkedListJ24 = aVar3.j(iIntValue);
                int size24 = linkedListJ24.size();
                for (int i76 = 0; i76 < size24; i76++) {
                    byte[] bArr24 = (byte[]) linkedListJ24.get(i76);
                    ia iaVar3 = new ia();
                    if (bArr24 != null && bArr24.length > 0) {
                        iaVar3.parseFrom(bArr24);
                    }
                    this.G = iaVar3;
                }
                zArr[27] = true;
                return 0;
            case 28:
                LinkedList linkedListJ25 = aVar3.j(iIntValue);
                int size25 = linkedListJ25.size();
                for (int i77 = 0; i77 < size25; i77++) {
                    byte[] bArr25 = (byte[]) linkedListJ25.get(i77);
                    ln lnVar3 = new ln();
                    if (bArr25 != null && bArr25.length > 0) {
                        lnVar3.parseFrom(bArr25);
                    }
                    this.H = lnVar3;
                }
                zArr[28] = true;
                return 0;
            case 29:
                LinkedList linkedListJ26 = aVar3.j(iIntValue);
                int size26 = linkedListJ26.size();
                for (int i78 = 0; i78 < size26; i78++) {
                    byte[] bArr26 = (byte[]) linkedListJ26.get(i78);
                    kl klVar3 = new kl();
                    if (bArr26 != null && bArr26.length > 0) {
                        klVar3.parseFrom(bArr26);
                    }
                    this.I = klVar3;
                }
                zArr[29] = true;
                return 0;
            case 30:
                LinkedList linkedListJ27 = aVar3.j(iIntValue);
                int size27 = linkedListJ27.size();
                for (int i79 = 0; i79 < size27; i79++) {
                    byte[] bArr27 = (byte[]) linkedListJ27.get(i79);
                    pk pkVar3 = new pk();
                    if (bArr27 != null && bArr27.length > 0) {
                        pkVar3.parseFrom(bArr27);
                    }
                    this.f239357J = pkVar3;
                }
                zArr[30] = true;
                return 0;
            case 31:
                LinkedList linkedListJ28 = aVar3.j(iIntValue);
                int size28 = linkedListJ28.size();
                for (int i86 = 0; i86 < size28; i86++) {
                    byte[] bArr28 = (byte[]) linkedListJ28.get(i86);
                    mk mkVar3 = new mk();
                    if (bArr28 != null && bArr28.length > 0) {
                        mkVar3.parseFrom(bArr28);
                    }
                    this.K = mkVar3;
                }
                zArr[31] = true;
                return 0;
            case 32:
                LinkedList linkedListJ29 = aVar3.j(iIntValue);
                int size29 = linkedListJ29.size();
                for (int i87 = 0; i87 < size29; i87++) {
                    byte[] bArr29 = (byte[]) linkedListJ29.get(i87);
                    tr trVar3 = new tr();
                    if (bArr29 != null && bArr29.length > 0) {
                        trVar3.parseFrom(bArr29);
                    }
                    this.L = trVar3;
                }
                zArr[32] = true;
                return 0;
            case 33:
                LinkedList linkedListJ30 = aVar3.j(iIntValue);
                int size30 = linkedListJ30.size();
                for (int i88 = 0; i88 < size30; i88++) {
                    byte[] bArr30 = (byte[]) linkedListJ30.get(i88);
                    qa qaVar3 = new qa();
                    if (bArr30 != null && bArr30.length > 0) {
                        qaVar3.parseFrom(bArr30);
                    }
                    this.M = qaVar3;
                }
                zArr[33] = true;
                return 0;
            case 34:
                this.N = aVar3.k(iIntValue);
                zArr[34] = true;
                return 0;
            case 35:
                LinkedList linkedListJ31 = aVar3.j(iIntValue);
                int size31 = linkedListJ31.size();
                for (int i89 = 0; i89 < size31; i89++) {
                    byte[] bArr31 = (byte[]) linkedListJ31.get(i89);
                    uk ukVar3 = new uk();
                    if (bArr31 != null && bArr31.length > 0) {
                        ukVar3.parseFrom(bArr31);
                    }
                    this.P = ukVar3;
                }
                zArr[35] = true;
                return 0;
            case 36:
                LinkedList linkedListJ32 = aVar3.j(iIntValue);
                int size32 = linkedListJ32.size();
                for (int i96 = 0; i96 < size32; i96++) {
                    byte[] bArr32 = (byte[]) linkedListJ32.get(i96);
                    ap apVar3 = new ap();
                    if (bArr32 != null && bArr32.length > 0) {
                        apVar3.parseFrom(bArr32);
                    }
                    this.Q = apVar3;
                }
                zArr[36] = true;
                return 0;
            default:
                return -1;
        }
    }
}
