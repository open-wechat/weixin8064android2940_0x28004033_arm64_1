package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class yy4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f415634d;

    /* renamed from: e, reason: collision with root package name */
    public String f415635e;

    /* renamed from: f, reason: collision with root package name */
    public int f415636f;

    /* renamed from: g, reason: collision with root package name */
    public String f415637g;

    /* renamed from: h, reason: collision with root package name */
    public String f415638h;

    /* renamed from: i, reason: collision with root package name */
    public String f415639i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f415640m;

    /* renamed from: n, reason: collision with root package name */
    public String f415641n;

    /* renamed from: o, reason: collision with root package name */
    public String f415642o;

    /* renamed from: p, reason: collision with root package name */
    public String f415643p;

    /* renamed from: q, reason: collision with root package name */
    public String f415644q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yy4)) {
            return false;
        }
        yy4 yy4Var = (yy4) fVar;
        return oy0.f.a(this.BaseResponse, yy4Var.BaseResponse) && oy0.f.a(this.f415634d, yy4Var.f415634d) && oy0.f.a(this.f415635e, yy4Var.f415635e) && oy0.f.a(Integer.valueOf(this.f415636f), Integer.valueOf(yy4Var.f415636f)) && oy0.f.a(this.f415637g, yy4Var.f415637g) && oy0.f.a(this.f415638h, yy4Var.f415638h) && oy0.f.a(this.f415639i, yy4Var.f415639i) && oy0.f.a(Boolean.valueOf(this.f415640m), Boolean.valueOf(yy4Var.f415640m)) && oy0.f.a(this.f415641n, yy4Var.f415641n) && oy0.f.a(this.f415642o, yy4Var.f415642o) && oy0.f.a(this.f415643p, yy4Var.f415643p) && oy0.f.a(this.f415644q, yy4Var.f415644q);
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
            String str = this.f415634d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f415635e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f415636f);
            String str3 = this.f415637g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f415638h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f415639i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.a(8, this.f415640m);
            String str6 = this.f415641n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f415642o;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f415643p;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            String str9 = this.f415644q;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str10 = this.f415634d;
            if (str10 != null) {
                i17 += gl5.a.j(2, str10);
            }
            String str11 = this.f415635e;
            if (str11 != null) {
                i17 += gl5.a.j(3, str11);
            }
            int iE = i17 + gl5.a.e(4, this.f415636f);
            String str12 = this.f415637g;
            if (str12 != null) {
                iE += gl5.a.j(5, str12);
            }
            String str13 = this.f415638h;
            if (str13 != null) {
                iE += gl5.a.j(6, str13);
            }
            String str14 = this.f415639i;
            if (str14 != null) {
                iE += gl5.a.j(7, str14);
            }
            int iA = iE + gl5.a.a(8, this.f415640m);
            String str15 = this.f415641n;
            if (str15 != null) {
                iA += gl5.a.j(9, str15);
            }
            String str16 = this.f415642o;
            if (str16 != null) {
                iA += gl5.a.j(10, str16);
            }
            String str17 = this.f415643p;
            if (str17 != null) {
                iA += gl5.a.j(11, str17);
            }
            String str18 = this.f415644q;
            return str18 != null ? iA + gl5.a.j(12, str18) : iA;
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
        yy4 yy4Var = (yy4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    yy4Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                yy4Var.f415634d = aVar3.k(iIntValue);
                return 0;
            case 3:
                yy4Var.f415635e = aVar3.k(iIntValue);
                return 0;
            case 4:
                yy4Var.f415636f = aVar3.g(iIntValue);
                return 0;
            case 5:
                yy4Var.f415637g = aVar3.k(iIntValue);
                return 0;
            case 6:
                yy4Var.f415638h = aVar3.k(iIntValue);
                return 0;
            case 7:
                yy4Var.f415639i = aVar3.k(iIntValue);
                return 0;
            case 8:
                yy4Var.f415640m = aVar3.c(iIntValue);
                return 0;
            case 9:
                yy4Var.f415641n = aVar3.k(iIntValue);
                return 0;
            case 10:
                yy4Var.f415642o = aVar3.k(iIntValue);
                return 0;
            case 11:
                yy4Var.f415643p = aVar3.k(iIntValue);
                return 0;
            case 12:
                yy4Var.f415644q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
