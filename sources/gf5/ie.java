package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ie extends com.tencent.mm.protobuf.f {
    public jr A;
    public int B;
    public xd C;
    public int D;

    /* renamed from: d */
    public String f240987d;

    /* renamed from: e */
    public int f240988e;

    /* renamed from: f */
    public int f240989f;

    /* renamed from: h */
    public String f240991h;

    /* renamed from: i */
    public String f240992i;

    /* renamed from: m */
    public String f240993m;

    /* renamed from: o */
    public String f240995o;

    /* renamed from: r */
    public ir f240998r;

    /* renamed from: s */
    public String f240999s;

    /* renamed from: u */
    public com.tencent.mm.protobuf.g f241001u;

    /* renamed from: x */
    public me f241004x;

    /* renamed from: y */
    public int f241005y;

    /* renamed from: z */
    public ne f241006z;

    /* renamed from: g */
    public final LinkedList f240990g = new LinkedList();

    /* renamed from: n */
    public final LinkedList f240994n = new LinkedList();

    /* renamed from: p */
    public final LinkedList f240996p = new LinkedList();

    /* renamed from: q */
    public final LinkedList f240997q = new LinkedList();

    /* renamed from: t */
    public final LinkedList f241000t = new LinkedList();

    /* renamed from: v */
    public final LinkedList f241002v = new LinkedList();

    /* renamed from: w */
    public final LinkedList f241003w = new LinkedList();
    public final boolean[] E = new boolean[25];

    static {
        new ie();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public ie parseFrom(byte[] bArr) {
        return (ie) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ie)) {
            return false;
        }
        ie ieVar = (ie) fVar;
        return oy0.f.a(this.f240987d, ieVar.f240987d) && oy0.f.a(Integer.valueOf(this.f240988e), Integer.valueOf(ieVar.f240988e)) && oy0.f.a(Integer.valueOf(this.f240989f), Integer.valueOf(ieVar.f240989f)) && oy0.f.a(this.f240990g, ieVar.f240990g) && oy0.f.a(this.f240991h, ieVar.f240991h) && oy0.f.a(this.f240992i, ieVar.f240992i) && oy0.f.a(this.f240993m, ieVar.f240993m) && oy0.f.a(this.f240994n, ieVar.f240994n) && oy0.f.a(this.f240995o, ieVar.f240995o) && oy0.f.a(this.f240996p, ieVar.f240996p) && oy0.f.a(this.f240997q, ieVar.f240997q) && oy0.f.a(this.f240998r, ieVar.f240998r) && oy0.f.a(this.f240999s, ieVar.f240999s) && oy0.f.a(this.f241000t, ieVar.f241000t) && oy0.f.a(this.f241001u, ieVar.f241001u) && oy0.f.a(this.f241002v, ieVar.f241002v) && oy0.f.a(this.f241003w, ieVar.f241003w) && oy0.f.a(this.f241004x, ieVar.f241004x) && oy0.f.a(Integer.valueOf(this.f241005y), Integer.valueOf(ieVar.f241005y)) && oy0.f.a(this.f241006z, ieVar.f241006z) && oy0.f.a(this.A, ieVar.A) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(ieVar.B)) && oy0.f.a(this.C, ieVar.C) && oy0.f.a(Integer.valueOf(this.D), Integer.valueOf(ieVar.D));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ie();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240994n;
        LinkedList linkedList2 = this.f240990g;
        int iE = 0;
        boolean[] zArr = this.E;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240987d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f240988e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f240989f);
            }
            aVar.g(4, 1, linkedList2);
            String str2 = this.f240991h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            String str3 = this.f240992i;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            String str4 = this.f240993m;
            if (str4 != null && zArr[7]) {
                aVar.j(7, str4);
            }
            aVar.g(8, 1, linkedList);
            String str5 = this.f240995o;
            if (str5 != null && zArr[9]) {
                aVar.j(9, str5);
            }
            aVar.g(10, 8, this.f240996p);
            aVar.g(11, 1, this.f240997q);
            ir irVar = this.f240998r;
            if (irVar != null && zArr[12]) {
                aVar.i(12, irVar.computeSize());
                this.f240998r.writeFields(aVar);
            }
            String str6 = this.f240999s;
            if (str6 != null && zArr[13]) {
                aVar.j(13, str6);
            }
            aVar.g(14, 1, this.f241000t);
            com.tencent.mm.protobuf.g gVar = this.f241001u;
            if (gVar != null && zArr[15]) {
                aVar.b(15, gVar);
            }
            aVar.g(16, 8, this.f241002v);
            aVar.g(17, 8, this.f241003w);
            me meVar = this.f241004x;
            if (meVar != null && zArr[18]) {
                aVar.i(18, meVar.computeSize());
                this.f241004x.writeFields(aVar);
            }
            if (zArr[19]) {
                aVar.e(19, this.f241005y);
            }
            ne neVar = this.f241006z;
            if (neVar != null && zArr[20]) {
                aVar.i(20, neVar.computeSize());
                this.f241006z.writeFields(aVar);
            }
            jr jrVar = this.A;
            if (jrVar != null && zArr[21]) {
                aVar.i(21, jrVar.computeSize());
                this.A.writeFields(aVar);
            }
            if (zArr[22]) {
                aVar.e(22, this.B);
            }
            xd xdVar = this.C;
            if (xdVar != null && zArr[23]) {
                aVar.i(23, xdVar.computeSize());
                this.C.writeFields(aVar);
            }
            if (zArr[24]) {
                aVar.e(24, this.D);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f240987d;
            if (str7 != null && zArr[1]) {
                iE = gl5.a.j(1, str7) + 0;
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f240988e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f240989f);
            }
            int iG = iE + gl5.a.g(4, 1, linkedList2);
            String str8 = this.f240991h;
            if (str8 != null && zArr[5]) {
                iG += gl5.a.j(5, str8);
            }
            String str9 = this.f240992i;
            if (str9 != null && zArr[6]) {
                iG += gl5.a.j(6, str9);
            }
            String str10 = this.f240993m;
            if (str10 != null && zArr[7]) {
                iG += gl5.a.j(7, str10);
            }
            int iG2 = iG + gl5.a.g(8, 1, linkedList);
            String str11 = this.f240995o;
            if (str11 != null && zArr[9]) {
                iG2 += gl5.a.j(9, str11);
            }
            int iG3 = iG2 + gl5.a.g(10, 8, this.f240996p) + gl5.a.g(11, 1, this.f240997q);
            ir irVar2 = this.f240998r;
            if (irVar2 != null && zArr[12]) {
                iG3 += gl5.a.i(12, irVar2.computeSize());
            }
            String str12 = this.f240999s;
            if (str12 != null && zArr[13]) {
                iG3 += gl5.a.j(13, str12);
            }
            int iG4 = iG3 + gl5.a.g(14, 1, this.f241000t);
            com.tencent.mm.protobuf.g gVar2 = this.f241001u;
            if (gVar2 != null && zArr[15]) {
                iG4 += gl5.a.b(15, gVar2);
            }
            int iG5 = iG4 + gl5.a.g(16, 8, this.f241002v) + gl5.a.g(17, 8, this.f241003w);
            me meVar2 = this.f241004x;
            if (meVar2 != null && zArr[18]) {
                iG5 += gl5.a.i(18, meVar2.computeSize());
            }
            if (zArr[19]) {
                iG5 += gl5.a.e(19, this.f241005y);
            }
            ne neVar2 = this.f241006z;
            if (neVar2 != null && zArr[20]) {
                iG5 += gl5.a.i(20, neVar2.computeSize());
            }
            jr jrVar2 = this.A;
            if (jrVar2 != null && zArr[21]) {
                iG5 += gl5.a.i(21, jrVar2.computeSize());
            }
            if (zArr[22]) {
                iG5 += gl5.a.e(22, this.B);
            }
            xd xdVar2 = this.C;
            if (xdVar2 != null && zArr[23]) {
                iG5 += gl5.a.i(23, xdVar2.computeSize());
            }
            return zArr[24] ? iG5 + gl5.a.e(24, this.D) : iG5;
        }
        if (i16 == 2) {
            linkedList2.clear();
            linkedList.clear();
            this.f240996p.clear();
            this.f240997q.clear();
            this.f241000t.clear();
            this.f241002v.clear();
            this.f241003w.clear();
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
                this.f240987d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240988e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240989f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                linkedList2.add(aVar3.k(iIntValue));
                zArr[4] = true;
                return 0;
            case 5:
                this.f240991h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240992i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240993m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                linkedList.add(aVar3.k(iIntValue));
                zArr[8] = true;
                return 0;
            case 9:
                this.f240995o = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    oe oeVar = new oe();
                    if (bArr != null && bArr.length > 0) {
                        oeVar.parseFrom(bArr);
                    }
                    this.f240996p.add(oeVar);
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f240997q.add(aVar3.k(iIntValue));
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    ir irVar3 = new ir();
                    if (bArr2 != null && bArr2.length > 0) {
                        irVar3.parseFrom(bArr2);
                    }
                    this.f240998r = irVar3;
                }
                zArr[12] = true;
                return 0;
            case 13:
                this.f240999s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f241000t.add(aVar3.k(iIntValue));
                zArr[14] = true;
                return 0;
            case 15:
                this.f241001u = aVar3.d(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    ke keVar = new ke();
                    if (bArr3 != null && bArr3.length > 0) {
                        keVar.parseFrom(bArr3);
                    }
                    this.f241002v.add(keVar);
                }
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    qe qeVar = new qe();
                    if (bArr4 != null && bArr4.length > 0) {
                        qeVar.parseFrom(bArr4);
                    }
                    this.f241003w.add(qeVar);
                }
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    me meVar3 = new me();
                    if (bArr5 != null && bArr5.length > 0) {
                        meVar3.parseFrom(bArr5);
                    }
                    this.f241004x = meVar3;
                }
                zArr[18] = true;
                return 0;
            case 19:
                this.f241005y = aVar3.g(iIntValue);
                zArr[19] = true;
                return 0;
            case 20:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    ne neVar3 = new ne();
                    if (bArr6 != null && bArr6.length > 0) {
                        neVar3.parseFrom(bArr6);
                    }
                    this.f241006z = neVar3;
                }
                zArr[20] = true;
                return 0;
            case 21:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    jr jrVar3 = new jr();
                    if (bArr7 != null && bArr7.length > 0) {
                        jrVar3.parseFrom(bArr7);
                    }
                    this.A = jrVar3;
                }
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.g(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    xd xdVar3 = new xd();
                    if (bArr8 != null && bArr8.length > 0) {
                        xdVar3.parseFrom(bArr8);
                    }
                    this.C = xdVar3;
                }
                zArr[23] = true;
                return 0;
            case 24:
                this.D = aVar3.g(iIntValue);
                zArr[24] = true;
                return 0;
            default:
                return -1;
        }
    }
}
