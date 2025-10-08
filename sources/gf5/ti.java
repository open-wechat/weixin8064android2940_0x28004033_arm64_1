package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ti extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f244691d;

    /* renamed from: e, reason: collision with root package name */
    public int f244692e;

    /* renamed from: f, reason: collision with root package name */
    public sl f244693f;

    /* renamed from: g, reason: collision with root package name */
    public String f244694g;

    /* renamed from: h, reason: collision with root package name */
    public vi f244695h;

    /* renamed from: m, reason: collision with root package name */
    public ui f244697m;

    /* renamed from: n, reason: collision with root package name */
    public w7 f244698n;

    /* renamed from: o, reason: collision with root package name */
    public String f244699o;

    /* renamed from: p, reason: collision with root package name */
    public ii f244700p;

    /* renamed from: q, reason: collision with root package name */
    public p7 f244701q;

    /* renamed from: r, reason: collision with root package name */
    public of f244702r;

    /* renamed from: s, reason: collision with root package name */
    public ie f244703s;

    /* renamed from: t, reason: collision with root package name */
    public gj f244704t;

    /* renamed from: u, reason: collision with root package name */
    public pf f244705u;

    /* renamed from: v, reason: collision with root package name */
    public zi f244706v;

    /* renamed from: w, reason: collision with root package name */
    public int f244707w;

    /* renamed from: x, reason: collision with root package name */
    public gi f244708x;

    /* renamed from: y, reason: collision with root package name */
    public ql f244709y;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f244696i = new LinkedList();

    /* renamed from: z, reason: collision with root package name */
    public final boolean[] f244710z = new boolean[20];

    static {
        new ti();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ti parseFrom(byte[] bArr) {
        return (ti) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ti)) {
            return false;
        }
        ti tiVar = (ti) fVar;
        return oy0.f.a(Long.valueOf(this.f244691d), Long.valueOf(tiVar.f244691d)) && oy0.f.a(Integer.valueOf(this.f244692e), Integer.valueOf(tiVar.f244692e)) && oy0.f.a(this.f244693f, tiVar.f244693f) && oy0.f.a(this.f244694g, tiVar.f244694g) && oy0.f.a(this.f244695h, tiVar.f244695h) && oy0.f.a(this.f244696i, tiVar.f244696i) && oy0.f.a(this.f244697m, tiVar.f244697m) && oy0.f.a(this.f244698n, tiVar.f244698n) && oy0.f.a(this.f244699o, tiVar.f244699o) && oy0.f.a(this.f244700p, tiVar.f244700p) && oy0.f.a(this.f244701q, tiVar.f244701q) && oy0.f.a(this.f244702r, tiVar.f244702r) && oy0.f.a(this.f244703s, tiVar.f244703s) && oy0.f.a(this.f244704t, tiVar.f244704t) && oy0.f.a(this.f244705u, tiVar.f244705u) && oy0.f.a(this.f244706v, tiVar.f244706v) && oy0.f.a(Integer.valueOf(this.f244707w), Integer.valueOf(tiVar.f244707w)) && oy0.f.a(this.f244708x, tiVar.f244708x) && oy0.f.a(this.f244709y, tiVar.f244709y);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ti();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244696i;
        boolean[] zArr = this.f244710z;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f244691d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f244692e);
            }
            sl slVar = this.f244693f;
            if (slVar != null && zArr[3]) {
                aVar.i(3, slVar.computeSize());
                this.f244693f.writeFields(aVar);
            }
            String str = this.f244694g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            vi viVar = this.f244695h;
            if (viVar != null && zArr[5]) {
                aVar.i(5, viVar.computeSize());
                this.f244695h.writeFields(aVar);
            }
            aVar.g(6, 8, linkedList);
            ui uiVar = this.f244697m;
            if (uiVar != null && zArr[7]) {
                aVar.i(7, uiVar.computeSize());
                this.f244697m.writeFields(aVar);
            }
            w7 w7Var = this.f244698n;
            if (w7Var != null && zArr[8]) {
                aVar.i(8, w7Var.computeSize());
                this.f244698n.writeFields(aVar);
            }
            String str2 = this.f244699o;
            if (str2 != null && zArr[9]) {
                aVar.j(9, str2);
            }
            ii iiVar = this.f244700p;
            if (iiVar != null && zArr[10]) {
                aVar.i(10, iiVar.computeSize());
                this.f244700p.writeFields(aVar);
            }
            p7 p7Var = this.f244701q;
            if (p7Var != null && zArr[11]) {
                aVar.i(11, p7Var.computeSize());
                this.f244701q.writeFields(aVar);
            }
            of ofVar = this.f244702r;
            if (ofVar != null && zArr[12]) {
                aVar.i(12, ofVar.computeSize());
                this.f244702r.writeFields(aVar);
            }
            ie ieVar = this.f244703s;
            if (ieVar != null && zArr[13]) {
                aVar.i(13, ieVar.computeSize());
                this.f244703s.writeFields(aVar);
            }
            gj gjVar = this.f244704t;
            if (gjVar != null && zArr[14]) {
                aVar.i(14, gjVar.computeSize());
                this.f244704t.writeFields(aVar);
            }
            pf pfVar = this.f244705u;
            if (pfVar != null && zArr[15]) {
                aVar.i(15, pfVar.computeSize());
                this.f244705u.writeFields(aVar);
            }
            zi ziVar = this.f244706v;
            if (ziVar != null && zArr[16]) {
                aVar.i(16, ziVar.computeSize());
                this.f244706v.writeFields(aVar);
            }
            if (zArr[17]) {
                aVar.e(17, this.f244707w);
            }
            gi giVar = this.f244708x;
            if (giVar != null && zArr[18]) {
                aVar.i(18, giVar.computeSize());
                this.f244708x.writeFields(aVar);
            }
            ql qlVar = this.f244709y;
            if (qlVar != null && zArr[19]) {
                aVar.i(19, qlVar.computeSize());
                this.f244709y.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f244691d) + 0 : 0;
            if (zArr[2]) {
                iH += gl5.a.e(2, this.f244692e);
            }
            sl slVar2 = this.f244693f;
            if (slVar2 != null && zArr[3]) {
                iH += gl5.a.i(3, slVar2.computeSize());
            }
            String str3 = this.f244694g;
            if (str3 != null && zArr[4]) {
                iH += gl5.a.j(4, str3);
            }
            vi viVar2 = this.f244695h;
            if (viVar2 != null && zArr[5]) {
                iH += gl5.a.i(5, viVar2.computeSize());
            }
            int iG = iH + gl5.a.g(6, 8, linkedList);
            ui uiVar2 = this.f244697m;
            if (uiVar2 != null && zArr[7]) {
                iG += gl5.a.i(7, uiVar2.computeSize());
            }
            w7 w7Var2 = this.f244698n;
            if (w7Var2 != null && zArr[8]) {
                iG += gl5.a.i(8, w7Var2.computeSize());
            }
            String str4 = this.f244699o;
            if (str4 != null && zArr[9]) {
                iG += gl5.a.j(9, str4);
            }
            ii iiVar2 = this.f244700p;
            if (iiVar2 != null && zArr[10]) {
                iG += gl5.a.i(10, iiVar2.computeSize());
            }
            p7 p7Var2 = this.f244701q;
            if (p7Var2 != null && zArr[11]) {
                iG += gl5.a.i(11, p7Var2.computeSize());
            }
            of ofVar2 = this.f244702r;
            if (ofVar2 != null && zArr[12]) {
                iG += gl5.a.i(12, ofVar2.computeSize());
            }
            ie ieVar2 = this.f244703s;
            if (ieVar2 != null && zArr[13]) {
                iG += gl5.a.i(13, ieVar2.computeSize());
            }
            gj gjVar2 = this.f244704t;
            if (gjVar2 != null && zArr[14]) {
                iG += gl5.a.i(14, gjVar2.computeSize());
            }
            pf pfVar2 = this.f244705u;
            if (pfVar2 != null && zArr[15]) {
                iG += gl5.a.i(15, pfVar2.computeSize());
            }
            zi ziVar2 = this.f244706v;
            if (ziVar2 != null && zArr[16]) {
                iG += gl5.a.i(16, ziVar2.computeSize());
            }
            if (zArr[17]) {
                iG += gl5.a.e(17, this.f244707w);
            }
            gi giVar2 = this.f244708x;
            if (giVar2 != null && zArr[18]) {
                iG += gl5.a.i(18, giVar2.computeSize());
            }
            ql qlVar2 = this.f244709y;
            return (qlVar2 == null || !zArr[19]) ? iG : iG + gl5.a.i(19, qlVar2.computeSize());
        }
        if (i16 == 2) {
            linkedList.clear();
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
                this.f244691d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244692e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    sl slVar3 = new sl();
                    if (bArr != null && bArr.length > 0) {
                        slVar3.parseFrom(bArr);
                    }
                    this.f244693f = slVar3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f244694g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    vi viVar3 = new vi();
                    if (bArr2 != null && bArr2.length > 0) {
                        viVar3.parseFrom(bArr2);
                    }
                    this.f244695h = viVar3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    sl slVar4 = new sl();
                    if (bArr3 != null && bArr3.length > 0) {
                        slVar4.parseFrom(bArr3);
                    }
                    linkedList.add(slVar4);
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    ui uiVar3 = new ui();
                    if (bArr4 != null && bArr4.length > 0) {
                        uiVar3.parseFrom(bArr4);
                    }
                    this.f244697m = uiVar3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    w7 w7Var3 = new w7();
                    if (bArr5 != null && bArr5.length > 0) {
                        w7Var3.parseFrom(bArr5);
                    }
                    this.f244698n = w7Var3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f244699o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    ii iiVar3 = new ii();
                    if (bArr6 != null && bArr6.length > 0) {
                        iiVar3.parseFrom(bArr6);
                    }
                    this.f244700p = iiVar3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    p7 p7Var3 = new p7();
                    if (bArr7 != null && bArr7.length > 0) {
                        p7Var3.parseFrom(bArr7);
                    }
                    this.f244701q = p7Var3;
                }
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    of ofVar3 = new of();
                    if (bArr8 != null && bArr8.length > 0) {
                        ofVar3.parseFrom(bArr8);
                    }
                    this.f244702r = ofVar3;
                }
                zArr[12] = true;
                return 0;
            case 13:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    ie ieVar3 = new ie();
                    if (bArr9 != null && bArr9.length > 0) {
                        ieVar3.parseFrom(bArr9);
                    }
                    this.f244703s = ieVar3;
                }
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    gj gjVar3 = new gj();
                    if (bArr10 != null && bArr10.length > 0) {
                        gjVar3.parseFrom(bArr10);
                    }
                    this.f244704t = gjVar3;
                }
                zArr[14] = true;
                return 0;
            case 15:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i39);
                    pf pfVar3 = new pf();
                    if (bArr11 != null && bArr11.length > 0) {
                        pfVar3.parseFrom(bArr11);
                    }
                    this.f244705u = pfVar3;
                }
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i46);
                    zi ziVar3 = new zi();
                    if (bArr12 != null && bArr12.length > 0) {
                        ziVar3.parseFrom(bArr12);
                    }
                    this.f244706v = ziVar3;
                }
                zArr[16] = true;
                return 0;
            case 17:
                this.f244707w = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i47 = 0; i47 < size13; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i47);
                    gi giVar3 = new gi();
                    if (bArr13 != null && bArr13.length > 0) {
                        giVar3.parseFrom(bArr13);
                    }
                    this.f244708x = giVar3;
                }
                zArr[18] = true;
                return 0;
            case 19:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i48 = 0; i48 < size14; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i48);
                    ql qlVar3 = new ql();
                    if (bArr14 != null && bArr14.length > 0) {
                        qlVar3.parseFrom(bArr14);
                    }
                    this.f244709y = qlVar3;
                }
                zArr[19] = true;
                return 0;
            default:
                return -1;
        }
    }
}
