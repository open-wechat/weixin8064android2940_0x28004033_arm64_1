package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class d13 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f396957d;

    /* renamed from: e, reason: collision with root package name */
    public int f396958e;

    /* renamed from: f, reason: collision with root package name */
    public String f396959f;

    /* renamed from: g, reason: collision with root package name */
    public String f396960g;

    /* renamed from: h, reason: collision with root package name */
    public int f396961h;

    /* renamed from: i, reason: collision with root package name */
    public String f396962i;

    /* renamed from: m, reason: collision with root package name */
    public String f396963m;

    /* renamed from: n, reason: collision with root package name */
    public String f396964n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f396965o;

    /* renamed from: p, reason: collision with root package name */
    public int f396966p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d13)) {
            return false;
        }
        d13 d13Var = (d13) fVar;
        return oy0.f.a(this.BaseRequest, d13Var.BaseRequest) && oy0.f.a(this.f396957d, d13Var.f396957d) && oy0.f.a(Integer.valueOf(this.f396958e), Integer.valueOf(d13Var.f396958e)) && oy0.f.a(this.f396959f, d13Var.f396959f) && oy0.f.a(this.f396960g, d13Var.f396960g) && oy0.f.a(Integer.valueOf(this.f396961h), Integer.valueOf(d13Var.f396961h)) && oy0.f.a(this.f396962i, d13Var.f396962i) && oy0.f.a(this.f396963m, d13Var.f396963m) && oy0.f.a(this.f396964n, d13Var.f396964n) && oy0.f.a(this.f396965o, d13Var.f396965o) && oy0.f.a(Integer.valueOf(this.f396966p), Integer.valueOf(d13Var.f396966p));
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
            String str = this.f396957d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f396958e);
            String str2 = this.f396959f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f396960g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f396961h);
            String str4 = this.f396962i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f396963m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f396964n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            com.tencent.mm.protobuf.g gVar = this.f396965o;
            if (gVar != null) {
                aVar.b(10, gVar);
            }
            aVar.e(11, this.f396966p);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str7 = this.f396957d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            int iE = i17 + gl5.a.e(3, this.f396958e);
            String str8 = this.f396959f;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f396960g;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            int iE2 = iE + gl5.a.e(6, this.f396961h);
            String str10 = this.f396962i;
            if (str10 != null) {
                iE2 += gl5.a.j(7, str10);
            }
            String str11 = this.f396963m;
            if (str11 != null) {
                iE2 += gl5.a.j(8, str11);
            }
            String str12 = this.f396964n;
            if (str12 != null) {
                iE2 += gl5.a.j(9, str12);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f396965o;
            if (gVar2 != null) {
                iE2 += gl5.a.b(10, gVar2);
            }
            return iE2 + gl5.a.e(11, this.f396966p);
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
        d13 d13Var = (d13) objArr[1];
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
                    d13Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                d13Var.f396957d = aVar3.k(iIntValue);
                return 0;
            case 3:
                d13Var.f396958e = aVar3.g(iIntValue);
                return 0;
            case 4:
                d13Var.f396959f = aVar3.k(iIntValue);
                return 0;
            case 5:
                d13Var.f396960g = aVar3.k(iIntValue);
                return 0;
            case 6:
                d13Var.f396961h = aVar3.g(iIntValue);
                return 0;
            case 7:
                d13Var.f396962i = aVar3.k(iIntValue);
                return 0;
            case 8:
                d13Var.f396963m = aVar3.k(iIntValue);
                return 0;
            case 9:
                d13Var.f396964n = aVar3.k(iIntValue);
                return 0;
            case 10:
                d13Var.f396965o = aVar3.d(iIntValue);
                return 0;
            case 11:
                d13Var.f396966p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
