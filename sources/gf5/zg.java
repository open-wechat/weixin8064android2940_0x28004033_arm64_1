package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class zg extends com.tencent.mm.protobuf.f {
    public xd A;
    public String B;
    public xd C;

    /* renamed from: d, reason: collision with root package name */
    public String f246656d;

    /* renamed from: e, reason: collision with root package name */
    public int f246657e;

    /* renamed from: f, reason: collision with root package name */
    public vf f246658f;

    /* renamed from: g, reason: collision with root package name */
    public vf f246659g;

    /* renamed from: h, reason: collision with root package name */
    public int f246660h;

    /* renamed from: i, reason: collision with root package name */
    public ni f246661i;

    /* renamed from: n, reason: collision with root package name */
    public ch f246663n;

    /* renamed from: o, reason: collision with root package name */
    public kf f246664o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f246665p;

    /* renamed from: q, reason: collision with root package name */
    public fv f246666q;

    /* renamed from: r, reason: collision with root package name */
    public yg f246667r;

    /* renamed from: s, reason: collision with root package name */
    public ah f246668s;

    /* renamed from: u, reason: collision with root package name */
    public mh f246670u;

    /* renamed from: v, reason: collision with root package name */
    public lf f246671v;

    /* renamed from: w, reason: collision with root package name */
    public xg f246672w;

    /* renamed from: y, reason: collision with root package name */
    public ei f246674y;

    /* renamed from: z, reason: collision with root package name */
    public double f246675z;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f246662m = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public final LinkedList f246669t = new LinkedList();

    /* renamed from: x, reason: collision with root package name */
    public final LinkedList f246673x = new LinkedList();
    public final boolean[] D = new boolean[24];

    static {
        new zg();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public zg parseFrom(byte[] bArr) {
        return (zg) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zg)) {
            return false;
        }
        zg zgVar = (zg) fVar;
        return oy0.f.a(this.f246656d, zgVar.f246656d) && oy0.f.a(Integer.valueOf(this.f246657e), Integer.valueOf(zgVar.f246657e)) && oy0.f.a(this.f246658f, zgVar.f246658f) && oy0.f.a(this.f246659g, zgVar.f246659g) && oy0.f.a(Integer.valueOf(this.f246660h), Integer.valueOf(zgVar.f246660h)) && oy0.f.a(this.f246661i, zgVar.f246661i) && oy0.f.a(this.f246662m, zgVar.f246662m) && oy0.f.a(this.f246663n, zgVar.f246663n) && oy0.f.a(this.f246664o, zgVar.f246664o) && oy0.f.a(Boolean.valueOf(this.f246665p), Boolean.valueOf(zgVar.f246665p)) && oy0.f.a(this.f246666q, zgVar.f246666q) && oy0.f.a(this.f246667r, zgVar.f246667r) && oy0.f.a(this.f246668s, zgVar.f246668s) && oy0.f.a(this.f246669t, zgVar.f246669t) && oy0.f.a(this.f246670u, zgVar.f246670u) && oy0.f.a(this.f246671v, zgVar.f246671v) && oy0.f.a(this.f246672w, zgVar.f246672w) && oy0.f.a(this.f246673x, zgVar.f246673x) && oy0.f.a(this.f246674y, zgVar.f246674y) && oy0.f.a(Double.valueOf(this.f246675z), Double.valueOf(zgVar.f246675z)) && oy0.f.a(this.A, zgVar.A) && oy0.f.a(this.B, zgVar.B) && oy0.f.a(this.C, zgVar.C);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new zg();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.D;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246656d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f246657e);
            }
            vf vfVar = this.f246658f;
            if (vfVar != null && zArr[3]) {
                aVar.i(3, vfVar.computeSize());
                this.f246658f.writeFields(aVar);
            }
            vf vfVar2 = this.f246659g;
            if (vfVar2 != null && zArr[4]) {
                aVar.i(4, vfVar2.computeSize());
                this.f246659g.writeFields(aVar);
            }
            if (zArr[5]) {
                aVar.e(5, this.f246660h);
            }
            ni niVar = this.f246661i;
            if (niVar != null && zArr[6]) {
                aVar.i(6, niVar.computeSize());
                this.f246661i.writeFields(aVar);
            }
            aVar.g(7, 8, this.f246662m);
            ch chVar = this.f246663n;
            if (chVar != null && zArr[8]) {
                aVar.i(8, chVar.computeSize());
                this.f246663n.writeFields(aVar);
            }
            kf kfVar = this.f246664o;
            if (kfVar != null && zArr[9]) {
                aVar.i(9, kfVar.computeSize());
                this.f246664o.writeFields(aVar);
            }
            if (zArr[10]) {
                aVar.a(10, this.f246665p);
            }
            fv fvVar = this.f246666q;
            if (fvVar != null && zArr[11]) {
                aVar.i(11, fvVar.computeSize());
                this.f246666q.writeFields(aVar);
            }
            yg ygVar = this.f246667r;
            if (ygVar != null && zArr[12]) {
                aVar.i(12, ygVar.computeSize());
                this.f246667r.writeFields(aVar);
            }
            ah ahVar = this.f246668s;
            if (ahVar != null && zArr[13]) {
                aVar.i(13, ahVar.computeSize());
                this.f246668s.writeFields(aVar);
            }
            aVar.g(14, 8, this.f246669t);
            mh mhVar = this.f246670u;
            if (mhVar != null && zArr[15]) {
                aVar.i(15, mhVar.computeSize());
                this.f246670u.writeFields(aVar);
            }
            lf lfVar = this.f246671v;
            if (lfVar != null && zArr[16]) {
                aVar.i(16, lfVar.computeSize());
                this.f246671v.writeFields(aVar);
            }
            xg xgVar = this.f246672w;
            if (xgVar != null && zArr[17]) {
                aVar.i(17, xgVar.computeSize());
                this.f246672w.writeFields(aVar);
            }
            aVar.g(18, 8, this.f246673x);
            ei eiVar = this.f246674y;
            if (eiVar != null && zArr[19]) {
                aVar.i(19, eiVar.computeSize());
                this.f246674y.writeFields(aVar);
            }
            if (zArr[20]) {
                aVar.c(20, this.f246675z);
            }
            xd xdVar = this.A;
            if (xdVar != null && zArr[21]) {
                aVar.i(21, xdVar.computeSize());
                this.A.writeFields(aVar);
            }
            String str2 = this.B;
            if (str2 != null && zArr[22]) {
                aVar.j(22, str2);
            }
            xd xdVar2 = this.C;
            if (xdVar2 != null && zArr[23]) {
                aVar.i(23, xdVar2.computeSize());
                this.C.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f246656d;
            if (str3 != null && zArr[1]) {
                i17 = gl5.a.j(1, str3) + 0;
            }
            if (zArr[2]) {
                i17 += gl5.a.e(2, this.f246657e);
            }
            vf vfVar3 = this.f246658f;
            if (vfVar3 != null && zArr[3]) {
                i17 += gl5.a.i(3, vfVar3.computeSize());
            }
            vf vfVar4 = this.f246659g;
            if (vfVar4 != null && zArr[4]) {
                i17 += gl5.a.i(4, vfVar4.computeSize());
            }
            if (zArr[5]) {
                i17 += gl5.a.e(5, this.f246660h);
            }
            ni niVar2 = this.f246661i;
            if (niVar2 != null && zArr[6]) {
                i17 += gl5.a.i(6, niVar2.computeSize());
            }
            int iG = i17 + gl5.a.g(7, 8, this.f246662m);
            ch chVar2 = this.f246663n;
            if (chVar2 != null && zArr[8]) {
                iG += gl5.a.i(8, chVar2.computeSize());
            }
            kf kfVar2 = this.f246664o;
            if (kfVar2 != null && zArr[9]) {
                iG += gl5.a.i(9, kfVar2.computeSize());
            }
            if (zArr[10]) {
                iG += gl5.a.a(10, this.f246665p);
            }
            fv fvVar2 = this.f246666q;
            if (fvVar2 != null && zArr[11]) {
                iG += gl5.a.i(11, fvVar2.computeSize());
            }
            yg ygVar2 = this.f246667r;
            if (ygVar2 != null && zArr[12]) {
                iG += gl5.a.i(12, ygVar2.computeSize());
            }
            ah ahVar2 = this.f246668s;
            if (ahVar2 != null && zArr[13]) {
                iG += gl5.a.i(13, ahVar2.computeSize());
            }
            int iG2 = iG + gl5.a.g(14, 8, this.f246669t);
            mh mhVar2 = this.f246670u;
            if (mhVar2 != null && zArr[15]) {
                iG2 += gl5.a.i(15, mhVar2.computeSize());
            }
            lf lfVar2 = this.f246671v;
            if (lfVar2 != null && zArr[16]) {
                iG2 += gl5.a.i(16, lfVar2.computeSize());
            }
            xg xgVar2 = this.f246672w;
            if (xgVar2 != null && zArr[17]) {
                iG2 += gl5.a.i(17, xgVar2.computeSize());
            }
            int iG3 = iG2 + gl5.a.g(18, 8, this.f246673x);
            ei eiVar2 = this.f246674y;
            if (eiVar2 != null && zArr[19]) {
                iG3 += gl5.a.i(19, eiVar2.computeSize());
            }
            if (zArr[20]) {
                iG3 += gl5.a.c(20, this.f246675z);
            }
            xd xdVar3 = this.A;
            if (xdVar3 != null && zArr[21]) {
                iG3 += gl5.a.i(21, xdVar3.computeSize());
            }
            String str4 = this.B;
            if (str4 != null && zArr[22]) {
                iG3 += gl5.a.j(22, str4);
            }
            xd xdVar4 = this.C;
            return (xdVar4 == null || !zArr[23]) ? iG3 : iG3 + gl5.a.i(23, xdVar4.computeSize());
        }
        if (i16 == 2) {
            this.f246662m.clear();
            this.f246669t.clear();
            this.f246673x.clear();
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
                this.f246656d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f246657e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    vf vfVar5 = new vf();
                    if (bArr != null && bArr.length > 0) {
                        vfVar5.parseFrom(bArr);
                    }
                    this.f246658f = vfVar5;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    vf vfVar6 = new vf();
                    if (bArr2 != null && bArr2.length > 0) {
                        vfVar6.parseFrom(bArr2);
                    }
                    this.f246659g = vfVar6;
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f246660h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    ni niVar3 = new ni();
                    if (bArr3 != null && bArr3.length > 0) {
                        niVar3.parseFrom(bArr3);
                    }
                    this.f246661i = niVar3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    vg vgVar = new vg();
                    if (bArr4 != null && bArr4.length > 0) {
                        vgVar.parseFrom(bArr4);
                    }
                    this.f246662m.add(vgVar);
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    ch chVar3 = new ch();
                    if (bArr5 != null && bArr5.length > 0) {
                        chVar3.parseFrom(bArr5);
                    }
                    this.f246663n = chVar3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    kf kfVar3 = new kf();
                    if (bArr6 != null && bArr6.length > 0) {
                        kfVar3.parseFrom(bArr6);
                    }
                    this.f246664o = kfVar3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f246665p = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    fv fvVar3 = new fv();
                    if (bArr7 != null && bArr7.length > 0) {
                        fvVar3.parseFrom(bArr7);
                    }
                    this.f246666q = fvVar3;
                }
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    yg ygVar3 = new yg();
                    if (bArr8 != null && bArr8.length > 0) {
                        ygVar3.parseFrom(bArr8);
                    }
                    this.f246667r = ygVar3;
                }
                zArr[12] = true;
                return 0;
            case 13:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    ah ahVar3 = new ah();
                    if (bArr9 != null && bArr9.length > 0) {
                        ahVar3.parseFrom(bArr9);
                    }
                    this.f246668s = ahVar3;
                }
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    ch chVar4 = new ch();
                    if (bArr10 != null && bArr10.length > 0) {
                        chVar4.parseFrom(bArr10);
                    }
                    this.f246669t.add(chVar4);
                }
                zArr[14] = true;
                return 0;
            case 15:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    mh mhVar3 = new mh();
                    if (bArr11 != null && bArr11.length > 0) {
                        mhVar3.parseFrom(bArr11);
                    }
                    this.f246670u = mhVar3;
                }
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i47);
                    lf lfVar3 = new lf();
                    if (bArr12 != null && bArr12.length > 0) {
                        lfVar3.parseFrom(bArr12);
                    }
                    this.f246671v = lfVar3;
                }
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i48);
                    xg xgVar3 = new xg();
                    if (bArr13 != null && bArr13.length > 0) {
                        xgVar3.parseFrom(bArr13);
                    }
                    this.f246672w = xgVar3;
                }
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr14 = (byte[]) linkedListJ14.get(i49);
                    dh dhVar = new dh();
                    if (bArr14 != null && bArr14.length > 0) {
                        dhVar.parseFrom(bArr14);
                    }
                    this.f246673x.add(dhVar);
                }
                zArr[18] = true;
                return 0;
            case 19:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i56 = 0; i56 < size15; i56++) {
                    byte[] bArr15 = (byte[]) linkedListJ15.get(i56);
                    ei eiVar3 = new ei();
                    if (bArr15 != null && bArr15.length > 0) {
                        eiVar3.parseFrom(bArr15);
                    }
                    this.f246674y = eiVar3;
                }
                zArr[19] = true;
                return 0;
            case 20:
                this.f246675z = aVar3.e(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i57 = 0; i57 < size16; i57++) {
                    byte[] bArr16 = (byte[]) linkedListJ16.get(i57);
                    xd xdVar5 = new xd();
                    if (bArr16 != null && bArr16.length > 0) {
                        xdVar5.parseFrom(bArr16);
                    }
                    this.A = xdVar5;
                }
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.k(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                LinkedList linkedListJ17 = aVar3.j(iIntValue);
                int size17 = linkedListJ17.size();
                for (int i58 = 0; i58 < size17; i58++) {
                    byte[] bArr17 = (byte[]) linkedListJ17.get(i58);
                    xd xdVar6 = new xd();
                    if (bArr17 != null && bArr17.length > 0) {
                        xdVar6.parseFrom(bArr17);
                    }
                    this.C = xdVar6;
                }
                zArr[23] = true;
                return 0;
            default:
                return -1;
        }
    }
}
