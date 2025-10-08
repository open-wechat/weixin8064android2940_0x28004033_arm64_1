package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class o20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f242881d;

    /* renamed from: e, reason: collision with root package name */
    public String f242882e;

    /* renamed from: f, reason: collision with root package name */
    public String f242883f;

    /* renamed from: g, reason: collision with root package name */
    public long f242884g;

    /* renamed from: h, reason: collision with root package name */
    public n20 f242885h;

    /* renamed from: i, reason: collision with root package name */
    public String f242886i;

    /* renamed from: m, reason: collision with root package name */
    public int f242887m;

    /* renamed from: n, reason: collision with root package name */
    public int f242888n;

    /* renamed from: o, reason: collision with root package name */
    public String f242889o;

    /* renamed from: p, reason: collision with root package name */
    public String f242890p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f242891q = new boolean[16];

    static {
        new o20();
    }

    public n20 b() {
        return this.f242891q[7] ? this.f242885h : new n20();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public o20 parseFrom(byte[] bArr) {
        return (o20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o20)) {
            return false;
        }
        o20 o20Var = (o20) fVar;
        return oy0.f.a(this.f242881d, o20Var.f242881d) && oy0.f.a(this.f242882e, o20Var.f242882e) && oy0.f.a(this.f242883f, o20Var.f242883f) && oy0.f.a(Long.valueOf(this.f242884g), Long.valueOf(o20Var.f242884g)) && oy0.f.a(this.f242885h, o20Var.f242885h) && oy0.f.a(this.f242886i, o20Var.f242886i) && oy0.f.a(Integer.valueOf(this.f242887m), Integer.valueOf(o20Var.f242887m)) && oy0.f.a(Integer.valueOf(this.f242888n), Integer.valueOf(o20Var.f242888n)) && oy0.f.a(this.f242889o, o20Var.f242889o) && oy0.f.a(this.f242890p, o20Var.f242890p);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new o20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f242891q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242881d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f242882e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f242883f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            if (zArr[4]) {
                aVar.h(4, this.f242884g);
            }
            n20 n20Var = this.f242885h;
            if (n20Var != null && zArr[7]) {
                aVar.i(7, n20Var.computeSize());
                this.f242885h.writeFields(aVar);
            }
            String str4 = this.f242886i;
            if (str4 != null && zArr[10]) {
                aVar.j(10, str4);
            }
            if (zArr[11]) {
                aVar.e(11, this.f242887m);
            }
            if (zArr[12]) {
                aVar.e(12, this.f242888n);
            }
            String str5 = this.f242889o;
            if (str5 != null && zArr[14]) {
                aVar.j(14, str5);
            }
            String str6 = this.f242890p;
            if (str6 != null && zArr[15]) {
                aVar.j(15, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f242881d;
            if (str7 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str7);
            }
            String str8 = this.f242882e;
            if (str8 != null && zArr[2]) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f242883f;
            if (str9 != null && zArr[3]) {
                iJ += gl5.a.j(3, str9);
            }
            if (zArr[4]) {
                iJ += gl5.a.h(4, this.f242884g);
            }
            n20 n20Var2 = this.f242885h;
            if (n20Var2 != null && zArr[7]) {
                iJ += gl5.a.i(7, n20Var2.computeSize());
            }
            String str10 = this.f242886i;
            if (str10 != null && zArr[10]) {
                iJ += gl5.a.j(10, str10);
            }
            if (zArr[11]) {
                iJ += gl5.a.e(11, this.f242887m);
            }
            if (zArr[12]) {
                iJ += gl5.a.e(12, this.f242888n);
            }
            String str11 = this.f242889o;
            if (str11 != null && zArr[14]) {
                iJ += gl5.a.j(14, str11);
            }
            String str12 = this.f242890p;
            return (str12 == null || !zArr[15]) ? iJ : iJ + gl5.a.j(15, str12);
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
                this.f242881d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242882e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242883f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242884g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
            case 6:
            case 8:
            case 9:
            case 13:
            default:
                return -1;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    n20 n20Var3 = new n20();
                    if (bArr != null && bArr.length > 0) {
                        n20Var3.parseFrom(bArr);
                    }
                    this.f242885h = n20Var3;
                }
                zArr[7] = true;
                return 0;
            case 10:
                this.f242886i = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f242887m = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f242888n = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 14:
                this.f242889o = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f242890p = aVar3.k(iIntValue);
                zArr[15] = true;
                return 0;
        }
    }
}
