package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class rf0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public pf0 f409003d;

    /* renamed from: e */
    public String f409004e;

    /* renamed from: f */
    public String f409005f;

    /* renamed from: g */
    public int f409006g;

    /* renamed from: h */
    public String f409007h;

    /* renamed from: i */
    public int f409008i;

    /* renamed from: m */
    public String f409009m;

    /* renamed from: n */
    public String f409010n;

    /* renamed from: o */
    public String f409011o;

    /* renamed from: p */
    public String f409012p;

    /* renamed from: q */
    public String f409013q;

    /* renamed from: r */
    public sf0 f409014r;

    static {
        new rf0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public rf0 parseFrom(byte[] bArr) {
        return (rf0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rf0)) {
            return false;
        }
        rf0 rf0Var = (rf0) fVar;
        return oy0.f.a(this.f409003d, rf0Var.f409003d) && oy0.f.a(this.f409004e, rf0Var.f409004e) && oy0.f.a(this.f409005f, rf0Var.f409005f) && oy0.f.a(Integer.valueOf(this.f409006g), Integer.valueOf(rf0Var.f409006g)) && oy0.f.a(this.f409007h, rf0Var.f409007h) && oy0.f.a(Integer.valueOf(this.f409008i), Integer.valueOf(rf0Var.f409008i)) && oy0.f.a(this.f409009m, rf0Var.f409009m) && oy0.f.a(this.f409010n, rf0Var.f409010n) && oy0.f.a(this.f409011o, rf0Var.f409011o) && oy0.f.a(this.f409012p, rf0Var.f409012p) && oy0.f.a(this.f409013q, rf0Var.f409013q) && oy0.f.a(this.f409014r, rf0Var.f409014r);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new rf0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            pf0 pf0Var = this.f409003d;
            if (pf0Var != null) {
                aVar.i(1, pf0Var.computeSize());
                this.f409003d.writeFields(aVar);
            }
            String str = this.f409004e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f409005f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f409006g);
            String str3 = this.f409007h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f409008i);
            String str4 = this.f409009m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f409010n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f409011o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f409012p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f409013q;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            sf0 sf0Var = this.f409014r;
            if (sf0Var != null) {
                aVar.i(12, sf0Var.computeSize());
                this.f409014r.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            pf0 pf0Var2 = this.f409003d;
            int i17 = pf0Var2 != null ? 0 + gl5.a.i(1, pf0Var2.computeSize()) : 0;
            String str9 = this.f409004e;
            if (str9 != null) {
                i17 += gl5.a.j(2, str9);
            }
            String str10 = this.f409005f;
            if (str10 != null) {
                i17 += gl5.a.j(3, str10);
            }
            int iE = i17 + gl5.a.e(4, this.f409006g);
            String str11 = this.f409007h;
            if (str11 != null) {
                iE += gl5.a.j(5, str11);
            }
            int iE2 = iE + gl5.a.e(6, this.f409008i);
            String str12 = this.f409009m;
            if (str12 != null) {
                iE2 += gl5.a.j(7, str12);
            }
            String str13 = this.f409010n;
            if (str13 != null) {
                iE2 += gl5.a.j(8, str13);
            }
            String str14 = this.f409011o;
            if (str14 != null) {
                iE2 += gl5.a.j(9, str14);
            }
            String str15 = this.f409012p;
            if (str15 != null) {
                iE2 += gl5.a.j(10, str15);
            }
            String str16 = this.f409013q;
            if (str16 != null) {
                iE2 += gl5.a.j(11, str16);
            }
            sf0 sf0Var2 = this.f409014r;
            return sf0Var2 != null ? iE2 + gl5.a.i(12, sf0Var2.computeSize()) : iE2;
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    pf0 pf0Var3 = new pf0();
                    if (bArr != null && bArr.length > 0) {
                        pf0Var3.parseFrom(bArr);
                    }
                    this.f409003d = pf0Var3;
                }
                return 0;
            case 2:
                this.f409004e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f409005f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f409006g = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f409007h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f409008i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f409009m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f409010n = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f409011o = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f409012p = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f409013q = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    sf0 sf0Var3 = new sf0();
                    if (bArr2 != null && bArr2.length > 0) {
                        sf0Var3.parseFrom(bArr2);
                    }
                    this.f409014r = sf0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
