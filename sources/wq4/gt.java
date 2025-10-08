package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class gt extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f400261d;

    /* renamed from: e, reason: collision with root package name */
    public String f400262e;

    /* renamed from: f, reason: collision with root package name */
    public String f400263f;

    /* renamed from: g, reason: collision with root package name */
    public String f400264g;

    /* renamed from: h, reason: collision with root package name */
    public String f400265h;

    /* renamed from: i, reason: collision with root package name */
    public String f400266i;

    /* renamed from: m, reason: collision with root package name */
    public String f400267m;

    /* renamed from: n, reason: collision with root package name */
    public String f400268n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gt)) {
            return false;
        }
        gt gtVar = (gt) fVar;
        return oy0.f.a(this.BaseResponse, gtVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f400261d), Integer.valueOf(gtVar.f400261d)) && oy0.f.a(this.f400262e, gtVar.f400262e) && oy0.f.a(this.f400263f, gtVar.f400263f) && oy0.f.a(this.f400264g, gtVar.f400264g) && oy0.f.a(this.f400265h, gtVar.f400265h) && oy0.f.a(this.f400266i, gtVar.f400266i) && oy0.f.a(this.f400267m, gtVar.f400267m) && oy0.f.a(this.f400268n, gtVar.f400268n);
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
            aVar.e(2, this.f400261d);
            String str = this.f400262e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f400263f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f400264g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f400265h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f400266i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f400267m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f400268n;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f400261d);
            String str8 = this.f400262e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            String str9 = this.f400263f;
            if (str9 != null) {
                i17 += gl5.a.j(4, str9);
            }
            String str10 = this.f400264g;
            if (str10 != null) {
                i17 += gl5.a.j(5, str10);
            }
            String str11 = this.f400265h;
            if (str11 != null) {
                i17 += gl5.a.j(6, str11);
            }
            String str12 = this.f400266i;
            if (str12 != null) {
                i17 += gl5.a.j(7, str12);
            }
            String str13 = this.f400267m;
            if (str13 != null) {
                i17 += gl5.a.j(8, str13);
            }
            String str14 = this.f400268n;
            return str14 != null ? i17 + gl5.a.j(9, str14) : i17;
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
        gt gtVar = (gt) objArr[1];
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
                    gtVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                gtVar.f400261d = aVar3.g(iIntValue);
                return 0;
            case 3:
                gtVar.f400262e = aVar3.k(iIntValue);
                return 0;
            case 4:
                gtVar.f400263f = aVar3.k(iIntValue);
                return 0;
            case 5:
                gtVar.f400264g = aVar3.k(iIntValue);
                return 0;
            case 6:
                gtVar.f400265h = aVar3.k(iIntValue);
                return 0;
            case 7:
                gtVar.f400266i = aVar3.k(iIntValue);
                return 0;
            case 8:
                gtVar.f400267m = aVar3.k(iIntValue);
                return 0;
            case 9:
                gtVar.f400268n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
