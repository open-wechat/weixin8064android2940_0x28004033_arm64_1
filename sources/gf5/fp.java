package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class fp extends com.tencent.mm.protobuf.f {
    public gp A;
    public String B;
    public gp C;
    public gp D;
    public int E;

    /* renamed from: d */
    public long f240085d;

    /* renamed from: e */
    public String f240086e;

    /* renamed from: f */
    public String f240087f;

    /* renamed from: g */
    public int f240088g;

    /* renamed from: m */
    public com.tencent.mm.protobuf.g f240091m;

    /* renamed from: n */
    public int f240092n;

    /* renamed from: o */
    public boolean f240093o;

    /* renamed from: p */
    public int f240094p;

    /* renamed from: q */
    public boolean f240095q;

    /* renamed from: r */
    public String f240096r;

    /* renamed from: s */
    public int f240097s;

    /* renamed from: t */
    public String f240098t;

    /* renamed from: u */
    public long f240099u;

    /* renamed from: v */
    public String f240100v;

    /* renamed from: w */
    public wp f240101w;

    /* renamed from: x */
    public gp f240102x;

    /* renamed from: z */
    public gp f240104z;

    /* renamed from: h */
    public final LinkedList f240089h = new LinkedList();

    /* renamed from: i */
    public final LinkedList f240090i = new LinkedList();

    /* renamed from: y */
    public final LinkedList f240103y = new LinkedList();
    public final boolean[] F = new boolean[26];

    static {
        new fp();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public fp parseFrom(byte[] bArr) {
        return (fp) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fp)) {
            return false;
        }
        fp fpVar = (fp) fVar;
        return oy0.f.a(Long.valueOf(this.f240085d), Long.valueOf(fpVar.f240085d)) && oy0.f.a(this.f240086e, fpVar.f240086e) && oy0.f.a(this.f240087f, fpVar.f240087f) && oy0.f.a(Integer.valueOf(this.f240088g), Integer.valueOf(fpVar.f240088g)) && oy0.f.a(this.f240089h, fpVar.f240089h) && oy0.f.a(this.f240090i, fpVar.f240090i) && oy0.f.a(this.f240091m, fpVar.f240091m) && oy0.f.a(Integer.valueOf(this.f240092n), Integer.valueOf(fpVar.f240092n)) && oy0.f.a(Boolean.valueOf(this.f240093o), Boolean.valueOf(fpVar.f240093o)) && oy0.f.a(Integer.valueOf(this.f240094p), Integer.valueOf(fpVar.f240094p)) && oy0.f.a(Boolean.valueOf(this.f240095q), Boolean.valueOf(fpVar.f240095q)) && oy0.f.a(this.f240096r, fpVar.f240096r) && oy0.f.a(Integer.valueOf(this.f240097s), Integer.valueOf(fpVar.f240097s)) && oy0.f.a(this.f240098t, fpVar.f240098t) && oy0.f.a(Long.valueOf(this.f240099u), Long.valueOf(fpVar.f240099u)) && oy0.f.a(this.f240100v, fpVar.f240100v) && oy0.f.a(this.f240101w, fpVar.f240101w) && oy0.f.a(this.f240102x, fpVar.f240102x) && oy0.f.a(this.f240103y, fpVar.f240103y) && oy0.f.a(this.f240104z, fpVar.f240104z) && oy0.f.a(this.A, fpVar.A) && oy0.f.a(this.B, fpVar.B) && oy0.f.a(this.C, fpVar.C) && oy0.f.a(this.D, fpVar.D) && oy0.f.a(Integer.valueOf(this.E), Integer.valueOf(fpVar.E));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fp();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.F;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f240085d);
            }
            String str = this.f240086e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f240087f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.e(4, this.f240088g);
            }
            aVar.g(5, 8, this.f240089h);
            aVar.g(6, 2, this.f240090i);
            com.tencent.mm.protobuf.g gVar = this.f240091m;
            if (gVar != null && zArr[7]) {
                aVar.b(7, gVar);
            }
            if (zArr[8]) {
                aVar.e(8, this.f240092n);
            }
            if (zArr[9]) {
                aVar.a(9, this.f240093o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f240094p);
            }
            if (zArr[11]) {
                aVar.a(11, this.f240095q);
            }
            String str3 = this.f240096r;
            if (str3 != null && zArr[12]) {
                aVar.j(12, str3);
            }
            if (zArr[13]) {
                aVar.e(13, this.f240097s);
            }
            String str4 = this.f240098t;
            if (str4 != null && zArr[14]) {
                aVar.j(14, str4);
            }
            if (zArr[15]) {
                aVar.h(15, this.f240099u);
            }
            String str5 = this.f240100v;
            if (str5 != null && zArr[16]) {
                aVar.j(16, str5);
            }
            wp wpVar = this.f240101w;
            if (wpVar != null && zArr[17]) {
                aVar.i(17, wpVar.computeSize());
                this.f240101w.writeFields(aVar);
            }
            gp gpVar = this.f240102x;
            if (gpVar != null && zArr[18]) {
                aVar.i(18, gpVar.computeSize());
                this.f240102x.writeFields(aVar);
            }
            aVar.g(19, 8, this.f240103y);
            gp gpVar2 = this.f240104z;
            if (gpVar2 != null && zArr[20]) {
                aVar.i(20, gpVar2.computeSize());
                this.f240104z.writeFields(aVar);
            }
            gp gpVar3 = this.A;
            if (gpVar3 != null && zArr[21]) {
                aVar.i(21, gpVar3.computeSize());
                this.A.writeFields(aVar);
            }
            String str6 = this.B;
            if (str6 != null && zArr[22]) {
                aVar.j(22, str6);
            }
            gp gpVar4 = this.C;
            if (gpVar4 != null && zArr[23]) {
                aVar.i(23, gpVar4.computeSize());
                this.C.writeFields(aVar);
            }
            gp gpVar5 = this.D;
            if (gpVar5 != null && zArr[24]) {
                aVar.i(24, gpVar5.computeSize());
                this.D.writeFields(aVar);
            }
            if (zArr[25]) {
                aVar.e(25, this.E);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f240085d) + 0 : 0;
            String str7 = this.f240086e;
            if (str7 != null && zArr[2]) {
                iH += gl5.a.j(2, str7);
            }
            String str8 = this.f240087f;
            if (str8 != null && zArr[3]) {
                iH += gl5.a.j(3, str8);
            }
            if (zArr[4]) {
                iH += gl5.a.e(4, this.f240088g);
            }
            int iG = iH + gl5.a.g(5, 8, this.f240089h) + gl5.a.g(6, 2, this.f240090i);
            com.tencent.mm.protobuf.g gVar2 = this.f240091m;
            if (gVar2 != null && zArr[7]) {
                iG += gl5.a.b(7, gVar2);
            }
            if (zArr[8]) {
                iG += gl5.a.e(8, this.f240092n);
            }
            if (zArr[9]) {
                iG += gl5.a.a(9, this.f240093o);
            }
            if (zArr[10]) {
                iG += gl5.a.e(10, this.f240094p);
            }
            if (zArr[11]) {
                iG += gl5.a.a(11, this.f240095q);
            }
            String str9 = this.f240096r;
            if (str9 != null && zArr[12]) {
                iG += gl5.a.j(12, str9);
            }
            if (zArr[13]) {
                iG += gl5.a.e(13, this.f240097s);
            }
            String str10 = this.f240098t;
            if (str10 != null && zArr[14]) {
                iG += gl5.a.j(14, str10);
            }
            if (zArr[15]) {
                iG += gl5.a.h(15, this.f240099u);
            }
            String str11 = this.f240100v;
            if (str11 != null && zArr[16]) {
                iG += gl5.a.j(16, str11);
            }
            wp wpVar2 = this.f240101w;
            if (wpVar2 != null && zArr[17]) {
                iG += gl5.a.i(17, wpVar2.computeSize());
            }
            gp gpVar6 = this.f240102x;
            if (gpVar6 != null && zArr[18]) {
                iG += gl5.a.i(18, gpVar6.computeSize());
            }
            int iG2 = iG + gl5.a.g(19, 8, this.f240103y);
            gp gpVar7 = this.f240104z;
            if (gpVar7 != null && zArr[20]) {
                iG2 += gl5.a.i(20, gpVar7.computeSize());
            }
            gp gpVar8 = this.A;
            if (gpVar8 != null && zArr[21]) {
                iG2 += gl5.a.i(21, gpVar8.computeSize());
            }
            String str12 = this.B;
            if (str12 != null && zArr[22]) {
                iG2 += gl5.a.j(22, str12);
            }
            gp gpVar9 = this.C;
            if (gpVar9 != null && zArr[23]) {
                iG2 += gl5.a.i(23, gpVar9.computeSize());
            }
            gp gpVar10 = this.D;
            if (gpVar10 != null && zArr[24]) {
                iG2 += gl5.a.i(24, gpVar10.computeSize());
            }
            return zArr[25] ? iG2 + gl5.a.e(25, this.E) : iG2;
        }
        if (i16 == 2) {
            this.f240089h.clear();
            this.f240090i.clear();
            this.f240103y.clear();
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
                this.f240085d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240086e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240087f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240088g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    sl slVar = new sl();
                    if (bArr != null && bArr.length > 0) {
                        slVar.parseFrom(bArr);
                    }
                    this.f240089h.add(slVar);
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f240090i.add(Integer.valueOf(aVar3.g(iIntValue)));
                zArr[6] = true;
                return 0;
            case 7:
                this.f240091m = aVar3.d(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f240092n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f240093o = aVar3.c(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f240094p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f240095q = aVar3.c(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f240096r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f240097s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f240098t = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f240099u = aVar3.i(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f240100v = aVar3.k(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    wp wpVar3 = new wp();
                    if (bArr2 != null && bArr2.length > 0) {
                        wpVar3.parseFrom(bArr2);
                    }
                    this.f240101w = wpVar3;
                }
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    gp gpVar11 = new gp();
                    if (bArr3 != null && bArr3.length > 0) {
                        gpVar11.parseFrom(bArr3);
                    }
                    this.f240102x = gpVar11;
                }
                zArr[18] = true;
                return 0;
            case 19:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    gp gpVar12 = new gp();
                    if (bArr4 != null && bArr4.length > 0) {
                        gpVar12.parseFrom(bArr4);
                    }
                    this.f240103y.add(gpVar12);
                }
                zArr[19] = true;
                return 0;
            case 20:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    gp gpVar13 = new gp();
                    if (bArr5 != null && bArr5.length > 0) {
                        gpVar13.parseFrom(bArr5);
                    }
                    this.f240104z = gpVar13;
                }
                zArr[20] = true;
                return 0;
            case 21:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    gp gpVar14 = new gp();
                    if (bArr6 != null && bArr6.length > 0) {
                        gpVar14.parseFrom(bArr6);
                    }
                    this.A = gpVar14;
                }
                zArr[21] = true;
                return 0;
            case 22:
                this.B = aVar3.k(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    gp gpVar15 = new gp();
                    if (bArr7 != null && bArr7.length > 0) {
                        gpVar15.parseFrom(bArr7);
                    }
                    this.C = gpVar15;
                }
                zArr[23] = true;
                return 0;
            case 24:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    gp gpVar16 = new gp();
                    if (bArr8 != null && bArr8.length > 0) {
                        gpVar16.parseFrom(bArr8);
                    }
                    this.D = gpVar16;
                }
                zArr[24] = true;
                return 0;
            case 25:
                this.E = aVar3.g(iIntValue);
                zArr[25] = true;
                return 0;
            default:
                return -1;
        }
    }
}
