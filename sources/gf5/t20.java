package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class t20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244490d;

    /* renamed from: e, reason: collision with root package name */
    public String f244491e;

    /* renamed from: f, reason: collision with root package name */
    public String f244492f;

    /* renamed from: g, reason: collision with root package name */
    public String f244493g;

    /* renamed from: h, reason: collision with root package name */
    public String f244494h;

    /* renamed from: i, reason: collision with root package name */
    public String f244495i;

    /* renamed from: m, reason: collision with root package name */
    public int f244496m;

    /* renamed from: n, reason: collision with root package name */
    public String f244497n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f244498o;

    /* renamed from: p, reason: collision with root package name */
    public int f244499p;

    /* renamed from: q, reason: collision with root package name */
    public int f244500q;

    /* renamed from: r, reason: collision with root package name */
    public int f244501r;

    /* renamed from: s, reason: collision with root package name */
    public int f244502s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f244503t;

    /* renamed from: u, reason: collision with root package name */
    public a20 f244504u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean[] f244505v = new boolean[17];

    static {
        new t20();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public t20 parseFrom(byte[] bArr) {
        return (t20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t20)) {
            return false;
        }
        t20 t20Var = (t20) fVar;
        return oy0.f.a(this.f244490d, t20Var.f244490d) && oy0.f.a(this.f244491e, t20Var.f244491e) && oy0.f.a(this.f244492f, t20Var.f244492f) && oy0.f.a(this.f244493g, t20Var.f244493g) && oy0.f.a(this.f244494h, t20Var.f244494h) && oy0.f.a(this.f244495i, t20Var.f244495i) && oy0.f.a(Integer.valueOf(this.f244496m), Integer.valueOf(t20Var.f244496m)) && oy0.f.a(this.f244497n, t20Var.f244497n) && oy0.f.a(Boolean.valueOf(this.f244498o), Boolean.valueOf(t20Var.f244498o)) && oy0.f.a(Integer.valueOf(this.f244499p), Integer.valueOf(t20Var.f244499p)) && oy0.f.a(Integer.valueOf(this.f244500q), Integer.valueOf(t20Var.f244500q)) && oy0.f.a(Integer.valueOf(this.f244501r), Integer.valueOf(t20Var.f244501r)) && oy0.f.a(Integer.valueOf(this.f244502s), Integer.valueOf(t20Var.f244502s)) && oy0.f.a(Boolean.valueOf(this.f244503t), Boolean.valueOf(t20Var.f244503t)) && oy0.f.a(this.f244504u, t20Var.f244504u);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iA = 0;
        boolean[] zArr = this.f244505v;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244490d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f244491e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f244492f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f244493g;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            String str5 = this.f244494h;
            if (str5 != null && zArr[6]) {
                aVar.j(6, str5);
            }
            String str6 = this.f244495i;
            if (str6 != null && zArr[7]) {
                aVar.j(7, str6);
            }
            if (zArr[8]) {
                aVar.e(8, this.f244496m);
            }
            String str7 = this.f244497n;
            if (str7 != null && zArr[9]) {
                aVar.j(9, str7);
            }
            if (zArr[10]) {
                aVar.a(10, this.f244498o);
            }
            if (zArr[11]) {
                aVar.e(11, this.f244499p);
            }
            if (zArr[12]) {
                aVar.e(12, this.f244500q);
            }
            if (zArr[13]) {
                aVar.e(13, this.f244501r);
            }
            if (zArr[14]) {
                aVar.e(14, this.f244502s);
            }
            if (zArr[15]) {
                aVar.a(15, this.f244503t);
            }
            a20 a20Var = this.f244504u;
            if (a20Var != null && zArr[16]) {
                aVar.i(16, a20Var.computeSize());
                this.f244504u.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f244490d;
            if (str8 != null && zArr[1]) {
                iA = gl5.a.j(1, str8) + 0;
            }
            String str9 = this.f244491e;
            if (str9 != null && zArr[2]) {
                iA += gl5.a.j(2, str9);
            }
            String str10 = this.f244492f;
            if (str10 != null && zArr[3]) {
                iA += gl5.a.j(3, str10);
            }
            String str11 = this.f244493g;
            if (str11 != null && zArr[5]) {
                iA += gl5.a.j(5, str11);
            }
            String str12 = this.f244494h;
            if (str12 != null && zArr[6]) {
                iA += gl5.a.j(6, str12);
            }
            String str13 = this.f244495i;
            if (str13 != null && zArr[7]) {
                iA += gl5.a.j(7, str13);
            }
            if (zArr[8]) {
                iA += gl5.a.e(8, this.f244496m);
            }
            String str14 = this.f244497n;
            if (str14 != null && zArr[9]) {
                iA += gl5.a.j(9, str14);
            }
            if (zArr[10]) {
                iA += gl5.a.a(10, this.f244498o);
            }
            if (zArr[11]) {
                iA += gl5.a.e(11, this.f244499p);
            }
            if (zArr[12]) {
                iA += gl5.a.e(12, this.f244500q);
            }
            if (zArr[13]) {
                iA += gl5.a.e(13, this.f244501r);
            }
            if (zArr[14]) {
                iA += gl5.a.e(14, this.f244502s);
            }
            if (zArr[15]) {
                iA += gl5.a.a(15, this.f244503t);
            }
            a20 a20Var2 = this.f244504u;
            return (a20Var2 == null || !zArr[16]) ? iA : iA + gl5.a.i(16, a20Var2.computeSize());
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
                this.f244490d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244491e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244492f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
            default:
                return -1;
            case 5:
                this.f244493g = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244494h = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244495i = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f244496m = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f244497n = aVar3.k(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f244498o = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f244499p = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f244500q = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f244501r = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f244502s = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f244503t = aVar3.c(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    a20 a20Var3 = new a20();
                    if (bArr != null && bArr.length > 0) {
                        a20Var3.parseFrom(bArr);
                    }
                    this.f244504u = a20Var3;
                }
                zArr[16] = true;
                return 0;
        }
    }
}
