package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class j85 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f402169d;

    /* renamed from: e, reason: collision with root package name */
    public String f402170e;

    /* renamed from: f, reason: collision with root package name */
    public String f402171f;

    /* renamed from: g, reason: collision with root package name */
    public String f402172g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f402173h;

    /* renamed from: i, reason: collision with root package name */
    public int f402174i;

    /* renamed from: m, reason: collision with root package name */
    public int f402175m;

    /* renamed from: n, reason: collision with root package name */
    public int f402176n;

    /* renamed from: o, reason: collision with root package name */
    public int f402177o;

    /* renamed from: p, reason: collision with root package name */
    public String f402178p;

    /* renamed from: q, reason: collision with root package name */
    public String f402179q;

    /* renamed from: r, reason: collision with root package name */
    public String f402180r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j85)) {
            return false;
        }
        j85 j85Var = (j85) fVar;
        return oy0.f.a(this.BaseResponse, j85Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f402169d), Integer.valueOf(j85Var.f402169d)) && oy0.f.a(this.f402170e, j85Var.f402170e) && oy0.f.a(this.f402171f, j85Var.f402171f) && oy0.f.a(this.f402172g, j85Var.f402172g) && oy0.f.a(this.f402173h, j85Var.f402173h) && oy0.f.a(Integer.valueOf(this.f402174i), Integer.valueOf(j85Var.f402174i)) && oy0.f.a(Integer.valueOf(this.f402175m), Integer.valueOf(j85Var.f402175m)) && oy0.f.a(Integer.valueOf(this.f402176n), Integer.valueOf(j85Var.f402176n)) && oy0.f.a(Integer.valueOf(this.f402177o), Integer.valueOf(j85Var.f402177o)) && oy0.f.a(this.f402178p, j85Var.f402178p) && oy0.f.a(this.f402179q, j85Var.f402179q) && oy0.f.a(this.f402180r, j85Var.f402180r);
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
            aVar.e(2, this.f402169d);
            String str = this.f402170e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f402171f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f402172g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            com.tencent.mm.protobuf.g gVar = this.f402173h;
            if (gVar != null) {
                aVar.b(6, gVar);
            }
            aVar.e(7, this.f402174i);
            aVar.e(8, this.f402175m);
            aVar.e(9, this.f402176n);
            aVar.e(10, this.f402177o);
            String str4 = this.f402178p;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            String str5 = this.f402179q;
            if (str5 != null) {
                aVar.j(12, str5);
            }
            String str6 = this.f402180r;
            if (str6 == null) {
                return 0;
            }
            aVar.j(13, str6);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f402169d);
            String str7 = this.f402170e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f402171f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f402172g;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f402173h;
            if (gVar2 != null) {
                i17 += gl5.a.b(6, gVar2);
            }
            int iE = i17 + gl5.a.e(7, this.f402174i) + gl5.a.e(8, this.f402175m) + gl5.a.e(9, this.f402176n) + gl5.a.e(10, this.f402177o);
            String str10 = this.f402178p;
            if (str10 != null) {
                iE += gl5.a.j(11, str10);
            }
            String str11 = this.f402179q;
            if (str11 != null) {
                iE += gl5.a.j(12, str11);
            }
            String str12 = this.f402180r;
            return str12 != null ? iE + gl5.a.j(13, str12) : iE;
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
        j85 j85Var = (j85) objArr[1];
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
                    j85Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                j85Var.f402169d = aVar3.g(iIntValue);
                return 0;
            case 3:
                j85Var.f402170e = aVar3.k(iIntValue);
                return 0;
            case 4:
                j85Var.f402171f = aVar3.k(iIntValue);
                return 0;
            case 5:
                j85Var.f402172g = aVar3.k(iIntValue);
                return 0;
            case 6:
                j85Var.f402173h = aVar3.d(iIntValue);
                return 0;
            case 7:
                j85Var.f402174i = aVar3.g(iIntValue);
                return 0;
            case 8:
                j85Var.f402175m = aVar3.g(iIntValue);
                return 0;
            case 9:
                j85Var.f402176n = aVar3.g(iIntValue);
                return 0;
            case 10:
                j85Var.f402177o = aVar3.g(iIntValue);
                return 0;
            case 11:
                j85Var.f402178p = aVar3.k(iIntValue);
                return 0;
            case 12:
                j85Var.f402179q = aVar3.k(iIntValue);
                return 0;
            case 13:
                j85Var.f402180r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
