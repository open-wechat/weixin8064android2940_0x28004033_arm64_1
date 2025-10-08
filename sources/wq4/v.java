package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v extends yf5 {

    /* renamed from: d */
    public int f412123d = 268513600;

    /* renamed from: e */
    public String f412124e = "\u8bf7\u6c42\u4e0d\u6210\u529f\uff0c\u8bf7\u7a0d\u5019\u518d\u8bd5";

    /* renamed from: f */
    public String f412125f;

    /* renamed from: g */
    public String f412126g;

    /* renamed from: h */
    public String f412127h;

    /* renamed from: i */
    public String f412128i;

    /* renamed from: m */
    public a f412129m;

    /* renamed from: n */
    public String f412130n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v)) {
            return false;
        }
        v vVar = (v) fVar;
        return oy0.f.a(this.BaseResponse, vVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f412123d), Integer.valueOf(vVar.f412123d)) && oy0.f.a(this.f412124e, vVar.f412124e) && oy0.f.a(this.f412125f, vVar.f412125f) && oy0.f.a(this.f412126g, vVar.f412126g) && oy0.f.a(this.f412127h, vVar.f412127h) && oy0.f.a(this.f412128i, vVar.f412128i) && oy0.f.a(this.f412129m, vVar.f412129m) && oy0.f.a(this.f412130n, vVar.f412130n);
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
            aVar.e(2, this.f412123d);
            String str = this.f412124e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f412125f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f412126g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f412127h;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f412128i;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            a aVar2 = this.f412129m;
            if (aVar2 != null) {
                aVar.i(9, aVar2.computeSize());
                this.f412129m.writeFields(aVar);
            }
            String str6 = this.f412130n;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f412123d);
            String str7 = this.f412124e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f412125f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f412126g;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            String str10 = this.f412127h;
            if (str10 != null) {
                i17 += gl5.a.j(7, str10);
            }
            String str11 = this.f412128i;
            if (str11 != null) {
                i17 += gl5.a.j(8, str11);
            }
            a aVar3 = this.f412129m;
            if (aVar3 != null) {
                i17 += gl5.a.i(9, aVar3.computeSize());
            }
            String str12 = this.f412130n;
            return str12 != null ? i17 + gl5.a.j(10, str12) : i17;
        }
        if (i16 == 2) {
            hl5.a aVar4 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4)) {
                if (!super.populateBuilderWithField(aVar4, this, nextFieldNumber)) {
                    aVar4.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar5 = (hl5.a) objArr[0];
        v vVar = (v) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar5.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    vVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                vVar.f412123d = aVar5.g(iIntValue);
                return 0;
            case 3:
                vVar.f412124e = aVar5.k(iIntValue);
                return 0;
            case 4:
                vVar.f412125f = aVar5.k(iIntValue);
                return 0;
            case 5:
                vVar.f412126g = aVar5.k(iIntValue);
                return 0;
            case 6:
            default:
                return -1;
            case 7:
                vVar.f412127h = aVar5.k(iIntValue);
                return 0;
            case 8:
                vVar.f412128i = aVar5.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar5.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    a aVar6 = new a();
                    if (bArr2 != null && bArr2.length > 0) {
                        aVar6.parseFrom(bArr2);
                    }
                    vVar.f412129m = aVar6;
                }
                return 0;
            case 10:
                vVar.f412130n = aVar5.k(iIntValue);
                return 0;
        }
    }
}
