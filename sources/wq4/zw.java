package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class zw extends yf5 {

    /* renamed from: d */
    public int f416427d;

    /* renamed from: e */
    public String f416428e;

    /* renamed from: f */
    public String f416429f;

    /* renamed from: g */
    public String f416430g;

    /* renamed from: h */
    public String f416431h;

    /* renamed from: i */
    public String f416432i;

    /* renamed from: m */
    public bu6 f416433m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zw)) {
            return false;
        }
        zw zwVar = (zw) fVar;
        return oy0.f.a(this.BaseResponse, zwVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f416427d), Integer.valueOf(zwVar.f416427d)) && oy0.f.a(this.f416428e, zwVar.f416428e) && oy0.f.a(this.f416429f, zwVar.f416429f) && oy0.f.a(this.f416430g, zwVar.f416430g) && oy0.f.a(this.f416431h, zwVar.f416431h) && oy0.f.a(this.f416432i, zwVar.f416432i) && oy0.f.a(this.f416433m, zwVar.f416433m);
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
            aVar.e(2, this.f416427d);
            String str = this.f416428e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f416429f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f416430g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f416431h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f416432i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            bu6 bu6Var = this.f416433m;
            if (bu6Var != null) {
                aVar.i(8, bu6Var.computeSize());
                this.f416433m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f416427d);
            String str6 = this.f416428e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f416429f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f416430g;
            if (str8 != null) {
                i17 += gl5.a.j(5, str8);
            }
            String str9 = this.f416431h;
            if (str9 != null) {
                i17 += gl5.a.j(6, str9);
            }
            String str10 = this.f416432i;
            if (str10 != null) {
                i17 += gl5.a.j(7, str10);
            }
            bu6 bu6Var2 = this.f416433m;
            return bu6Var2 != null ? i17 + gl5.a.i(8, bu6Var2.computeSize()) : i17;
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
        zw zwVar = (zw) objArr[1];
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
                    zwVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                zwVar.f416427d = aVar3.g(iIntValue);
                return 0;
            case 3:
                zwVar.f416428e = aVar3.k(iIntValue);
                return 0;
            case 4:
                zwVar.f416429f = aVar3.k(iIntValue);
                return 0;
            case 5:
                zwVar.f416430g = aVar3.k(iIntValue);
                return 0;
            case 6:
                zwVar.f416431h = aVar3.k(iIntValue);
                return 0;
            case 7:
                zwVar.f416432i = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    bu6 bu6Var3 = new bu6();
                    if (bArr2 != null && bArr2.length > 0) {
                        bu6Var3.parseFrom(bArr2);
                    }
                    zwVar.f416433m = bu6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
