package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class o54 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f406307d;

    /* renamed from: e */
    public String f406308e;

    /* renamed from: f */
    public String f406309f;

    /* renamed from: g */
    public String f406310g;

    /* renamed from: h */
    public String f406311h;

    /* renamed from: i */
    public String f406312i;

    /* renamed from: m */
    public int f406313m;

    /* renamed from: n */
    public String f406314n;

    /* renamed from: o */
    public String f406315o;

    /* renamed from: p */
    public String f406316p;

    /* renamed from: q */
    public String f406317q;

    /* renamed from: r */
    public c64 f406318r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o54)) {
            return false;
        }
        o54 o54Var = (o54) fVar;
        return oy0.f.a(this.f406307d, o54Var.f406307d) && oy0.f.a(this.f406308e, o54Var.f406308e) && oy0.f.a(this.f406309f, o54Var.f406309f) && oy0.f.a(this.f406310g, o54Var.f406310g) && oy0.f.a(this.f406311h, o54Var.f406311h) && oy0.f.a(this.f406312i, o54Var.f406312i) && oy0.f.a(Integer.valueOf(this.f406313m), Integer.valueOf(o54Var.f406313m)) && oy0.f.a(this.f406314n, o54Var.f406314n) && oy0.f.a(this.f406315o, o54Var.f406315o) && oy0.f.a(this.f406316p, o54Var.f406316p) && oy0.f.a(this.f406317q, o54Var.f406317q) && oy0.f.a(this.f406318r, o54Var.f406318r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406307d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f406308e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f406309f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f406310g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f406311h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            String str6 = this.f406312i;
            if (str6 != null) {
                aVar.j(6, str6);
            }
            aVar.e(10, this.f406313m);
            String str7 = this.f406314n;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            String str8 = this.f406315o;
            if (str8 != null) {
                aVar.j(7, str8);
            }
            String str9 = this.f406316p;
            if (str9 != null) {
                aVar.j(8, str9);
            }
            String str10 = this.f406317q;
            if (str10 != null) {
                aVar.j(9, str10);
            }
            c64 c64Var = this.f406318r;
            if (c64Var != null) {
                aVar.i(12, c64Var.computeSize());
                this.f406318r.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.f406307d;
            int iJ = str11 != null ? 0 + gl5.a.j(1, str11) : 0;
            String str12 = this.f406308e;
            if (str12 != null) {
                iJ += gl5.a.j(2, str12);
            }
            String str13 = this.f406309f;
            if (str13 != null) {
                iJ += gl5.a.j(3, str13);
            }
            String str14 = this.f406310g;
            if (str14 != null) {
                iJ += gl5.a.j(4, str14);
            }
            String str15 = this.f406311h;
            if (str15 != null) {
                iJ += gl5.a.j(5, str15);
            }
            String str16 = this.f406312i;
            if (str16 != null) {
                iJ += gl5.a.j(6, str16);
            }
            int iE = iJ + gl5.a.e(10, this.f406313m);
            String str17 = this.f406314n;
            if (str17 != null) {
                iE += gl5.a.j(11, str17);
            }
            String str18 = this.f406315o;
            if (str18 != null) {
                iE += gl5.a.j(7, str18);
            }
            String str19 = this.f406316p;
            if (str19 != null) {
                iE += gl5.a.j(8, str19);
            }
            String str20 = this.f406317q;
            if (str20 != null) {
                iE += gl5.a.j(9, str20);
            }
            c64 c64Var2 = this.f406318r;
            return c64Var2 != null ? iE + gl5.a.i(12, c64Var2.computeSize()) : iE;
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
        o54 o54Var = (o54) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                o54Var.f406307d = aVar3.k(iIntValue);
                return 0;
            case 2:
                o54Var.f406308e = aVar3.k(iIntValue);
                return 0;
            case 3:
                o54Var.f406309f = aVar3.k(iIntValue);
                return 0;
            case 4:
                o54Var.f406310g = aVar3.k(iIntValue);
                return 0;
            case 5:
                o54Var.f406311h = aVar3.k(iIntValue);
                return 0;
            case 6:
                o54Var.f406312i = aVar3.k(iIntValue);
                return 0;
            case 7:
                o54Var.f406315o = aVar3.k(iIntValue);
                return 0;
            case 8:
                o54Var.f406316p = aVar3.k(iIntValue);
                return 0;
            case 9:
                o54Var.f406317q = aVar3.k(iIntValue);
                return 0;
            case 10:
                o54Var.f406313m = aVar3.g(iIntValue);
                return 0;
            case 11:
                o54Var.f406314n = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    c64 c64Var3 = new c64();
                    if (bArr != null && bArr.length > 0) {
                        c64Var3.parseFrom(bArr);
                    }
                    o54Var.f406318r = c64Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
