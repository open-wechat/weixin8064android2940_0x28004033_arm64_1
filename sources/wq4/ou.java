package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ou extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f406794d;

    /* renamed from: e, reason: collision with root package name */
    public int f406795e;

    /* renamed from: f, reason: collision with root package name */
    public String f406796f;

    /* renamed from: g, reason: collision with root package name */
    public String f406797g;

    /* renamed from: h, reason: collision with root package name */
    public int f406798h;

    /* renamed from: i, reason: collision with root package name */
    public int f406799i;

    /* renamed from: m, reason: collision with root package name */
    public String f406800m;

    /* renamed from: n, reason: collision with root package name */
    public String f406801n;

    /* renamed from: o, reason: collision with root package name */
    public String f406802o;

    /* renamed from: p, reason: collision with root package name */
    public String f406803p;

    /* renamed from: q, reason: collision with root package name */
    public String f406804q;

    /* renamed from: r, reason: collision with root package name */
    public int f406805r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ou)) {
            return false;
        }
        ou ouVar = (ou) fVar;
        return oy0.f.a(this.BaseRequest, ouVar.BaseRequest) && oy0.f.a(this.f406794d, ouVar.f406794d) && oy0.f.a(Integer.valueOf(this.f406795e), Integer.valueOf(ouVar.f406795e)) && oy0.f.a(this.f406796f, ouVar.f406796f) && oy0.f.a(this.f406797g, ouVar.f406797g) && oy0.f.a(Integer.valueOf(this.f406798h), Integer.valueOf(ouVar.f406798h)) && oy0.f.a(Integer.valueOf(this.f406799i), Integer.valueOf(ouVar.f406799i)) && oy0.f.a(this.f406800m, ouVar.f406800m) && oy0.f.a(this.f406801n, ouVar.f406801n) && oy0.f.a(this.f406802o, ouVar.f406802o) && oy0.f.a(this.f406803p, ouVar.f406803p) && oy0.f.a(this.f406804q, ouVar.f406804q) && oy0.f.a(Integer.valueOf(this.f406805r), Integer.valueOf(ouVar.f406805r));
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
            String str = this.f406794d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f406795e);
            String str2 = this.f406796f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f406797g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f406798h);
            aVar.e(7, this.f406799i);
            String str4 = this.f406800m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f406801n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f406802o;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            String str7 = this.f406803p;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            String str8 = this.f406804q;
            if (str8 != null) {
                aVar.j(12, str8);
            }
            aVar.e(13, this.f406805r);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str9 = this.f406794d;
            if (str9 != null) {
                i17 += gl5.a.j(2, str9);
            }
            int iE = i17 + gl5.a.e(3, this.f406795e);
            String str10 = this.f406796f;
            if (str10 != null) {
                iE += gl5.a.j(4, str10);
            }
            String str11 = this.f406797g;
            if (str11 != null) {
                iE += gl5.a.j(5, str11);
            }
            int iE2 = iE + gl5.a.e(6, this.f406798h) + gl5.a.e(7, this.f406799i);
            String str12 = this.f406800m;
            if (str12 != null) {
                iE2 += gl5.a.j(8, str12);
            }
            String str13 = this.f406801n;
            if (str13 != null) {
                iE2 += gl5.a.j(9, str13);
            }
            String str14 = this.f406802o;
            if (str14 != null) {
                iE2 += gl5.a.j(10, str14);
            }
            String str15 = this.f406803p;
            if (str15 != null) {
                iE2 += gl5.a.j(11, str15);
            }
            String str16 = this.f406804q;
            if (str16 != null) {
                iE2 += gl5.a.j(12, str16);
            }
            return iE2 + gl5.a.e(13, this.f406805r);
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
        ou ouVar = (ou) objArr[1];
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
                    ouVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ouVar.f406794d = aVar3.k(iIntValue);
                return 0;
            case 3:
                ouVar.f406795e = aVar3.g(iIntValue);
                return 0;
            case 4:
                ouVar.f406796f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ouVar.f406797g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ouVar.f406798h = aVar3.g(iIntValue);
                return 0;
            case 7:
                ouVar.f406799i = aVar3.g(iIntValue);
                return 0;
            case 8:
                ouVar.f406800m = aVar3.k(iIntValue);
                return 0;
            case 9:
                ouVar.f406801n = aVar3.k(iIntValue);
                return 0;
            case 10:
                ouVar.f406802o = aVar3.k(iIntValue);
                return 0;
            case 11:
                ouVar.f406803p = aVar3.k(iIntValue);
                return 0;
            case 12:
                ouVar.f406804q = aVar3.k(iIntValue);
                return 0;
            case 13:
                ouVar.f406805r = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
