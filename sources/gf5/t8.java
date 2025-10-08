package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class t8 extends com.tencent.mm.protobuf.f {
    public com.tencent.mm.protobuf.g A;
    public p8 B;
    public final boolean[] C = new boolean[25];

    /* renamed from: d */
    public long f244552d;

    /* renamed from: e */
    public String f244553e;

    /* renamed from: f */
    public String f244554f;

    /* renamed from: g */
    public String f244555g;

    /* renamed from: h */
    public int f244556h;

    /* renamed from: i */
    public int f244557i;

    /* renamed from: m */
    public int f244558m;

    /* renamed from: n */
    public int f244559n;

    /* renamed from: o */
    public long f244560o;

    /* renamed from: p */
    public s8 f244561p;

    /* renamed from: q */
    public r8 f244562q;

    /* renamed from: r */
    public int f244563r;

    /* renamed from: s */
    public com.tencent.mm.protobuf.g f244564s;

    /* renamed from: t */
    public boolean f244565t;

    /* renamed from: u */
    public String f244566u;

    /* renamed from: v */
    public String f244567v;

    /* renamed from: w */
    public int f244568w;

    /* renamed from: x */
    public int f244569x;

    /* renamed from: y */
    public ol f244570y;

    /* renamed from: z */
    public int f244571z;

    static {
        new t8();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public t8 parseFrom(byte[] bArr) {
        return (t8) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t8)) {
            return false;
        }
        t8 t8Var = (t8) fVar;
        return oy0.f.a(Long.valueOf(this.f244552d), Long.valueOf(t8Var.f244552d)) && oy0.f.a(this.f244553e, t8Var.f244553e) && oy0.f.a(this.f244554f, t8Var.f244554f) && oy0.f.a(this.f244555g, t8Var.f244555g) && oy0.f.a(Integer.valueOf(this.f244556h), Integer.valueOf(t8Var.f244556h)) && oy0.f.a(Integer.valueOf(this.f244557i), Integer.valueOf(t8Var.f244557i)) && oy0.f.a(Integer.valueOf(this.f244558m), Integer.valueOf(t8Var.f244558m)) && oy0.f.a(Integer.valueOf(this.f244559n), Integer.valueOf(t8Var.f244559n)) && oy0.f.a(Long.valueOf(this.f244560o), Long.valueOf(t8Var.f244560o)) && oy0.f.a(this.f244561p, t8Var.f244561p) && oy0.f.a(this.f244562q, t8Var.f244562q) && oy0.f.a(Integer.valueOf(this.f244563r), Integer.valueOf(t8Var.f244563r)) && oy0.f.a(this.f244564s, t8Var.f244564s) && oy0.f.a(Boolean.valueOf(this.f244565t), Boolean.valueOf(t8Var.f244565t)) && oy0.f.a(this.f244566u, t8Var.f244566u) && oy0.f.a(this.f244567v, t8Var.f244567v) && oy0.f.a(Integer.valueOf(this.f244568w), Integer.valueOf(t8Var.f244568w)) && oy0.f.a(Integer.valueOf(this.f244569x), Integer.valueOf(t8Var.f244569x)) && oy0.f.a(this.f244570y, t8Var.f244570y) && oy0.f.a(Integer.valueOf(this.f244571z), Integer.valueOf(t8Var.f244571z)) && oy0.f.a(this.A, t8Var.A) && oy0.f.a(this.B, t8Var.B);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t8();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        s8 s8Var;
        boolean[] zArr = this.C;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f244552d);
            }
            String str = this.f244553e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f244554f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f244555g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            if (zArr[5]) {
                aVar.e(5, this.f244556h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f244557i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f244558m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f244559n);
            }
            if (zArr[9]) {
                aVar.h(9, this.f244560o);
            }
            s8 s8Var2 = this.f244561p;
            if (s8Var2 != null && zArr[10]) {
                aVar.e(10, s8Var2.f244203d);
            }
            r8 r8Var = this.f244562q;
            if (r8Var != null && zArr[11]) {
                aVar.e(11, r8Var.f243936d);
            }
            if (zArr[12]) {
                aVar.e(12, this.f244563r);
            }
            com.tencent.mm.protobuf.g gVar = this.f244564s;
            if (gVar != null && zArr[13]) {
                aVar.b(13, gVar);
            }
            if (zArr[14]) {
                aVar.a(14, this.f244565t);
            }
            String str4 = this.f244566u;
            if (str4 != null && zArr[15]) {
                aVar.j(15, str4);
            }
            String str5 = this.f244567v;
            if (str5 != null && zArr[16]) {
                aVar.j(16, str5);
            }
            if (zArr[17]) {
                aVar.e(17, this.f244568w);
            }
            if (zArr[18]) {
                aVar.e(18, this.f244569x);
            }
            ol olVar = this.f244570y;
            if (olVar != null && zArr[20]) {
                aVar.i(20, olVar.computeSize());
                this.f244570y.writeFields(aVar);
            }
            if (zArr[22]) {
                aVar.e(22, this.f244571z);
            }
            com.tencent.mm.protobuf.g gVar2 = this.A;
            if (gVar2 != null && zArr[23]) {
                aVar.b(23, gVar2);
            }
            p8 p8Var = this.B;
            if (p8Var != null && zArr[24]) {
                aVar.i(24, p8Var.computeSize());
                this.B.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f244552d) + 0 : 0;
            String str6 = this.f244553e;
            if (str6 != null && zArr[2]) {
                iH += gl5.a.j(2, str6);
            }
            String str7 = this.f244554f;
            if (str7 != null && zArr[3]) {
                iH += gl5.a.j(3, str7);
            }
            String str8 = this.f244555g;
            if (str8 != null && zArr[4]) {
                iH += gl5.a.j(4, str8);
            }
            if (zArr[5]) {
                iH += gl5.a.e(5, this.f244556h);
            }
            if (zArr[6]) {
                iH += gl5.a.e(6, this.f244557i);
            }
            if (zArr[7]) {
                iH += gl5.a.e(7, this.f244558m);
            }
            if (zArr[8]) {
                iH += gl5.a.e(8, this.f244559n);
            }
            if (zArr[9]) {
                iH += gl5.a.h(9, this.f244560o);
            }
            s8 s8Var3 = this.f244561p;
            if (s8Var3 != null && zArr[10]) {
                iH += gl5.a.e(10, s8Var3.f244203d);
            }
            r8 r8Var2 = this.f244562q;
            if (r8Var2 != null && zArr[11]) {
                iH += gl5.a.e(11, r8Var2.f243936d);
            }
            if (zArr[12]) {
                iH += gl5.a.e(12, this.f244563r);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f244564s;
            if (gVar3 != null && zArr[13]) {
                iH += gl5.a.b(13, gVar3);
            }
            if (zArr[14]) {
                iH += gl5.a.a(14, this.f244565t);
            }
            String str9 = this.f244566u;
            if (str9 != null && zArr[15]) {
                iH += gl5.a.j(15, str9);
            }
            String str10 = this.f244567v;
            if (str10 != null && zArr[16]) {
                iH += gl5.a.j(16, str10);
            }
            if (zArr[17]) {
                iH += gl5.a.e(17, this.f244568w);
            }
            if (zArr[18]) {
                iH += gl5.a.e(18, this.f244569x);
            }
            ol olVar2 = this.f244570y;
            if (olVar2 != null && zArr[20]) {
                iH += gl5.a.i(20, olVar2.computeSize());
            }
            if (zArr[22]) {
                iH += gl5.a.e(22, this.f244571z);
            }
            com.tencent.mm.protobuf.g gVar4 = this.A;
            if (gVar4 != null && zArr[23]) {
                iH += gl5.a.b(23, gVar4);
            }
            p8 p8Var2 = this.B;
            return (p8Var2 == null || !zArr[24]) ? iH : iH + gl5.a.i(24, p8Var2.computeSize());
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
                this.f244552d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244553e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244554f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244555g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244556h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244557i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244558m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f244559n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f244560o = aVar3.i(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                switch (aVar3.g(iIntValue)) {
                    case 0:
                        s8Var = s8.CollectionType_Unknow;
                        break;
                    case 1:
                        s8Var = s8.CollectionType_Author;
                        break;
                    case 2:
                        s8Var = s8.CollectionType_Smart;
                        break;
                    case 3:
                        s8Var = s8.CollectionType_AuthorAudio;
                        break;
                    case 4:
                        s8Var = s8.CollectionType_Course;
                        break;
                    case 5:
                        s8Var = s8.CollectionType_Drama;
                        break;
                    case 6:
                        s8Var = s8.CollectionType_AudioRss;
                        break;
                    case 7:
                        s8Var = s8.CollectionType_FinderSmart;
                        break;
                    default:
                        s8Var = null;
                        break;
                }
                this.f244561p = s8Var;
                zArr[10] = true;
                return 0;
            case 11:
                int iG = aVar3.g(iIntValue);
                this.f244562q = iG != 0 ? iG != 1 ? iG != 2 ? null : r8.CollectionEnterType_Passive : r8.CollectionEnterType_Active : r8.CollectionEnterType_Unknow;
                zArr[11] = true;
                return 0;
            case 12:
                this.f244563r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f244564s = aVar3.d(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f244565t = aVar3.c(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f244566u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f244567v = aVar3.k(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f244568w = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f244569x = aVar3.g(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
            case 21:
            default:
                return -1;
            case 20:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    ol olVar3 = new ol();
                    if (bArr != null && bArr.length > 0) {
                        olVar3.parseFrom(bArr);
                    }
                    this.f244570y = olVar3;
                }
                zArr[20] = true;
                return 0;
            case 22:
                this.f244571z = aVar3.g(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                this.A = aVar3.d(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    p8 p8Var3 = new p8();
                    if (bArr2 != null && bArr2.length > 0) {
                        p8Var3.parseFrom(bArr2);
                    }
                    this.B = p8Var3;
                }
                zArr[24] = true;
                return 0;
        }
    }
}
