package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class sk extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f409930d;

    /* renamed from: e, reason: collision with root package name */
    public String f409931e;

    /* renamed from: f, reason: collision with root package name */
    public String f409932f;

    /* renamed from: g, reason: collision with root package name */
    public String f409933g;

    /* renamed from: h, reason: collision with root package name */
    public String f409934h;

    /* renamed from: i, reason: collision with root package name */
    public int f409935i;

    /* renamed from: m, reason: collision with root package name */
    public String f409936m;

    /* renamed from: n, reason: collision with root package name */
    public String f409937n;

    /* renamed from: o, reason: collision with root package name */
    public String f409938o;

    /* renamed from: p, reason: collision with root package name */
    public int f409939p;

    /* renamed from: q, reason: collision with root package name */
    public String f409940q;

    /* renamed from: r, reason: collision with root package name */
    public int f409941r;

    /* renamed from: s, reason: collision with root package name */
    public int f409942s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sk)) {
            return false;
        }
        sk skVar = (sk) fVar;
        return oy0.f.a(this.BaseRequest, skVar.BaseRequest) && oy0.f.a(this.f409930d, skVar.f409930d) && oy0.f.a(this.f409931e, skVar.f409931e) && oy0.f.a(this.f409932f, skVar.f409932f) && oy0.f.a(this.f409933g, skVar.f409933g) && oy0.f.a(this.f409934h, skVar.f409934h) && oy0.f.a(Integer.valueOf(this.f409935i), Integer.valueOf(skVar.f409935i)) && oy0.f.a(this.f409936m, skVar.f409936m) && oy0.f.a(this.f409937n, skVar.f409937n) && oy0.f.a(this.f409938o, skVar.f409938o) && oy0.f.a(Integer.valueOf(this.f409939p), Integer.valueOf(skVar.f409939p)) && oy0.f.a(this.f409940q, skVar.f409940q) && oy0.f.a(Integer.valueOf(this.f409941r), Integer.valueOf(skVar.f409941r)) && oy0.f.a(Integer.valueOf(this.f409942s), Integer.valueOf(skVar.f409942s));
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
            String str = this.f409930d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f409931e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f409932f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f409933g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f409934h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f409935i);
            String str6 = this.f409936m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f409937n;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            String str8 = this.f409938o;
            if (str8 != null) {
                aVar.j(10, str8);
            }
            aVar.e(11, this.f409939p);
            String str9 = this.f409940q;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            aVar.e(13, this.f409941r);
            aVar.e(14, this.f409942s);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str10 = this.f409930d;
            if (str10 != null) {
                i17 += gl5.a.j(2, str10);
            }
            String str11 = this.f409931e;
            if (str11 != null) {
                i17 += gl5.a.j(3, str11);
            }
            String str12 = this.f409932f;
            if (str12 != null) {
                i17 += gl5.a.j(4, str12);
            }
            String str13 = this.f409933g;
            if (str13 != null) {
                i17 += gl5.a.j(5, str13);
            }
            String str14 = this.f409934h;
            if (str14 != null) {
                i17 += gl5.a.j(6, str14);
            }
            int iE = i17 + gl5.a.e(7, this.f409935i);
            String str15 = this.f409936m;
            if (str15 != null) {
                iE += gl5.a.j(8, str15);
            }
            String str16 = this.f409937n;
            if (str16 != null) {
                iE += gl5.a.j(9, str16);
            }
            String str17 = this.f409938o;
            if (str17 != null) {
                iE += gl5.a.j(10, str17);
            }
            int iE2 = iE + gl5.a.e(11, this.f409939p);
            String str18 = this.f409940q;
            if (str18 != null) {
                iE2 += gl5.a.j(12, str18);
            }
            return iE2 + gl5.a.e(13, this.f409941r) + gl5.a.e(14, this.f409942s);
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
        sk skVar = (sk) objArr[1];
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
                    skVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                skVar.f409930d = aVar3.k(iIntValue);
                return 0;
            case 3:
                skVar.f409931e = aVar3.k(iIntValue);
                return 0;
            case 4:
                skVar.f409932f = aVar3.k(iIntValue);
                return 0;
            case 5:
                skVar.f409933g = aVar3.k(iIntValue);
                return 0;
            case 6:
                skVar.f409934h = aVar3.k(iIntValue);
                return 0;
            case 7:
                skVar.f409935i = aVar3.g(iIntValue);
                return 0;
            case 8:
                skVar.f409936m = aVar3.k(iIntValue);
                return 0;
            case 9:
                skVar.f409937n = aVar3.k(iIntValue);
                return 0;
            case 10:
                skVar.f409938o = aVar3.k(iIntValue);
                return 0;
            case 11:
                skVar.f409939p = aVar3.g(iIntValue);
                return 0;
            case 12:
                skVar.f409940q = aVar3.k(iIntValue);
                return 0;
            case 13:
                skVar.f409941r = aVar3.g(iIntValue);
                return 0;
            case 14:
                skVar.f409942s = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
