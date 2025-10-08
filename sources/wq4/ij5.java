package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ij5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f401640d;

    /* renamed from: e, reason: collision with root package name */
    public String f401641e;

    /* renamed from: f, reason: collision with root package name */
    public String f401642f;

    /* renamed from: g, reason: collision with root package name */
    public String f401643g;

    /* renamed from: h, reason: collision with root package name */
    public String f401644h;

    /* renamed from: i, reason: collision with root package name */
    public String f401645i;

    /* renamed from: m, reason: collision with root package name */
    public String f401646m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f401647n;

    /* renamed from: o, reason: collision with root package name */
    public String f401648o;

    /* renamed from: p, reason: collision with root package name */
    public int f401649p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f401650q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f401651r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f401652s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ij5)) {
            return false;
        }
        ij5 ij5Var = (ij5) fVar;
        return oy0.f.a(this.BaseRequest, ij5Var.BaseRequest) && oy0.f.a(this.f401640d, ij5Var.f401640d) && oy0.f.a(this.f401641e, ij5Var.f401641e) && oy0.f.a(this.f401642f, ij5Var.f401642f) && oy0.f.a(this.f401643g, ij5Var.f401643g) && oy0.f.a(this.f401644h, ij5Var.f401644h) && oy0.f.a(this.f401645i, ij5Var.f401645i) && oy0.f.a(this.f401646m, ij5Var.f401646m) && oy0.f.a(this.f401647n, ij5Var.f401647n) && oy0.f.a(this.f401648o, ij5Var.f401648o) && oy0.f.a(Integer.valueOf(this.f401649p), Integer.valueOf(ij5Var.f401649p)) && oy0.f.a(Boolean.valueOf(this.f401650q), Boolean.valueOf(ij5Var.f401650q)) && oy0.f.a(this.f401651r, ij5Var.f401651r) && oy0.f.a(Boolean.valueOf(this.f401652s), Boolean.valueOf(ij5Var.f401652s));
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
            String str = this.f401640d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f401641e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f401642f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f401643g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f401644h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f401645i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f401646m;
            if (str7 != null) {
                aVar.j(13, str7);
            }
            com.tencent.mm.protobuf.g gVar = this.f401647n;
            if (gVar != null) {
                aVar.b(14, gVar);
            }
            String str8 = this.f401648o;
            if (str8 != null) {
                aVar.j(15, str8);
            }
            aVar.e(16, this.f401649p);
            aVar.a(17, this.f401650q);
            com.tencent.mm.protobuf.g gVar2 = this.f401651r;
            if (gVar2 != null) {
                aVar.b(18, gVar2);
            }
            aVar.a(19, this.f401652s);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str9 = this.f401640d;
            if (str9 != null) {
                i17 += gl5.a.j(2, str9);
            }
            String str10 = this.f401641e;
            if (str10 != null) {
                i17 += gl5.a.j(3, str10);
            }
            String str11 = this.f401642f;
            if (str11 != null) {
                i17 += gl5.a.j(4, str11);
            }
            String str12 = this.f401643g;
            if (str12 != null) {
                i17 += gl5.a.j(5, str12);
            }
            String str13 = this.f401644h;
            if (str13 != null) {
                i17 += gl5.a.j(6, str13);
            }
            String str14 = this.f401645i;
            if (str14 != null) {
                i17 += gl5.a.j(7, str14);
            }
            String str15 = this.f401646m;
            if (str15 != null) {
                i17 += gl5.a.j(13, str15);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f401647n;
            if (gVar3 != null) {
                i17 += gl5.a.b(14, gVar3);
            }
            String str16 = this.f401648o;
            if (str16 != null) {
                i17 += gl5.a.j(15, str16);
            }
            int iE = i17 + gl5.a.e(16, this.f401649p) + gl5.a.a(17, this.f401650q);
            com.tencent.mm.protobuf.g gVar4 = this.f401651r;
            if (gVar4 != null) {
                iE += gl5.a.b(18, gVar4);
            }
            return iE + gl5.a.a(19, this.f401652s);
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
        ij5 ij5Var = (ij5) objArr[1];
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
                    ij5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ij5Var.f401640d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ij5Var.f401641e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ij5Var.f401642f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ij5Var.f401643g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ij5Var.f401644h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ij5Var.f401645i = aVar3.k(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 13:
                        ij5Var.f401646m = aVar3.k(iIntValue);
                        return 0;
                    case 14:
                        ij5Var.f401647n = aVar3.d(iIntValue);
                        return 0;
                    case 15:
                        ij5Var.f401648o = aVar3.k(iIntValue);
                        return 0;
                    case 16:
                        ij5Var.f401649p = aVar3.g(iIntValue);
                        return 0;
                    case 17:
                        ij5Var.f401650q = aVar3.c(iIntValue);
                        return 0;
                    case 18:
                        ij5Var.f401651r = aVar3.d(iIntValue);
                        return 0;
                    case 19:
                        ij5Var.f401652s = aVar3.c(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
