package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class hf5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f400766d;

    /* renamed from: e, reason: collision with root package name */
    public String f400767e;

    /* renamed from: f, reason: collision with root package name */
    public int f400768f;

    /* renamed from: g, reason: collision with root package name */
    public int f400769g;

    /* renamed from: h, reason: collision with root package name */
    public int f400770h;

    /* renamed from: i, reason: collision with root package name */
    public String f400771i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hf5)) {
            return false;
        }
        hf5 hf5Var = (hf5) fVar;
        return oy0.f.a(this.BaseResponse, hf5Var.BaseResponse) && oy0.f.a(this.f400766d, hf5Var.f400766d) && oy0.f.a(this.f400767e, hf5Var.f400767e) && oy0.f.a(Integer.valueOf(this.f400768f), Integer.valueOf(hf5Var.f400768f)) && oy0.f.a(Integer.valueOf(this.f400769g), Integer.valueOf(hf5Var.f400769g)) && oy0.f.a(Integer.valueOf(this.f400770h), Integer.valueOf(hf5Var.f400770h)) && oy0.f.a(this.f400771i, hf5Var.f400771i);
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
            String str = this.f400766d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f400767e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f400768f);
            aVar.e(5, this.f400769g);
            aVar.e(6, this.f400770h);
            String str3 = this.f400771i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f400766d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f400767e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iE = i17 + gl5.a.e(4, this.f400768f) + gl5.a.e(5, this.f400769g) + gl5.a.e(6, this.f400770h);
            String str6 = this.f400771i;
            return str6 != null ? iE + gl5.a.j(7, str6) : iE;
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
        hf5 hf5Var = (hf5) objArr[1];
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
                    hf5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                hf5Var.f400766d = aVar3.k(iIntValue);
                return 0;
            case 3:
                hf5Var.f400767e = aVar3.k(iIntValue);
                return 0;
            case 4:
                hf5Var.f400768f = aVar3.g(iIntValue);
                return 0;
            case 5:
                hf5Var.f400769g = aVar3.g(iIntValue);
                return 0;
            case 6:
                hf5Var.f400770h = aVar3.g(iIntValue);
                return 0;
            case 7:
                hf5Var.f400771i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
