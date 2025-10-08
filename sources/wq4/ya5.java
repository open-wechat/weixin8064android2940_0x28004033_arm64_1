package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ya5 extends yf5 {

    /* renamed from: d */
    public int f415054d;

    /* renamed from: e */
    public String f415055e;

    /* renamed from: f */
    public boolean f415056f;

    /* renamed from: g */
    public boolean f415057g;

    /* renamed from: h */
    public int f415058h;

    /* renamed from: i */
    public String f415059i;

    /* renamed from: m */
    public String f415060m;

    /* renamed from: n */
    public int f415061n;

    /* renamed from: o */
    public String f415062o;

    /* renamed from: p */
    public String f415063p;

    /* renamed from: q */
    public String f415064q;

    /* renamed from: r */
    public String f415065r;

    /* renamed from: s */
    public e34 f415066s;

    /* renamed from: t */
    public String f415067t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ya5)) {
            return false;
        }
        ya5 ya5Var = (ya5) fVar;
        return oy0.f.a(this.BaseResponse, ya5Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f415054d), Integer.valueOf(ya5Var.f415054d)) && oy0.f.a(this.f415055e, ya5Var.f415055e) && oy0.f.a(Boolean.valueOf(this.f415056f), Boolean.valueOf(ya5Var.f415056f)) && oy0.f.a(Boolean.valueOf(this.f415057g), Boolean.valueOf(ya5Var.f415057g)) && oy0.f.a(Integer.valueOf(this.f415058h), Integer.valueOf(ya5Var.f415058h)) && oy0.f.a(this.f415059i, ya5Var.f415059i) && oy0.f.a(this.f415060m, ya5Var.f415060m) && oy0.f.a(Integer.valueOf(this.f415061n), Integer.valueOf(ya5Var.f415061n)) && oy0.f.a(this.f415062o, ya5Var.f415062o) && oy0.f.a(this.f415063p, ya5Var.f415063p) && oy0.f.a(this.f415064q, ya5Var.f415064q) && oy0.f.a(this.f415065r, ya5Var.f415065r) && oy0.f.a(this.f415066s, ya5Var.f415066s) && oy0.f.a(this.f415067t, ya5Var.f415067t);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f415054d);
            String str = this.f415055e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.a(4, this.f415056f);
            aVar.a(5, this.f415057g);
            aVar.e(6, this.f415058h);
            String str2 = this.f415059i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f415060m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            aVar.e(9, this.f415061n);
            String str4 = this.f415062o;
            if (str4 != null) {
                aVar.j(10, str4);
            }
            String str5 = this.f415063p;
            if (str5 != null) {
                aVar.j(11, str5);
            }
            String str6 = this.f415064q;
            if (str6 != null) {
                aVar.j(12, str6);
            }
            String str7 = this.f415065r;
            if (str7 != null) {
                aVar.j(13, str7);
            }
            e34 e34Var = this.f415066s;
            if (e34Var != null) {
                aVar.i(99, e34Var.computeSize());
                this.f415066s.writeFields(aVar);
            }
            String str8 = this.f415067t;
            if (str8 != null) {
                aVar.j(100, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f415054d);
            String str9 = this.f415055e;
            if (str9 != null) {
                i17 += gl5.a.j(3, str9);
            }
            int iA = i17 + gl5.a.a(4, this.f415056f) + gl5.a.a(5, this.f415057g) + gl5.a.e(6, this.f415058h);
            String str10 = this.f415059i;
            if (str10 != null) {
                iA += gl5.a.j(7, str10);
            }
            String str11 = this.f415060m;
            if (str11 != null) {
                iA += gl5.a.j(8, str11);
            }
            int iE = iA + gl5.a.e(9, this.f415061n);
            String str12 = this.f415062o;
            if (str12 != null) {
                iE += gl5.a.j(10, str12);
            }
            String str13 = this.f415063p;
            if (str13 != null) {
                iE += gl5.a.j(11, str13);
            }
            String str14 = this.f415064q;
            if (str14 != null) {
                iE += gl5.a.j(12, str14);
            }
            String str15 = this.f415065r;
            if (str15 != null) {
                iE += gl5.a.j(13, str15);
            }
            e34 e34Var2 = this.f415066s;
            if (e34Var2 != null) {
                iE += gl5.a.i(99, e34Var2.computeSize());
            }
            String str16 = this.f415067t;
            return str16 != null ? iE + gl5.a.j(100, str16) : iE;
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
        ya5 ya5Var = (ya5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 99) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                e34 e34Var3 = new e34();
                if (bArr != null && bArr.length > 0) {
                    e34Var3.parseFrom(bArr);
                }
                ya5Var.f415066s = e34Var3;
            }
            return 0;
        }
        if (iIntValue == 100) {
            ya5Var.f415067t = aVar3.k(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    ya5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ya5Var.f415054d = aVar3.g(iIntValue);
                return 0;
            case 3:
                ya5Var.f415055e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ya5Var.f415056f = aVar3.c(iIntValue);
                return 0;
            case 5:
                ya5Var.f415057g = aVar3.c(iIntValue);
                return 0;
            case 6:
                ya5Var.f415058h = aVar3.g(iIntValue);
                return 0;
            case 7:
                ya5Var.f415059i = aVar3.k(iIntValue);
                return 0;
            case 8:
                ya5Var.f415060m = aVar3.k(iIntValue);
                return 0;
            case 9:
                ya5Var.f415061n = aVar3.g(iIntValue);
                return 0;
            case 10:
                ya5Var.f415062o = aVar3.k(iIntValue);
                return 0;
            case 11:
                ya5Var.f415063p = aVar3.k(iIntValue);
                return 0;
            case 12:
                ya5Var.f415064q = aVar3.k(iIntValue);
                return 0;
            case 13:
                ya5Var.f415065r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
