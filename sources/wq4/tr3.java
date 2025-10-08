package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class tr3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f410974d;

    /* renamed from: e, reason: collision with root package name */
    public String f410975e;

    /* renamed from: g, reason: collision with root package name */
    public String f410977g;

    /* renamed from: h, reason: collision with root package name */
    public String f410978h;

    /* renamed from: i, reason: collision with root package name */
    public String f410979i;

    /* renamed from: m, reason: collision with root package name */
    public String f410980m;

    /* renamed from: n, reason: collision with root package name */
    public int f410981n;

    /* renamed from: o, reason: collision with root package name */
    public String f410982o;

    /* renamed from: q, reason: collision with root package name */
    public String f410984q;

    /* renamed from: r, reason: collision with root package name */
    public int f410985r;

    /* renamed from: s, reason: collision with root package name */
    public int f410986s;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f410976f = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public LinkedList f410983p = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tr3)) {
            return false;
        }
        tr3 tr3Var = (tr3) fVar;
        return oy0.f.a(this.BaseRequest, tr3Var.BaseRequest) && oy0.f.a(this.f410974d, tr3Var.f410974d) && oy0.f.a(this.f410975e, tr3Var.f410975e) && oy0.f.a(this.f410976f, tr3Var.f410976f) && oy0.f.a(this.f410977g, tr3Var.f410977g) && oy0.f.a(this.f410978h, tr3Var.f410978h) && oy0.f.a(this.f410979i, tr3Var.f410979i) && oy0.f.a(this.f410980m, tr3Var.f410980m) && oy0.f.a(Integer.valueOf(this.f410981n), Integer.valueOf(tr3Var.f410981n)) && oy0.f.a(this.f410982o, tr3Var.f410982o) && oy0.f.a(this.f410983p, tr3Var.f410983p) && oy0.f.a(this.f410984q, tr3Var.f410984q) && oy0.f.a(Integer.valueOf(this.f410985r), Integer.valueOf(tr3Var.f410985r)) && oy0.f.a(Integer.valueOf(this.f410986s), Integer.valueOf(tr3Var.f410986s));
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
            String str = this.f410974d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f410975e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.g(4, 1, this.f410976f);
            String str3 = this.f410977g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f410978h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f410979i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f410980m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            aVar.e(9, this.f410981n);
            String str7 = this.f410982o;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            aVar.g(11, 1, this.f410983p);
            String str8 = this.f410984q;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            aVar.e(13, this.f410985r);
            aVar.e(14, this.f410986s);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str9 = this.f410974d;
            if (str9 != null) {
                i17 += gl5.a.j(2, str9);
            }
            String str10 = this.f410975e;
            if (str10 != null) {
                i17 += gl5.a.j(3, str10);
            }
            int iG = i17 + gl5.a.g(4, 1, this.f410976f);
            String str11 = this.f410977g;
            if (str11 != null) {
                iG += gl5.a.j(5, str11);
            }
            String str12 = this.f410978h;
            if (str12 != null) {
                iG += gl5.a.j(6, str12);
            }
            String str13 = this.f410979i;
            if (str13 != null) {
                iG += gl5.a.j(7, str13);
            }
            String str14 = this.f410980m;
            if (str14 != null) {
                iG += gl5.a.j(8, str14);
            }
            int iE = iG + gl5.a.e(9, this.f410981n);
            String str15 = this.f410982o;
            if (str15 != null) {
                iE += gl5.a.j(10, str15);
            }
            int iG2 = iE + gl5.a.g(11, 1, this.f410983p);
            String str16 = this.f410984q;
            if (str16 != null) {
                iG2 += gl5.a.j(12, str16);
            }
            return iG2 + gl5.a.e(13, this.f410985r) + gl5.a.e(14, this.f410986s);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f410976f.clear();
            this.f410983p.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        tr3 tr3Var = (tr3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    tr3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                tr3Var.f410974d = aVar3.k(iIntValue);
                return 0;
            case 3:
                tr3Var.f410975e = aVar3.k(iIntValue);
                return 0;
            case 4:
                tr3Var.f410976f.add(aVar3.k(iIntValue));
                return 0;
            case 5:
                tr3Var.f410977g = aVar3.k(iIntValue);
                return 0;
            case 6:
                tr3Var.f410978h = aVar3.k(iIntValue);
                return 0;
            case 7:
                tr3Var.f410979i = aVar3.k(iIntValue);
                return 0;
            case 8:
                tr3Var.f410980m = aVar3.k(iIntValue);
                return 0;
            case 9:
                tr3Var.f410981n = aVar3.g(iIntValue);
                return 0;
            case 10:
                tr3Var.f410982o = aVar3.k(iIntValue);
                return 0;
            case 11:
                tr3Var.f410983p.add(aVar3.k(iIntValue));
                return 0;
            case 12:
                tr3Var.f410984q = aVar3.k(iIntValue);
                return 0;
            case 13:
                tr3Var.f410985r = aVar3.g(iIntValue);
                return 0;
            case 14:
                tr3Var.f410986s = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
