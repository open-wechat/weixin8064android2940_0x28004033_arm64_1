package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class sy extends com.tencent.mm.protobuf.f {
    public int A;
    public String B;
    public int C;
    public ty D;
    public final boolean[] E = new boolean[26];

    /* renamed from: d */
    public String f244416d;

    /* renamed from: e */
    public String f244417e;

    /* renamed from: f */
    public String f244418f;

    /* renamed from: g */
    public String f244419g;

    /* renamed from: h */
    public String f244420h;

    /* renamed from: i */
    public int f244421i;

    /* renamed from: m */
    public String f244422m;

    /* renamed from: n */
    public String f244423n;

    /* renamed from: o */
    public boolean f244424o;

    /* renamed from: p */
    public mw f244425p;

    /* renamed from: q */
    public com.tencent.mm.protobuf.g f244426q;

    /* renamed from: r */
    public String f244427r;

    /* renamed from: s */
    public float f244428s;

    /* renamed from: t */
    public float f244429t;

    /* renamed from: u */
    public String f244430u;

    /* renamed from: v */
    public String f244431v;

    /* renamed from: w */
    public int f244432w;

    /* renamed from: x */
    public String f244433x;

    /* renamed from: y */
    public long f244434y;

    /* renamed from: z */
    public long f244435z;

    static {
        new sy();
    }

    public String b() {
        return this.E[2] ? this.f244417e : "";
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c */
    public sy parseFrom(byte[] bArr) {
        return (sy) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sy)) {
            return false;
        }
        sy syVar = (sy) fVar;
        return oy0.f.a(this.f244416d, syVar.f244416d) && oy0.f.a(this.f244417e, syVar.f244417e) && oy0.f.a(this.f244418f, syVar.f244418f) && oy0.f.a(this.f244419g, syVar.f244419g) && oy0.f.a(this.f244420h, syVar.f244420h) && oy0.f.a(Integer.valueOf(this.f244421i), Integer.valueOf(syVar.f244421i)) && oy0.f.a(this.f244422m, syVar.f244422m) && oy0.f.a(this.f244423n, syVar.f244423n) && oy0.f.a(Boolean.valueOf(this.f244424o), Boolean.valueOf(syVar.f244424o)) && oy0.f.a(this.f244425p, syVar.f244425p) && oy0.f.a(this.f244426q, syVar.f244426q) && oy0.f.a(this.f244427r, syVar.f244427r) && oy0.f.a(Float.valueOf(this.f244428s), Float.valueOf(syVar.f244428s)) && oy0.f.a(Float.valueOf(this.f244429t), Float.valueOf(syVar.f244429t)) && oy0.f.a(this.f244430u, syVar.f244430u) && oy0.f.a(this.f244431v, syVar.f244431v) && oy0.f.a(Integer.valueOf(this.f244432w), Integer.valueOf(syVar.f244432w)) && oy0.f.a(this.f244433x, syVar.f244433x) && oy0.f.a(Long.valueOf(this.f244434y), Long.valueOf(syVar.f244434y)) && oy0.f.a(Long.valueOf(this.f244435z), Long.valueOf(syVar.f244435z)) && oy0.f.a(Integer.valueOf(this.A), Integer.valueOf(syVar.A)) && oy0.f.a(this.B, syVar.B) && oy0.f.a(Integer.valueOf(this.C), Integer.valueOf(syVar.C)) && oy0.f.a(this.D, syVar.D);
    }

    public sy d(String str) {
        this.f244419g = str;
        this.E[4] = true;
        return this;
    }

    public sy e(String str) {
        this.f244420h = str;
        this.E[5] = true;
        return this;
    }

    public sy f(String str) {
        this.f244417e = str;
        this.E[2] = true;
        return this;
    }

    public sy g(String str) {
        this.f244416d = str;
        this.E[1] = true;
        return this;
    }

    public String getTid() {
        return this.E[1] ? this.f244416d : "";
    }

    public sy i(String str) {
        this.f244418f = str;
        this.E[3] = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new sy();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.E;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244416d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f244417e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f244418f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f244419g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f244420h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            if (zArr[6]) {
                aVar.e(6, this.f244421i);
            }
            String str6 = this.f244422m;
            if (str6 != null && zArr[7]) {
                aVar.j(7, str6);
            }
            String str7 = this.f244423n;
            if (str7 != null && zArr[8]) {
                aVar.j(8, str7);
            }
            if (zArr[9]) {
                aVar.a(9, this.f244424o);
            }
            mw mwVar = this.f244425p;
            if (mwVar != null && zArr[10]) {
                aVar.i(10, mwVar.computeSize());
                this.f244425p.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f244426q;
            if (gVar != null && zArr[11]) {
                aVar.b(11, gVar);
            }
            String str8 = this.f244427r;
            if (str8 != null && zArr[12]) {
                aVar.j(12, str8);
            }
            if (zArr[13]) {
                aVar.d(13, this.f244428s);
            }
            if (zArr[14]) {
                aVar.d(14, this.f244429t);
            }
            String str9 = this.f244430u;
            if (str9 != null && zArr[15]) {
                aVar.j(15, str9);
            }
            String str10 = this.f244431v;
            if (str10 != null && zArr[16]) {
                aVar.j(16, str10);
            }
            if (zArr[17]) {
                aVar.e(17, this.f244432w);
            }
            String str11 = this.f244433x;
            if (str11 != null && zArr[18]) {
                aVar.j(18, str11);
            }
            if (zArr[20]) {
                aVar.h(20, this.f244434y);
            }
            if (zArr[21]) {
                aVar.h(21, this.f244435z);
            }
            if (zArr[22]) {
                aVar.e(22, this.A);
            }
            String str12 = this.B;
            if (str12 != null && zArr[23]) {
                aVar.j(23, str12);
            }
            if (zArr[24]) {
                aVar.e(24, this.C);
            }
            ty tyVar = this.D;
            if (tyVar != null && zArr[25]) {
                aVar.i(25, tyVar.computeSize());
                this.D.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str13 = this.f244416d;
            if (str13 != null && zArr[1]) {
                iE = gl5.a.j(1, str13) + 0;
            }
            String str14 = this.f244417e;
            if (str14 != null && zArr[2]) {
                iE += gl5.a.j(2, str14);
            }
            String str15 = this.f244418f;
            if (str15 != null && zArr[3]) {
                iE += gl5.a.j(3, str15);
            }
            String str16 = this.f244419g;
            if (str16 != null && zArr[4]) {
                iE += gl5.a.j(4, str16);
            }
            String str17 = this.f244420h;
            if (str17 != null && zArr[5]) {
                iE += gl5.a.j(5, str17);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f244421i);
            }
            String str18 = this.f244422m;
            if (str18 != null && zArr[7]) {
                iE += gl5.a.j(7, str18);
            }
            String str19 = this.f244423n;
            if (str19 != null && zArr[8]) {
                iE += gl5.a.j(8, str19);
            }
            if (zArr[9]) {
                iE += gl5.a.a(9, this.f244424o);
            }
            mw mwVar2 = this.f244425p;
            if (mwVar2 != null && zArr[10]) {
                iE += gl5.a.i(10, mwVar2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f244426q;
            if (gVar2 != null && zArr[11]) {
                iE += gl5.a.b(11, gVar2);
            }
            String str20 = this.f244427r;
            if (str20 != null && zArr[12]) {
                iE += gl5.a.j(12, str20);
            }
            if (zArr[13]) {
                iE += gl5.a.d(13, this.f244428s);
            }
            if (zArr[14]) {
                iE += gl5.a.d(14, this.f244429t);
            }
            String str21 = this.f244430u;
            if (str21 != null && zArr[15]) {
                iE += gl5.a.j(15, str21);
            }
            String str22 = this.f244431v;
            if (str22 != null && zArr[16]) {
                iE += gl5.a.j(16, str22);
            }
            if (zArr[17]) {
                iE += gl5.a.e(17, this.f244432w);
            }
            String str23 = this.f244433x;
            if (str23 != null && zArr[18]) {
                iE += gl5.a.j(18, str23);
            }
            if (zArr[20]) {
                iE += gl5.a.h(20, this.f244434y);
            }
            if (zArr[21]) {
                iE += gl5.a.h(21, this.f244435z);
            }
            if (zArr[22]) {
                iE += gl5.a.e(22, this.A);
            }
            String str24 = this.B;
            if (str24 != null && zArr[23]) {
                iE += gl5.a.j(23, str24);
            }
            if (zArr[24]) {
                iE += gl5.a.e(24, this.C);
            }
            ty tyVar2 = this.D;
            return (tyVar2 == null || !zArr[25]) ? iE : iE + gl5.a.i(25, tyVar2.computeSize());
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
                this.f244416d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244417e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244418f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244419g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244420h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244421i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244422m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f244423n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f244424o = aVar3.c(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    mw mwVar3 = new mw();
                    if (bArr != null && bArr.length > 0) {
                        mwVar3.parseFrom(bArr);
                    }
                    this.f244425p = mwVar3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f244426q = aVar3.d(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f244427r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f244428s = aVar3.f(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f244429t = aVar3.f(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f244430u = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f244431v = aVar3.k(iIntValue);
                zArr[16] = true;
                return 0;
            case 17:
                this.f244432w = aVar3.g(iIntValue);
                zArr[17] = true;
                return 0;
            case 18:
                this.f244433x = aVar3.k(iIntValue);
                zArr[18] = true;
                return 0;
            case 19:
            default:
                return -1;
            case 20:
                this.f244434y = aVar3.i(iIntValue);
                zArr[20] = true;
                return 0;
            case 21:
                this.f244435z = aVar3.i(iIntValue);
                zArr[21] = true;
                return 0;
            case 22:
                this.A = aVar3.g(iIntValue);
                zArr[22] = true;
                return 0;
            case 23:
                this.B = aVar3.k(iIntValue);
                zArr[23] = true;
                return 0;
            case 24:
                this.C = aVar3.g(iIntValue);
                zArr[24] = true;
                return 0;
            case 25:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    ty tyVar3 = new ty();
                    if (bArr2 != null && bArr2.length > 0) {
                        tyVar3.parseFrom(bArr2);
                    }
                    this.D = tyVar3;
                }
                zArr[25] = true;
                return 0;
        }
    }
}
