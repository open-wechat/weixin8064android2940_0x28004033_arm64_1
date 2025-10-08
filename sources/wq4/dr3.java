package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class dr3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f397542d;

    /* renamed from: e, reason: collision with root package name */
    public String f397543e;

    /* renamed from: f, reason: collision with root package name */
    public String f397544f;

    /* renamed from: g, reason: collision with root package name */
    public String f397545g;

    /* renamed from: h, reason: collision with root package name */
    public String f397546h;

    /* renamed from: i, reason: collision with root package name */
    public String f397547i;

    /* renamed from: m, reason: collision with root package name */
    public String f397548m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f397549n;

    /* renamed from: o, reason: collision with root package name */
    public int f397550o;

    /* renamed from: p, reason: collision with root package name */
    public String f397551p;

    /* renamed from: q, reason: collision with root package name */
    public String f397552q;

    /* renamed from: r, reason: collision with root package name */
    public int f397553r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dr3)) {
            return false;
        }
        dr3 dr3Var = (dr3) fVar;
        return oy0.f.a(this.BaseRequest, dr3Var.BaseRequest) && oy0.f.a(this.f397542d, dr3Var.f397542d) && oy0.f.a(this.f397543e, dr3Var.f397543e) && oy0.f.a(this.f397544f, dr3Var.f397544f) && oy0.f.a(this.f397545g, dr3Var.f397545g) && oy0.f.a(this.f397546h, dr3Var.f397546h) && oy0.f.a(this.f397547i, dr3Var.f397547i) && oy0.f.a(this.f397548m, dr3Var.f397548m) && oy0.f.a(this.f397549n, dr3Var.f397549n) && oy0.f.a(Integer.valueOf(this.f397550o), Integer.valueOf(dr3Var.f397550o)) && oy0.f.a(this.f397551p, dr3Var.f397551p) && oy0.f.a(this.f397552q, dr3Var.f397552q) && oy0.f.a(Integer.valueOf(this.f397553r), Integer.valueOf(dr3Var.f397553r));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f397542d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f397543e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f397544f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f397545g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f397546h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f397547i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f397548m;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            com.tencent.mm.protobuf.g gVar = this.f397549n;
            if (gVar != null) {
                aVar.b(9, gVar);
            }
            aVar.e(10, this.f397550o);
            String str8 = this.f397551p;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            String str9 = this.f397552q;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            aVar.e(13, this.f397553r);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str10 = this.f397542d;
            if (str10 != null) {
                i17 += gl5.a.j(2, str10);
            }
            String str11 = this.f397543e;
            if (str11 != null) {
                i17 += gl5.a.j(3, str11);
            }
            String str12 = this.f397544f;
            if (str12 != null) {
                i17 += gl5.a.j(4, str12);
            }
            String str13 = this.f397545g;
            if (str13 != null) {
                i17 += gl5.a.j(5, str13);
            }
            String str14 = this.f397546h;
            if (str14 != null) {
                i17 += gl5.a.j(6, str14);
            }
            String str15 = this.f397547i;
            if (str15 != null) {
                i17 += gl5.a.j(7, str15);
            }
            String str16 = this.f397548m;
            if (str16 != null) {
                i17 += gl5.a.j(8, str16);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f397549n;
            if (gVar2 != null) {
                i17 += gl5.a.b(9, gVar2);
            }
            int iE = i17 + gl5.a.e(10, this.f397550o);
            String str17 = this.f397551p;
            if (str17 != null) {
                iE += gl5.a.j(11, str17);
            }
            String str18 = this.f397552q;
            if (str18 != null) {
                iE += gl5.a.j(12, str18);
            }
            return iE + gl5.a.e(13, this.f397553r);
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
        dr3 dr3Var = (dr3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    dr3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                dr3Var.f397542d = aVar3.k(iIntValue);
                return 0;
            case 3:
                dr3Var.f397543e = aVar3.k(iIntValue);
                return 0;
            case 4:
                dr3Var.f397544f = aVar3.k(iIntValue);
                return 0;
            case 5:
                dr3Var.f397545g = aVar3.k(iIntValue);
                return 0;
            case 6:
                dr3Var.f397546h = aVar3.k(iIntValue);
                return 0;
            case 7:
                dr3Var.f397547i = aVar3.k(iIntValue);
                return 0;
            case 8:
                dr3Var.f397548m = aVar3.k(iIntValue);
                return 0;
            case 9:
                dr3Var.f397549n = aVar3.d(iIntValue);
                return 0;
            case 10:
                dr3Var.f397550o = aVar3.g(iIntValue);
                return 0;
            case 11:
                dr3Var.f397551p = aVar3.k(iIntValue);
                return 0;
            case 12:
                dr3Var.f397552q = aVar3.k(iIntValue);
                return 0;
            case 13:
                dr3Var.f397553r = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
