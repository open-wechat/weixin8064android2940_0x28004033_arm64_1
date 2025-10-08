package vv2;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class h extends com.tencent.mm.protobuf.f {
    public int A;
    public e3 B;

    /* renamed from: d */
    public String f386430d;

    /* renamed from: e */
    public String f386431e;

    /* renamed from: f */
    public String f386432f;

    /* renamed from: g */
    public String f386433g;

    /* renamed from: h */
    public String f386434h;

    /* renamed from: i */
    public String f386435i;

    /* renamed from: m */
    public String f386436m;

    /* renamed from: n */
    public int f386437n;

    /* renamed from: o */
    public b0 f386438o;

    /* renamed from: p */
    public int f386439p;

    /* renamed from: q */
    public int f386440q;

    /* renamed from: r */
    public String f386441r;

    /* renamed from: s */
    public boolean f386442s;

    /* renamed from: u */
    public boolean f386444u;

    /* renamed from: v */
    public int f386445v;

    /* renamed from: w */
    public boolean f386446w;

    /* renamed from: x */
    public boolean f386447x;

    /* renamed from: y */
    public boolean f386448y;

    /* renamed from: z */
    public s3 f386449z;

    /* renamed from: t */
    public final LinkedList f386443t = new LinkedList();
    public final LinkedList C = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h)) {
            return false;
        }
        h hVar = (h) fVar;
        return oy0.f.a(this.f386430d, hVar.f386430d) && oy0.f.a(this.f386431e, hVar.f386431e) && oy0.f.a(this.f386432f, hVar.f386432f) && oy0.f.a(this.f386433g, hVar.f386433g) && oy0.f.a(this.f386434h, hVar.f386434h) && oy0.f.a(this.f386435i, hVar.f386435i) && oy0.f.a(this.f386436m, hVar.f386436m) && oy0.f.a(Integer.valueOf(this.f386437n), Integer.valueOf(hVar.f386437n)) && oy0.f.a(this.f386438o, hVar.f386438o) && oy0.f.a(Integer.valueOf(this.f386439p), Integer.valueOf(hVar.f386439p)) && oy0.f.a(Integer.valueOf(this.f386440q), Integer.valueOf(hVar.f386440q)) && oy0.f.a(this.f386441r, hVar.f386441r) && oy0.f.a(Boolean.valueOf(this.f386442s), Boolean.valueOf(hVar.f386442s)) && oy0.f.a(this.f386443t, hVar.f386443t) && oy0.f.a(Boolean.valueOf(this.f386444u), Boolean.valueOf(hVar.f386444u)) && oy0.f.a(Integer.valueOf(this.f386445v), Integer.valueOf(hVar.f386445v)) && oy0.f.a(Boolean.valueOf(this.f386446w), Boolean.valueOf(hVar.f386446w)) && oy0.f.a(Boolean.valueOf(this.f386447x), Boolean.valueOf(hVar.f386447x)) && oy0.f.a(Boolean.valueOf(this.f386448y), Boolean.valueOf(hVar.f386448y)) && oy0.f.a(this.f386449z, hVar.f386449z) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(hVar.A)) && oy0.f.a(this.B, hVar.B) && oy0.f.a(this.C, hVar.C);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.C;
        LinkedList linkedList2 = this.f386443t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386430d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386431e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386432f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f386433g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f386434h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f386435i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            String str7 = this.f386436m;
            if (str7 != null) {
                aVar.j(7, str7);
            }
            aVar.e(8, this.f386437n);
            b0 b0Var = this.f386438o;
            if (b0Var != null) {
                aVar.i(9, b0Var.computeSize());
                this.f386438o.writeFields(aVar);
            }
            aVar.e(10, this.f386439p);
            aVar.e(11, this.f386440q);
            String str8 = this.f386441r;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            aVar.a(13, this.f386442s);
            aVar.g(14, 1, linkedList2);
            aVar.a(15, this.f386444u);
            aVar.e(16, this.f386445v);
            aVar.a(17, this.f386446w);
            aVar.a(18, this.f386447x);
            aVar.a(19, this.f386448y);
            s3 s3Var = this.f386449z;
            if (s3Var != null) {
                aVar.i(20, s3Var.computeSize());
                this.f386449z.writeFields(aVar);
            }
            aVar.e(21, this.A);
            e3 e3Var = this.B;
            if (e3Var != null) {
                aVar.i(22, e3Var.computeSize());
                this.B.writeFields(aVar);
            }
            aVar.g(23, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f386430d;
            int iJ = str9 != null ? gl5.a.j(1, str9) + 0 : 0;
            String str10 = this.f386431e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            String str11 = this.f386432f;
            if (str11 != null) {
                iJ += gl5.a.j(3, str11);
            }
            String str12 = this.f386433g;
            if (str12 != null) {
                iJ += gl5.a.j(4, str12);
            }
            String str13 = this.f386434h;
            if (str13 != null) {
                iJ += gl5.a.j(5, str13);
            }
            String str14 = this.f386435i;
            if (str14 != null) {
                iJ += gl5.a.j(6, str14);
            }
            String str15 = this.f386436m;
            if (str15 != null) {
                iJ += gl5.a.j(7, str15);
            }
            int iE = iJ + gl5.a.e(8, this.f386437n);
            b0 b0Var2 = this.f386438o;
            if (b0Var2 != null) {
                iE += gl5.a.i(9, b0Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(10, this.f386439p) + gl5.a.e(11, this.f386440q);
            String str16 = this.f386441r;
            if (str16 != null) {
                iE2 += gl5.a.j(12, str16);
            }
            int iA = iE2 + gl5.a.a(13, this.f386442s) + gl5.a.g(14, 1, linkedList2) + gl5.a.a(15, this.f386444u) + gl5.a.e(16, this.f386445v) + gl5.a.a(17, this.f386446w) + gl5.a.a(18, this.f386447x) + gl5.a.a(19, this.f386448y);
            s3 s3Var2 = this.f386449z;
            if (s3Var2 != null) {
                iA += gl5.a.i(20, s3Var2.computeSize());
            }
            int iE3 = iA + gl5.a.e(21, this.A);
            e3 e3Var2 = this.B;
            if (e3Var2 != null) {
                iE3 += gl5.a.i(22, e3Var2.computeSize());
            }
            return iE3 + gl5.a.g(23, 1, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        h hVar = (h) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                hVar.f386430d = aVar3.k(iIntValue);
                return 0;
            case 2:
                hVar.f386431e = aVar3.k(iIntValue);
                return 0;
            case 3:
                hVar.f386432f = aVar3.k(iIntValue);
                return 0;
            case 4:
                hVar.f386433g = aVar3.k(iIntValue);
                return 0;
            case 5:
                hVar.f386434h = aVar3.k(iIntValue);
                return 0;
            case 6:
                hVar.f386435i = aVar3.k(iIntValue);
                return 0;
            case 7:
                hVar.f386436m = aVar3.k(iIntValue);
                return 0;
            case 8:
                hVar.f386437n = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    b0 b0Var3 = new b0();
                    if (bArr2 != null && bArr2.length > 0) {
                        b0Var3.parseFrom(bArr2);
                    }
                    hVar.f386438o = b0Var3;
                }
                return 0;
            case 10:
                hVar.f386439p = aVar3.g(iIntValue);
                return 0;
            case 11:
                hVar.f386440q = aVar3.g(iIntValue);
                return 0;
            case 12:
                hVar.f386441r = aVar3.k(iIntValue);
                return 0;
            case 13:
                hVar.f386442s = aVar3.c(iIntValue);
                return 0;
            case 14:
                hVar.f386443t.add(aVar3.k(iIntValue));
                return 0;
            case 15:
                hVar.f386444u = aVar3.c(iIntValue);
                return 0;
            case 16:
                hVar.f386445v = aVar3.g(iIntValue);
                return 0;
            case 17:
                hVar.f386446w = aVar3.c(iIntValue);
                return 0;
            case 18:
                hVar.f386447x = aVar3.c(iIntValue);
                return 0;
            case 19:
                hVar.f386448y = aVar3.c(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    s3 s3Var3 = new s3();
                    if (bArr3 != null && bArr3.length > 0) {
                        s3Var3.parseFrom(bArr3);
                    }
                    hVar.f386449z = s3Var3;
                }
                return 0;
            case 21:
                hVar.A = aVar3.g(iIntValue);
                return 0;
            case 22:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    e3 e3Var3 = new e3();
                    if (bArr4 != null && bArr4.length > 0) {
                        e3Var3.parseFrom(bArr4);
                    }
                    hVar.B = e3Var3;
                }
                return 0;
            case 23:
                hVar.C.add(aVar3.k(iIntValue));
                return 0;
            default:
                return -1;
        }
    }
}
