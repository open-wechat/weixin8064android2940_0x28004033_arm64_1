package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class rg extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f409032d;

    /* renamed from: e, reason: collision with root package name */
    public int f409033e;

    /* renamed from: f, reason: collision with root package name */
    public String f409034f;

    /* renamed from: g, reason: collision with root package name */
    public String f409035g;

    /* renamed from: h, reason: collision with root package name */
    public String f409036h;

    /* renamed from: i, reason: collision with root package name */
    public String f409037i;

    /* renamed from: m, reason: collision with root package name */
    public String f409038m;

    /* renamed from: n, reason: collision with root package name */
    public String f409039n;

    /* renamed from: o, reason: collision with root package name */
    public String f409040o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rg)) {
            return false;
        }
        rg rgVar = (rg) fVar;
        return oy0.f.a(this.BaseRequest, rgVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f409032d), Integer.valueOf(rgVar.f409032d)) && oy0.f.a(Integer.valueOf(this.f409033e), Integer.valueOf(rgVar.f409033e)) && oy0.f.a(this.f409034f, rgVar.f409034f) && oy0.f.a(this.f409035g, rgVar.f409035g) && oy0.f.a(this.f409036h, rgVar.f409036h) && oy0.f.a(this.f409037i, rgVar.f409037i) && oy0.f.a(this.f409038m, rgVar.f409038m) && oy0.f.a(this.f409039n, rgVar.f409039n) && oy0.f.a(this.f409040o, rgVar.f409040o);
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
            aVar.e(2, this.f409032d);
            aVar.e(3, this.f409033e);
            String str = this.f409034f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f409035g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f409036h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f409037i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f409038m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f409039n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f409040o;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f409032d) + gl5.a.e(3, this.f409033e);
            String str8 = this.f409034f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f409035g;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            String str10 = this.f409036h;
            if (str10 != null) {
                i17 += gl5.a.j(6, str10);
            }
            String str11 = this.f409037i;
            if (str11 != null) {
                i17 += gl5.a.j(7, str11);
            }
            String str12 = this.f409038m;
            if (str12 != null) {
                i17 += gl5.a.j(8, str12);
            }
            String str13 = this.f409039n;
            if (str13 != null) {
                i17 += gl5.a.j(9, str13);
            }
            String str14 = this.f409040o;
            return str14 != null ? i17 + gl5.a.j(10, str14) : i17;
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
        rg rgVar = (rg) objArr[1];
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
                    rgVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                rgVar.f409032d = aVar3.g(iIntValue);
                return 0;
            case 3:
                rgVar.f409033e = aVar3.g(iIntValue);
                return 0;
            case 4:
                rgVar.f409034f = aVar3.k(iIntValue);
                return 0;
            case 5:
                rgVar.f409035g = aVar3.k(iIntValue);
                return 0;
            case 6:
                rgVar.f409036h = aVar3.k(iIntValue);
                return 0;
            case 7:
                rgVar.f409037i = aVar3.k(iIntValue);
                return 0;
            case 8:
                rgVar.f409038m = aVar3.k(iIntValue);
                return 0;
            case 9:
                rgVar.f409039n = aVar3.k(iIntValue);
                return 0;
            case 10:
                rgVar.f409040o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
