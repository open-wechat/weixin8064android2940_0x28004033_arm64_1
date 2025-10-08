package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class pu extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f407637d;

    /* renamed from: e, reason: collision with root package name */
    public String f407638e;

    /* renamed from: f, reason: collision with root package name */
    public String f407639f;

    /* renamed from: g, reason: collision with root package name */
    public String f407640g;

    /* renamed from: h, reason: collision with root package name */
    public String f407641h;

    /* renamed from: i, reason: collision with root package name */
    public int f407642i;

    /* renamed from: m, reason: collision with root package name */
    public String f407643m;

    /* renamed from: n, reason: collision with root package name */
    public String f407644n;

    /* renamed from: o, reason: collision with root package name */
    public String f407645o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pu)) {
            return false;
        }
        pu puVar = (pu) fVar;
        return oy0.f.a(this.BaseResponse, puVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f407637d), Integer.valueOf(puVar.f407637d)) && oy0.f.a(this.f407638e, puVar.f407638e) && oy0.f.a(this.f407639f, puVar.f407639f) && oy0.f.a(this.f407640g, puVar.f407640g) && oy0.f.a(this.f407641h, puVar.f407641h) && oy0.f.a(Integer.valueOf(this.f407642i), Integer.valueOf(puVar.f407642i)) && oy0.f.a(this.f407643m, puVar.f407643m) && oy0.f.a(this.f407644n, puVar.f407644n) && oy0.f.a(this.f407645o, puVar.f407645o);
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
            aVar.e(2, this.f407637d);
            String str = this.f407638e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f407639f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f407640g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f407641h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f407642i);
            String str5 = this.f407643m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f407644n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f407645o;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f407637d);
            String str8 = this.f407638e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            String str9 = this.f407639f;
            if (str9 != null) {
                i17 += gl5.a.j(4, str9);
            }
            String str10 = this.f407640g;
            if (str10 != null) {
                i17 += gl5.a.j(5, str10);
            }
            String str11 = this.f407641h;
            if (str11 != null) {
                i17 += gl5.a.j(6, str11);
            }
            int iE = i17 + gl5.a.e(7, this.f407642i);
            String str12 = this.f407643m;
            if (str12 != null) {
                iE += gl5.a.j(8, str12);
            }
            String str13 = this.f407644n;
            if (str13 != null) {
                iE += gl5.a.j(9, str13);
            }
            String str14 = this.f407645o;
            return str14 != null ? iE + gl5.a.j(10, str14) : iE;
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
        pu puVar = (pu) objArr[1];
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
                    puVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                puVar.f407637d = aVar3.g(iIntValue);
                return 0;
            case 3:
                puVar.f407638e = aVar3.k(iIntValue);
                return 0;
            case 4:
                puVar.f407639f = aVar3.k(iIntValue);
                return 0;
            case 5:
                puVar.f407640g = aVar3.k(iIntValue);
                return 0;
            case 6:
                puVar.f407641h = aVar3.k(iIntValue);
                return 0;
            case 7:
                puVar.f407642i = aVar3.g(iIntValue);
                return 0;
            case 8:
                puVar.f407643m = aVar3.k(iIntValue);
                return 0;
            case 9:
                puVar.f407644n = aVar3.k(iIntValue);
                return 0;
            case 10:
                puVar.f407645o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
