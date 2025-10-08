package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class sy extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f410279d;

    /* renamed from: e, reason: collision with root package name */
    public String f410280e;

    /* renamed from: f, reason: collision with root package name */
    public String f410281f;

    /* renamed from: g, reason: collision with root package name */
    public String f410282g;

    /* renamed from: h, reason: collision with root package name */
    public String f410283h;

    /* renamed from: i, reason: collision with root package name */
    public String f410284i;

    /* renamed from: m, reason: collision with root package name */
    public String f410285m;

    /* renamed from: n, reason: collision with root package name */
    public String f410286n;

    /* renamed from: o, reason: collision with root package name */
    public int f410287o;

    /* renamed from: p, reason: collision with root package name */
    public String f410288p;

    /* renamed from: q, reason: collision with root package name */
    public int f410289q;

    /* renamed from: r, reason: collision with root package name */
    public String f410290r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sy)) {
            return false;
        }
        sy syVar = (sy) fVar;
        return oy0.f.a(this.BaseRequest, syVar.BaseRequest) && oy0.f.a(this.f410279d, syVar.f410279d) && oy0.f.a(this.f410280e, syVar.f410280e) && oy0.f.a(this.f410281f, syVar.f410281f) && oy0.f.a(this.f410282g, syVar.f410282g) && oy0.f.a(this.f410283h, syVar.f410283h) && oy0.f.a(this.f410284i, syVar.f410284i) && oy0.f.a(this.f410285m, syVar.f410285m) && oy0.f.a(this.f410286n, syVar.f410286n) && oy0.f.a(Integer.valueOf(this.f410287o), Integer.valueOf(syVar.f410287o)) && oy0.f.a(this.f410288p, syVar.f410288p) && oy0.f.a(Integer.valueOf(this.f410289q), Integer.valueOf(syVar.f410289q)) && oy0.f.a(this.f410290r, syVar.f410290r);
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
            String str = this.f410279d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f410280e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f410281f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f410282g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f410283h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f410284i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f410285m;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            String str8 = this.f410286n;
            if (str8 != null) {
                aVar.j(9, str8);
            }
            aVar.e(10, this.f410287o);
            String str9 = this.f410288p;
            if (str9 != null) {
                aVar.j(11, str9);
            }
            aVar.e(12, this.f410289q);
            String str10 = this.f410290r;
            if (str10 == null) {
                return 0;
            }
            aVar.j(13, str10);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str11 = this.f410279d;
            if (str11 != null) {
                i17 += gl5.a.j(2, str11);
            }
            String str12 = this.f410280e;
            if (str12 != null) {
                i17 += gl5.a.j(3, str12);
            }
            String str13 = this.f410281f;
            if (str13 != null) {
                i17 += gl5.a.j(4, str13);
            }
            String str14 = this.f410282g;
            if (str14 != null) {
                i17 += gl5.a.j(5, str14);
            }
            String str15 = this.f410283h;
            if (str15 != null) {
                i17 += gl5.a.j(6, str15);
            }
            String str16 = this.f410284i;
            if (str16 != null) {
                i17 += gl5.a.j(7, str16);
            }
            String str17 = this.f410285m;
            if (str17 != null) {
                i17 += gl5.a.j(8, str17);
            }
            String str18 = this.f410286n;
            if (str18 != null) {
                i17 += gl5.a.j(9, str18);
            }
            int iE = i17 + gl5.a.e(10, this.f410287o);
            String str19 = this.f410288p;
            if (str19 != null) {
                iE += gl5.a.j(11, str19);
            }
            int iE2 = iE + gl5.a.e(12, this.f410289q);
            String str20 = this.f410290r;
            return str20 != null ? iE2 + gl5.a.j(13, str20) : iE2;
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
        sy syVar = (sy) objArr[1];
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
                    syVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                syVar.f410279d = aVar3.k(iIntValue);
                return 0;
            case 3:
                syVar.f410280e = aVar3.k(iIntValue);
                return 0;
            case 4:
                syVar.f410281f = aVar3.k(iIntValue);
                return 0;
            case 5:
                syVar.f410282g = aVar3.k(iIntValue);
                return 0;
            case 6:
                syVar.f410283h = aVar3.k(iIntValue);
                return 0;
            case 7:
                syVar.f410284i = aVar3.k(iIntValue);
                return 0;
            case 8:
                syVar.f410285m = aVar3.k(iIntValue);
                return 0;
            case 9:
                syVar.f410286n = aVar3.k(iIntValue);
                return 0;
            case 10:
                syVar.f410287o = aVar3.g(iIntValue);
                return 0;
            case 11:
                syVar.f410288p = aVar3.k(iIntValue);
                return 0;
            case 12:
                syVar.f410289q = aVar3.g(iIntValue);
                return 0;
            case 13:
                syVar.f410290r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
