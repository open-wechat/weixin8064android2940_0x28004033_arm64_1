package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class hg extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240711d;

    /* renamed from: e, reason: collision with root package name */
    public fg f240712e;

    /* renamed from: f, reason: collision with root package name */
    public fg f240713f;

    /* renamed from: g, reason: collision with root package name */
    public fg f240714g;

    /* renamed from: h, reason: collision with root package name */
    public fg f240715h;

    /* renamed from: i, reason: collision with root package name */
    public float f240716i;

    /* renamed from: m, reason: collision with root package name */
    public String f240717m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f240718n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f240719o;

    /* renamed from: p, reason: collision with root package name */
    public String f240720p;

    /* renamed from: q, reason: collision with root package name */
    public String f240721q;

    /* renamed from: r, reason: collision with root package name */
    public String f240722r;

    /* renamed from: s, reason: collision with root package name */
    public int f240723s;

    /* renamed from: t, reason: collision with root package name */
    public fg f240724t;

    /* renamed from: u, reason: collision with root package name */
    public fg f240725u;

    /* renamed from: v, reason: collision with root package name */
    public fg f240726v;

    /* renamed from: w, reason: collision with root package name */
    public fg f240727w;

    /* renamed from: x, reason: collision with root package name */
    public fg f240728x;

    /* renamed from: y, reason: collision with root package name */
    public String f240729y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean[] f240730z = new boolean[20];

    static {
        new hg();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public hg parseFrom(byte[] bArr) {
        return (hg) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hg)) {
            return false;
        }
        hg hgVar = (hg) fVar;
        return oy0.f.a(this.f240711d, hgVar.f240711d) && oy0.f.a(this.f240712e, hgVar.f240712e) && oy0.f.a(this.f240713f, hgVar.f240713f) && oy0.f.a(this.f240714g, hgVar.f240714g) && oy0.f.a(this.f240715h, hgVar.f240715h) && oy0.f.a(Float.valueOf(this.f240716i), Float.valueOf(hgVar.f240716i)) && oy0.f.a(this.f240717m, hgVar.f240717m) && oy0.f.a(Boolean.valueOf(this.f240718n), Boolean.valueOf(hgVar.f240718n)) && oy0.f.a(Boolean.valueOf(this.f240719o), Boolean.valueOf(hgVar.f240719o)) && oy0.f.a(this.f240720p, hgVar.f240720p) && oy0.f.a(this.f240721q, hgVar.f240721q) && oy0.f.a(this.f240722r, hgVar.f240722r) && oy0.f.a(Integer.valueOf(this.f240723s), Integer.valueOf(hgVar.f240723s)) && oy0.f.a(this.f240724t, hgVar.f240724t) && oy0.f.a(this.f240725u, hgVar.f240725u) && oy0.f.a(this.f240726v, hgVar.f240726v) && oy0.f.a(this.f240727w, hgVar.f240727w) && oy0.f.a(this.f240728x, hgVar.f240728x) && oy0.f.a(this.f240729y, hgVar.f240729y);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new hg();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f240730z;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240711d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            fg fgVar = this.f240712e;
            if (fgVar != null && zArr[2]) {
                aVar.i(2, fgVar.computeSize());
                this.f240712e.writeFields(aVar);
            }
            fg fgVar2 = this.f240713f;
            if (fgVar2 != null && zArr[3]) {
                aVar.i(3, fgVar2.computeSize());
                this.f240713f.writeFields(aVar);
            }
            fg fgVar3 = this.f240714g;
            if (fgVar3 != null && zArr[4]) {
                aVar.i(4, fgVar3.computeSize());
                this.f240714g.writeFields(aVar);
            }
            fg fgVar4 = this.f240715h;
            if (fgVar4 != null && zArr[5]) {
                aVar.i(5, fgVar4.computeSize());
                this.f240715h.writeFields(aVar);
            }
            if (zArr[6]) {
                aVar.d(6, this.f240716i);
            }
            String str2 = this.f240717m;
            if (str2 != null && zArr[7]) {
                aVar.j(7, str2);
            }
            if (zArr[8]) {
                aVar.a(8, this.f240718n);
            }
            if (zArr[9]) {
                aVar.a(9, this.f240719o);
            }
            String str3 = this.f240720p;
            if (str3 != null && zArr[10]) {
                aVar.j(10, str3);
            }
            String str4 = this.f240721q;
            if (str4 != null && zArr[11]) {
                aVar.j(11, str4);
            }
            String str5 = this.f240722r;
            if (str5 != null && zArr[12]) {
                aVar.j(12, str5);
            }
            if (zArr[13]) {
                aVar.e(13, this.f240723s);
            }
            fg fgVar5 = this.f240724t;
            if (fgVar5 != null && zArr[14]) {
                aVar.i(14, fgVar5.computeSize());
                this.f240724t.writeFields(aVar);
            }
            fg fgVar6 = this.f240725u;
            if (fgVar6 != null && zArr[15]) {
                aVar.i(15, fgVar6.computeSize());
                this.f240725u.writeFields(aVar);
            }
            fg fgVar7 = this.f240726v;
            if (fgVar7 != null && zArr[16]) {
                aVar.i(16, fgVar7.computeSize());
                this.f240726v.writeFields(aVar);
            }
            fg fgVar8 = this.f240727w;
            if (fgVar8 != null && zArr[17]) {
                aVar.i(17, fgVar8.computeSize());
                this.f240727w.writeFields(aVar);
            }
            fg fgVar9 = this.f240728x;
            if (fgVar9 != null && zArr[18]) {
                aVar.i(18, fgVar9.computeSize());
                this.f240728x.writeFields(aVar);
            }
            String str6 = this.f240729y;
            if (str6 != null && zArr[19]) {
                aVar.j(19, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f240711d;
            if (str7 != null && zArr[1]) {
                i17 = gl5.a.j(1, str7) + 0;
            }
            fg fgVar10 = this.f240712e;
            if (fgVar10 != null && zArr[2]) {
                i17 += gl5.a.i(2, fgVar10.computeSize());
            }
            fg fgVar11 = this.f240713f;
            if (fgVar11 != null && zArr[3]) {
                i17 += gl5.a.i(3, fgVar11.computeSize());
            }
            fg fgVar12 = this.f240714g;
            if (fgVar12 != null && zArr[4]) {
                i17 += gl5.a.i(4, fgVar12.computeSize());
            }
            fg fgVar13 = this.f240715h;
            if (fgVar13 != null && zArr[5]) {
                i17 += gl5.a.i(5, fgVar13.computeSize());
            }
            if (zArr[6]) {
                i17 += gl5.a.d(6, this.f240716i);
            }
            String str8 = this.f240717m;
            if (str8 != null && zArr[7]) {
                i17 += gl5.a.j(7, str8);
            }
            if (zArr[8]) {
                i17 += gl5.a.a(8, this.f240718n);
            }
            if (zArr[9]) {
                i17 += gl5.a.a(9, this.f240719o);
            }
            String str9 = this.f240720p;
            if (str9 != null && zArr[10]) {
                i17 += gl5.a.j(10, str9);
            }
            String str10 = this.f240721q;
            if (str10 != null && zArr[11]) {
                i17 += gl5.a.j(11, str10);
            }
            String str11 = this.f240722r;
            if (str11 != null && zArr[12]) {
                i17 += gl5.a.j(12, str11);
            }
            if (zArr[13]) {
                i17 += gl5.a.e(13, this.f240723s);
            }
            fg fgVar14 = this.f240724t;
            if (fgVar14 != null && zArr[14]) {
                i17 += gl5.a.i(14, fgVar14.computeSize());
            }
            fg fgVar15 = this.f240725u;
            if (fgVar15 != null && zArr[15]) {
                i17 += gl5.a.i(15, fgVar15.computeSize());
            }
            fg fgVar16 = this.f240726v;
            if (fgVar16 != null && zArr[16]) {
                i17 += gl5.a.i(16, fgVar16.computeSize());
            }
            fg fgVar17 = this.f240727w;
            if (fgVar17 != null && zArr[17]) {
                i17 += gl5.a.i(17, fgVar17.computeSize());
            }
            fg fgVar18 = this.f240728x;
            if (fgVar18 != null && zArr[18]) {
                i17 += gl5.a.i(18, fgVar18.computeSize());
            }
            String str12 = this.f240729y;
            return (str12 == null || !zArr[19]) ? i17 : i17 + gl5.a.j(19, str12);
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
                this.f240711d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    fg fgVar19 = new fg();
                    if (bArr != null && bArr.length > 0) {
                        fgVar19.parseFrom(bArr);
                    }
                    this.f240712e = fgVar19;
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    fg fgVar20 = new fg();
                    if (bArr2 != null && bArr2.length > 0) {
                        fgVar20.parseFrom(bArr2);
                    }
                    this.f240713f = fgVar20;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    fg fgVar21 = new fg();
                    if (bArr3 != null && bArr3.length > 0) {
                        fgVar21.parseFrom(bArr3);
                    }
                    this.f240714g = fgVar21;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    fg fgVar22 = new fg();
                    if (bArr4 != null && bArr4.length > 0) {
                        fgVar22.parseFrom(bArr4);
                    }
                    this.f240715h = fgVar22;
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f240716i = aVar3.f(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240717m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f240718n = aVar3.c(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f240719o = aVar3.c(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f240720p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f240721q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f240722r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f240723s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    fg fgVar23 = new fg();
                    if (bArr5 != null && bArr5.length > 0) {
                        fgVar23.parseFrom(bArr5);
                    }
                    this.f240724t = fgVar23;
                }
                zArr[14] = true;
                return 0;
            case 15:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    fg fgVar24 = new fg();
                    if (bArr6 != null && bArr6.length > 0) {
                        fgVar24.parseFrom(bArr6);
                    }
                    this.f240725u = fgVar24;
                }
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    fg fgVar25 = new fg();
                    if (bArr7 != null && bArr7.length > 0) {
                        fgVar25.parseFrom(bArr7);
                    }
                    this.f240726v = fgVar25;
                }
                zArr[16] = true;
                return 0;
            case 17:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    fg fgVar26 = new fg();
                    if (bArr8 != null && bArr8.length > 0) {
                        fgVar26.parseFrom(bArr8);
                    }
                    this.f240727w = fgVar26;
                }
                zArr[17] = true;
                return 0;
            case 18:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    fg fgVar27 = new fg();
                    if (bArr9 != null && bArr9.length > 0) {
                        fgVar27.parseFrom(bArr9);
                    }
                    this.f240728x = fgVar27;
                }
                zArr[18] = true;
                return 0;
            case 19:
                this.f240729y = aVar3.k(iIntValue);
                zArr[19] = true;
                return 0;
            default:
                return -1;
        }
    }
}
