package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class h54 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f400543d;

    /* renamed from: e */
    public String f400544e;

    /* renamed from: f */
    public String f400545f;

    /* renamed from: g */
    public String f400546g;

    /* renamed from: h */
    public String f400547h;

    /* renamed from: i */
    public int f400548i;

    /* renamed from: m */
    public String f400549m;

    /* renamed from: n */
    public String f400550n;

    /* renamed from: o */
    public boolean f400551o;

    /* renamed from: p */
    public b54 f400552p;

    /* renamed from: q */
    public com.tencent.mm.protobuf.g f400553q;

    /* renamed from: r */
    public int f400554r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h54)) {
            return false;
        }
        h54 h54Var = (h54) fVar;
        return oy0.f.a(this.f400543d, h54Var.f400543d) && oy0.f.a(this.f400544e, h54Var.f400544e) && oy0.f.a(this.f400545f, h54Var.f400545f) && oy0.f.a(this.f400546g, h54Var.f400546g) && oy0.f.a(this.f400547h, h54Var.f400547h) && oy0.f.a(Integer.valueOf(this.f400548i), Integer.valueOf(h54Var.f400548i)) && oy0.f.a(this.f400549m, h54Var.f400549m) && oy0.f.a(this.f400550n, h54Var.f400550n) && oy0.f.a(Boolean.valueOf(this.f400551o), Boolean.valueOf(h54Var.f400551o)) && oy0.f.a(this.f400552p, h54Var.f400552p) && oy0.f.a(this.f400553q, h54Var.f400553q) && oy0.f.a(Integer.valueOf(this.f400554r), Integer.valueOf(h54Var.f400554r));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400543d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400544e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f400545f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f400546g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f400547h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f400548i);
            String str6 = this.f400549m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f400550n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            aVar.a(9, this.f400551o);
            b54 b54Var = this.f400552p;
            if (b54Var != null) {
                aVar.i(10, b54Var.computeSize());
                this.f400552p.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f400553q;
            if (gVar != null) {
                aVar.b(11, gVar);
            }
            aVar.e(22, this.f400554r);
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f400543d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f400544e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f400545f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f400546g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            String str12 = this.f400547h;
            if (str12 != null) {
                iJ += gl5.a.j(5, str12);
            }
            int iE = iJ + gl5.a.e(6, this.f400548i);
            String str13 = this.f400549m;
            if (str13 != null) {
                iE += gl5.a.j(7, str13);
            }
            String str14 = this.f400550n;
            if (str14 != null) {
                iE += gl5.a.j(8, str14);
            }
            int iA = iE + gl5.a.a(9, this.f400551o);
            b54 b54Var2 = this.f400552p;
            if (b54Var2 != null) {
                iA += gl5.a.i(10, b54Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f400553q;
            if (gVar2 != null) {
                iA += gl5.a.b(11, gVar2);
            }
            return iA + gl5.a.e(22, this.f400554r);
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
        h54 h54Var = (h54) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 22) {
            h54Var.f400554r = aVar3.g(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                h54Var.f400543d = aVar3.k(iIntValue);
                return 0;
            case 2:
                h54Var.f400544e = aVar3.k(iIntValue);
                return 0;
            case 3:
                h54Var.f400545f = aVar3.k(iIntValue);
                return 0;
            case 4:
                h54Var.f400546g = aVar3.k(iIntValue);
                return 0;
            case 5:
                h54Var.f400547h = aVar3.k(iIntValue);
                return 0;
            case 6:
                h54Var.f400548i = aVar3.g(iIntValue);
                return 0;
            case 7:
                h54Var.f400549m = aVar3.k(iIntValue);
                return 0;
            case 8:
                h54Var.f400550n = aVar3.k(iIntValue);
                return 0;
            case 9:
                h54Var.f400551o = aVar3.c(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    b54 b54Var3 = new b54();
                    if (bArr != null && bArr.length > 0) {
                        b54Var3.parseFrom(bArr);
                    }
                    h54Var.f400552p = b54Var3;
                }
                return 0;
            case 11:
                h54Var.f400553q = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
