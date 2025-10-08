package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes7.dex */
public class u40 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f244883d;

    /* renamed from: e, reason: collision with root package name */
    public String f244884e;

    /* renamed from: f, reason: collision with root package name */
    public String f244885f;

    /* renamed from: g, reason: collision with root package name */
    public String f244886g;

    /* renamed from: h, reason: collision with root package name */
    public String f244887h;

    /* renamed from: i, reason: collision with root package name */
    public String f244888i;

    /* renamed from: m, reason: collision with root package name */
    public String f244889m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f244890n = new boolean[9];

    static {
        new u40();
    }

    public String b() {
        return this.f244890n[8] ? this.f244889m : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u40)) {
            return false;
        }
        u40 u40Var = (u40) fVar;
        return oy0.f.a(this.BaseResponse, u40Var.BaseResponse) && oy0.f.a(this.f244883d, u40Var.f244883d) && oy0.f.a(this.f244884e, u40Var.f244884e) && oy0.f.a(this.f244885f, u40Var.f244885f) && oy0.f.a(this.f244886g, u40Var.f244886g) && oy0.f.a(this.f244887h, u40Var.f244887h) && oy0.f.a(this.f244888i, u40Var.f244888i) && oy0.f.a(this.f244889m, u40Var.f244889m);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f244890n[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new u40();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f244890n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f244883d;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f244884e;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f244885f;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f244886g;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            String str5 = this.f244887h;
            if (str5 != null && zArr[6]) {
                aVar.j(6, str5);
            }
            String str6 = this.f244888i;
            if (str6 != null && zArr[7]) {
                aVar.j(7, str6);
            }
            String str7 = this.f244889m;
            if (str7 != null && zArr[8]) {
                aVar.j(8, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                iJ = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            String str8 = this.f244883d;
            if (str8 != null && zArr[2]) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f244884e;
            if (str9 != null && zArr[3]) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f244885f;
            if (str10 != null && zArr[4]) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f244886g;
            if (str11 != null && zArr[5]) {
                iJ += gl5.a.j(5, str11);
            }
            String str12 = this.f244887h;
            if (str12 != null && zArr[6]) {
                iJ += gl5.a.j(6, str12);
            }
            String str13 = this.f244888i;
            if (str13 != null && zArr[7]) {
                iJ += gl5.a.j(7, str13);
            }
            String str14 = this.f244889m;
            return (str14 == null || !zArr[8]) ? iJ : iJ + gl5.a.j(8, str14);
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    wq4.kd kdVar3 = new wq4.kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    this.BaseResponse = kdVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f244883d = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244884e = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244885f = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244886g = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244887h = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244888i = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f244889m = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (u40) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f244890n[1] = true;
        return this;
    }
}
