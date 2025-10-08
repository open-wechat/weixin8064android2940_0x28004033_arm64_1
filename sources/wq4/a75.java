package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class a75 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public x65 f394505d;

    /* renamed from: e, reason: collision with root package name */
    public int f394506e;

    /* renamed from: f, reason: collision with root package name */
    public String f394507f;

    /* renamed from: g, reason: collision with root package name */
    public int f394508g;

    /* renamed from: h, reason: collision with root package name */
    public String f394509h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a75)) {
            return false;
        }
        a75 a75Var = (a75) fVar;
        return oy0.f.a(this.f394505d, a75Var.f394505d) && oy0.f.a(Integer.valueOf(this.f394506e), Integer.valueOf(a75Var.f394506e)) && oy0.f.a(this.BaseResponse, a75Var.BaseResponse) && oy0.f.a(this.f394507f, a75Var.f394507f) && oy0.f.a(Integer.valueOf(this.f394508g), Integer.valueOf(a75Var.f394508g)) && oy0.f.a(this.f394509h, a75Var.f394509h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            x65 x65Var = this.f394505d;
            if (x65Var != null) {
                aVar.i(1, x65Var.computeSize());
                this.f394505d.writeFields(aVar);
            }
            aVar.e(2, this.f394506e);
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(3, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f394507f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f394508g);
            String str2 = this.f394509h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            x65 x65Var2 = this.f394505d;
            int i17 = (x65Var2 != null ? 0 + gl5.a.i(1, x65Var2.computeSize()) : 0) + gl5.a.e(2, this.f394506e);
            kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null) {
                i17 += gl5.a.i(3, kdVar2.computeSize());
            }
            String str3 = this.f394507f;
            if (str3 != null) {
                i17 += gl5.a.j(4, str3);
            }
            int iE = i17 + gl5.a.e(5, this.f394508g);
            String str4 = this.f394509h;
            return str4 != null ? iE + gl5.a.j(6, str4) : iE;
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
        a75 a75Var = (a75) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    x65 x65Var3 = new x65();
                    if (bArr != null && bArr.length > 0) {
                        x65Var3.parseFrom(bArr);
                    }
                    a75Var.f394505d = x65Var3;
                }
                return 0;
            case 2:
                a75Var.f394506e = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    a75Var.BaseResponse = kdVar3;
                }
                return 0;
            case 4:
                a75Var.f394507f = aVar3.k(iIntValue);
                return 0;
            case 5:
                a75Var.f394508g = aVar3.g(iIntValue);
                return 0;
            case 6:
                a75Var.f394509h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
