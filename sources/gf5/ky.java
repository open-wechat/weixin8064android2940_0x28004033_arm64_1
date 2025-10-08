package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class ky extends yf5 {

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f241764e;

    /* renamed from: f */
    public boolean f241765f;

    /* renamed from: g */
    public String f241766g;

    /* renamed from: h */
    public String f241767h;

    /* renamed from: i */
    public gy f241768i;

    /* renamed from: m */
    public hy f241769m;

    /* renamed from: o */
    public uy f241771o;

    /* renamed from: p */
    public ry f241772p;

    /* renamed from: r */
    public boolean f241774r;

    /* renamed from: s */
    public o00 f241775s;

    /* renamed from: t */
    public ow f241776t;

    /* renamed from: d */
    public final LinkedList f241763d = new LinkedList();

    /* renamed from: n */
    public final LinkedList f241770n = new LinkedList();

    /* renamed from: q */
    public final LinkedList f241773q = new LinkedList();

    /* renamed from: u */
    public final LinkedList f241777u = new LinkedList();

    /* renamed from: v */
    public final LinkedList f241778v = new LinkedList();

    /* renamed from: w */
    public final boolean[] f241779w = new boolean[27];

    static {
        new ky();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public ky parseFrom(byte[] bArr) {
        return (ky) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ky)) {
            return false;
        }
        ky kyVar = (ky) fVar;
        return oy0.f.a(this.BaseResponse, kyVar.BaseResponse) && oy0.f.a(this.f241763d, kyVar.f241763d) && oy0.f.a(this.f241764e, kyVar.f241764e) && oy0.f.a(Boolean.valueOf(this.f241765f), Boolean.valueOf(kyVar.f241765f)) && oy0.f.a(this.f241766g, kyVar.f241766g) && oy0.f.a(this.f241767h, kyVar.f241767h) && oy0.f.a(this.f241768i, kyVar.f241768i) && oy0.f.a(this.f241769m, kyVar.f241769m) && oy0.f.a(this.f241770n, kyVar.f241770n) && oy0.f.a(this.f241771o, kyVar.f241771o) && oy0.f.a(this.f241772p, kyVar.f241772p) && oy0.f.a(this.f241773q, kyVar.f241773q) && oy0.f.a(Boolean.valueOf(this.f241774r), Boolean.valueOf(kyVar.f241774r)) && oy0.f.a(this.f241775s, kyVar.f241775s) && oy0.f.a(this.f241776t, kyVar.f241776t) && oy0.f.a(this.f241777u, kyVar.f241777u) && oy0.f.a(this.f241778v, kyVar.f241778v);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f241779w[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ky();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241778v;
        LinkedList linkedList2 = this.f241777u;
        LinkedList linkedList3 = this.f241773q;
        LinkedList linkedList4 = this.f241770n;
        LinkedList linkedList5 = this.f241763d;
        int i17 = 0;
        boolean[] zArr = this.f241779w;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList5);
            com.tencent.mm.protobuf.g gVar = this.f241764e;
            if (gVar != null && zArr[4]) {
                aVar.b(4, gVar);
            }
            if (zArr[5]) {
                aVar.a(5, this.f241765f);
            }
            String str = this.f241766g;
            if (str != null && zArr[6]) {
                aVar.j(6, str);
            }
            String str2 = this.f241767h;
            if (str2 != null && zArr[7]) {
                aVar.j(7, str2);
            }
            gy gyVar = this.f241768i;
            if (gyVar != null && zArr[8]) {
                aVar.i(8, gyVar.computeSize());
                this.f241768i.writeFields(aVar);
            }
            hy hyVar = this.f241769m;
            if (hyVar != null && zArr[12]) {
                aVar.i(12, hyVar.computeSize());
                this.f241769m.writeFields(aVar);
            }
            aVar.g(13, 8, linkedList4);
            uy uyVar = this.f241771o;
            if (uyVar != null && zArr[9]) {
                aVar.i(9, uyVar.computeSize());
                this.f241771o.writeFields(aVar);
            }
            ry ryVar = this.f241772p;
            if (ryVar != null && zArr[10]) {
                aVar.i(10, ryVar.computeSize());
                this.f241772p.writeFields(aVar);
            }
            aVar.g(11, 8, linkedList3);
            if (zArr[14]) {
                aVar.a(14, this.f241774r);
            }
            o00 o00Var = this.f241775s;
            if (o00Var != null && zArr[23]) {
                aVar.i(23, o00Var.computeSize());
                this.f241775s.writeFields(aVar);
            }
            ow owVar = this.f241776t;
            if (owVar != null && zArr[24]) {
                aVar.i(24, owVar.computeSize());
                this.f241776t.writeFields(aVar);
            }
            aVar.g(25, 8, linkedList2);
            aVar.g(26, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                i17 = gl5.a.i(1, kdVar2.computeSize()) + 0;
            }
            int iG = i17 + gl5.a.g(3, 8, linkedList5);
            com.tencent.mm.protobuf.g gVar2 = this.f241764e;
            if (gVar2 != null && zArr[4]) {
                iG += gl5.a.b(4, gVar2);
            }
            if (zArr[5]) {
                iG += gl5.a.a(5, this.f241765f);
            }
            String str3 = this.f241766g;
            if (str3 != null && zArr[6]) {
                iG += gl5.a.j(6, str3);
            }
            String str4 = this.f241767h;
            if (str4 != null && zArr[7]) {
                iG += gl5.a.j(7, str4);
            }
            gy gyVar2 = this.f241768i;
            if (gyVar2 != null && zArr[8]) {
                iG += gl5.a.i(8, gyVar2.computeSize());
            }
            hy hyVar2 = this.f241769m;
            if (hyVar2 != null && zArr[12]) {
                iG += gl5.a.i(12, hyVar2.computeSize());
            }
            int iG2 = iG + gl5.a.g(13, 8, linkedList4);
            uy uyVar2 = this.f241771o;
            if (uyVar2 != null && zArr[9]) {
                iG2 += gl5.a.i(9, uyVar2.computeSize());
            }
            ry ryVar2 = this.f241772p;
            if (ryVar2 != null && zArr[10]) {
                iG2 += gl5.a.i(10, ryVar2.computeSize());
            }
            int iG3 = iG2 + gl5.a.g(11, 8, linkedList3);
            if (zArr[14]) {
                iG3 += gl5.a.a(14, this.f241774r);
            }
            o00 o00Var2 = this.f241775s;
            if (o00Var2 != null && zArr[23]) {
                iG3 += gl5.a.i(23, o00Var2.computeSize());
            }
            ow owVar2 = this.f241776t;
            if (owVar2 != null && zArr[24]) {
                iG3 += gl5.a.i(24, owVar2.computeSize());
            }
            return iG3 + gl5.a.g(25, 8, linkedList2) + gl5.a.g(26, 8, linkedList);
        }
        if (i16 == 2) {
            linkedList5.clear();
            linkedList4.clear();
            linkedList3.clear();
            linkedList2.clear();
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
        if (iIntValue == 1) {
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
        }
        switch (iIntValue) {
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    ey eyVar = new ey();
                    if (bArr2 != null && bArr2.length > 0) {
                        eyVar.parseFrom(bArr2);
                    }
                    linkedList5.add(eyVar);
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f241764e = aVar3.d(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241765f = aVar3.c(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241766g = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f241767h = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    gy gyVar3 = new gy();
                    if (bArr3 != null && bArr3.length > 0) {
                        gyVar3.parseFrom(bArr3);
                    }
                    this.f241768i = gyVar3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    uy uyVar3 = new uy();
                    if (bArr4 != null && bArr4.length > 0) {
                        uyVar3.parseFrom(bArr4);
                    }
                    this.f241771o = uyVar3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    ry ryVar3 = new ry();
                    if (bArr5 != null && bArr5.length > 0) {
                        ryVar3.parseFrom(bArr5);
                    }
                    this.f241772p = ryVar3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    jy jyVar = new jy();
                    if (bArr6 != null && bArr6.length > 0) {
                        jyVar.parseFrom(bArr6);
                    }
                    linkedList3.add(jyVar);
                }
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    hy hyVar3 = new hy();
                    if (bArr7 != null && bArr7.length > 0) {
                        hyVar3.parseFrom(bArr7);
                    }
                    this.f241769m = hyVar3;
                }
                zArr[12] = true;
                return 0;
            case 13:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    hy hyVar4 = new hy();
                    if (bArr8 != null && bArr8.length > 0) {
                        hyVar4.parseFrom(bArr8);
                    }
                    linkedList4.add(hyVar4);
                }
                zArr[13] = true;
                return 0;
            case 14:
                this.f241774r = aVar3.c(iIntValue);
                zArr[14] = true;
                return 0;
            default:
                switch (iIntValue) {
                    case 23:
                        LinkedList linkedListJ9 = aVar3.j(iIntValue);
                        int size9 = linkedListJ9.size();
                        for (int i38 = 0; i38 < size9; i38++) {
                            byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                            o00 o00Var3 = new o00();
                            if (bArr9 != null && bArr9.length > 0) {
                                o00Var3.parseFrom(bArr9);
                            }
                            this.f241775s = o00Var3;
                        }
                        zArr[23] = true;
                        return 0;
                    case 24:
                        LinkedList linkedListJ10 = aVar3.j(iIntValue);
                        int size10 = linkedListJ10.size();
                        for (int i39 = 0; i39 < size10; i39++) {
                            byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                            ow owVar3 = new ow();
                            if (bArr10 != null && bArr10.length > 0) {
                                owVar3.parseFrom(bArr10);
                            }
                            this.f241776t = owVar3;
                        }
                        zArr[24] = true;
                        return 0;
                    case 25:
                        LinkedList linkedListJ11 = aVar3.j(iIntValue);
                        int size11 = linkedListJ11.size();
                        for (int i46 = 0; i46 < size11; i46++) {
                            byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                            ey eyVar2 = new ey();
                            if (bArr11 != null && bArr11.length > 0) {
                                eyVar2.parseFrom(bArr11);
                            }
                            linkedList2.add(eyVar2);
                        }
                        zArr[25] = true;
                        return 0;
                    case 26:
                        LinkedList linkedListJ12 = aVar3.j(iIntValue);
                        int size12 = linkedListJ12.size();
                        for (int i47 = 0; i47 < size12; i47++) {
                            byte[] bArr12 = (byte[]) linkedListJ12.get(i47);
                            iy iyVar = new iy();
                            if (bArr12 != null && bArr12.length > 0) {
                                iyVar.parseFrom(bArr12);
                            }
                            linkedList.add(iyVar);
                        }
                        zArr[26] = true;
                        return 0;
                    default:
                        return -1;
                }
        }
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f241779w[1] = true;
        return this;
    }
}
