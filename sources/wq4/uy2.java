package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class uy2 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f412082d;

    /* renamed from: e, reason: collision with root package name */
    public String f412083e;

    /* renamed from: f, reason: collision with root package name */
    public String f412084f;

    /* renamed from: g, reason: collision with root package name */
    public String f412085g;

    /* renamed from: h, reason: collision with root package name */
    public String f412086h;

    /* renamed from: i, reason: collision with root package name */
    public String f412087i;

    /* renamed from: m, reason: collision with root package name */
    public String f412088m;

    /* renamed from: n, reason: collision with root package name */
    public String f412089n;

    /* renamed from: o, reason: collision with root package name */
    public int f412090o;

    /* renamed from: p, reason: collision with root package name */
    public String f412091p;

    /* renamed from: q, reason: collision with root package name */
    public int f412092q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uy2)) {
            return false;
        }
        uy2 uy2Var = (uy2) fVar;
        return oy0.f.a(this.BaseRequest, uy2Var.BaseRequest) && oy0.f.a(this.f412082d, uy2Var.f412082d) && oy0.f.a(this.f412083e, uy2Var.f412083e) && oy0.f.a(this.f412084f, uy2Var.f412084f) && oy0.f.a(this.f412085g, uy2Var.f412085g) && oy0.f.a(this.f412086h, uy2Var.f412086h) && oy0.f.a(this.f412087i, uy2Var.f412087i) && oy0.f.a(this.f412088m, uy2Var.f412088m) && oy0.f.a(this.f412089n, uy2Var.f412089n) && oy0.f.a(Integer.valueOf(this.f412090o), Integer.valueOf(uy2Var.f412090o)) && oy0.f.a(this.f412091p, uy2Var.f412091p) && oy0.f.a(Integer.valueOf(this.f412092q), Integer.valueOf(uy2Var.f412092q));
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
            String str = this.f412082d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f412083e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f412084f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f412085g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f412086h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f412087i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f412088m;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f412089n;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            aVar.e(10, this.f412090o);
            String str9 = this.f412091p;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            aVar.e(12, this.f412092q);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str10 = this.f412082d;
            if (str10 != null) {
                i17 += gl5.a.j(2, str10);
            }
            String str11 = this.f412083e;
            if (str11 != null) {
                i17 += gl5.a.j(3, str11);
            }
            String str12 = this.f412084f;
            if (str12 != null) {
                i17 += gl5.a.j(4, str12);
            }
            String str13 = this.f412085g;
            if (str13 != null) {
                i17 += gl5.a.j(5, str13);
            }
            String str14 = this.f412086h;
            if (str14 != null) {
                i17 += gl5.a.j(6, str14);
            }
            String str15 = this.f412087i;
            if (str15 != null) {
                i17 += gl5.a.j(7, str15);
            }
            String str16 = this.f412088m;
            if (str16 != null) {
                i17 += gl5.a.j(8, str16);
            }
            String str17 = this.f412089n;
            if (str17 != null) {
                i17 += gl5.a.j(9, str17);
            }
            int iE = i17 + gl5.a.e(10, this.f412090o);
            String str18 = this.f412091p;
            if (str18 != null) {
                iE += gl5.a.j(11, str18);
            }
            return iE + gl5.a.e(12, this.f412092q);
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
        uy2 uy2Var = (uy2) objArr[1];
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
                    uy2Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                uy2Var.f412082d = aVar3.k(iIntValue);
                return 0;
            case 3:
                uy2Var.f412083e = aVar3.k(iIntValue);
                return 0;
            case 4:
                uy2Var.f412084f = aVar3.k(iIntValue);
                return 0;
            case 5:
                uy2Var.f412085g = aVar3.k(iIntValue);
                return 0;
            case 6:
                uy2Var.f412086h = aVar3.k(iIntValue);
                return 0;
            case 7:
                uy2Var.f412087i = aVar3.k(iIntValue);
                return 0;
            case 8:
                uy2Var.f412088m = aVar3.k(iIntValue);
                return 0;
            case 9:
                uy2Var.f412089n = aVar3.k(iIntValue);
                return 0;
            case 10:
                uy2Var.f412090o = aVar3.g(iIntValue);
                return 0;
            case 11:
                uy2Var.f412091p = aVar3.k(iIntValue);
                return 0;
            case 12:
                uy2Var.f412092q = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
