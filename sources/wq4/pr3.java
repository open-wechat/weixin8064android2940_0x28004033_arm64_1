package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class pr3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f407580d;

    /* renamed from: e, reason: collision with root package name */
    public String f407581e;

    /* renamed from: f, reason: collision with root package name */
    public String f407582f;

    /* renamed from: g, reason: collision with root package name */
    public String f407583g;

    /* renamed from: h, reason: collision with root package name */
    public String f407584h;

    /* renamed from: i, reason: collision with root package name */
    public String f407585i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pr3)) {
            return false;
        }
        pr3 pr3Var = (pr3) fVar;
        return oy0.f.a(this.BaseResponse, pr3Var.BaseResponse) && oy0.f.a(this.f407580d, pr3Var.f407580d) && oy0.f.a(this.f407581e, pr3Var.f407581e) && oy0.f.a(this.f407582f, pr3Var.f407582f) && oy0.f.a(this.f407583g, pr3Var.f407583g) && oy0.f.a(this.f407584h, pr3Var.f407584h) && oy0.f.a(this.f407585i, pr3Var.f407585i);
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
            String str = this.f407580d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f407581e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f407582f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f407583g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f407584h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f407585i;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str7 = this.f407580d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            String str8 = this.f407581e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            String str9 = this.f407582f;
            if (str9 != null) {
                i17 += gl5.a.j(4, str9);
            }
            String str10 = this.f407583g;
            if (str10 != null) {
                i17 += gl5.a.j(5, str10);
            }
            String str11 = this.f407584h;
            if (str11 != null) {
                i17 += gl5.a.j(6, str11);
            }
            String str12 = this.f407585i;
            return str12 != null ? i17 + gl5.a.j(7, str12) : i17;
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
        pr3 pr3Var = (pr3) objArr[1];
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
                    pr3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                pr3Var.f407580d = aVar3.k(iIntValue);
                return 0;
            case 3:
                pr3Var.f407581e = aVar3.k(iIntValue);
                return 0;
            case 4:
                pr3Var.f407582f = aVar3.k(iIntValue);
                return 0;
            case 5:
                pr3Var.f407583g = aVar3.k(iIntValue);
                return 0;
            case 6:
                pr3Var.f407584h = aVar3.k(iIntValue);
                return 0;
            case 7:
                pr3Var.f407585i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
