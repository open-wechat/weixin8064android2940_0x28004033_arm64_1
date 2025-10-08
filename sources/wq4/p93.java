package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class p93 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f407194d;

    /* renamed from: e, reason: collision with root package name */
    public String f407195e;

    /* renamed from: f, reason: collision with root package name */
    public int f407196f;

    /* renamed from: g, reason: collision with root package name */
    public int f407197g;

    /* renamed from: h, reason: collision with root package name */
    public rs4 f407198h;

    /* renamed from: i, reason: collision with root package name */
    public int f407199i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p93)) {
            return false;
        }
        p93 p93Var = (p93) fVar;
        return oy0.f.a(this.BaseResponse, p93Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f407194d), Integer.valueOf(p93Var.f407194d)) && oy0.f.a(this.f407195e, p93Var.f407195e) && oy0.f.a(Integer.valueOf(this.f407196f), Integer.valueOf(p93Var.f407196f)) && oy0.f.a(Integer.valueOf(this.f407197g), Integer.valueOf(p93Var.f407197g)) && oy0.f.a(this.f407198h, p93Var.f407198h) && oy0.f.a(Integer.valueOf(this.f407199i), Integer.valueOf(p93Var.f407199i));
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
            aVar.e(2, this.f407194d);
            String str = this.f407195e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f407196f);
            aVar.e(5, this.f407197g);
            rs4 rs4Var = this.f407198h;
            if (rs4Var != null) {
                aVar.i(6, rs4Var.computeSize());
                this.f407198h.writeFields(aVar);
            }
            aVar.e(7, this.f407199i);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f407194d);
            String str2 = this.f407195e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            int iE = i17 + gl5.a.e(4, this.f407196f) + gl5.a.e(5, this.f407197g);
            rs4 rs4Var2 = this.f407198h;
            if (rs4Var2 != null) {
                iE += gl5.a.i(6, rs4Var2.computeSize());
            }
            return iE + gl5.a.e(7, this.f407199i);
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
        p93 p93Var = (p93) objArr[1];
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
                    p93Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                p93Var.f407194d = aVar3.g(iIntValue);
                return 0;
            case 3:
                p93Var.f407195e = aVar3.k(iIntValue);
                return 0;
            case 4:
                p93Var.f407196f = aVar3.g(iIntValue);
                return 0;
            case 5:
                p93Var.f407197g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    rs4 rs4Var3 = new rs4();
                    if (bArr2 != null && bArr2.length > 0) {
                        rs4Var3.parseFrom(bArr2);
                    }
                    p93Var.f407198h = rs4Var3;
                }
                return 0;
            case 7:
                p93Var.f407199i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
