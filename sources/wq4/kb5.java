package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class kb5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f403021d;

    /* renamed from: e, reason: collision with root package name */
    public ji4 f403022e;

    /* renamed from: f, reason: collision with root package name */
    public int f403023f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kb5)) {
            return false;
        }
        kb5 kb5Var = (kb5) fVar;
        return oy0.f.a(this.BaseResponse, kb5Var.BaseResponse) && oy0.f.a(this.f403021d, kb5Var.f403021d) && oy0.f.a(this.f403022e, kb5Var.f403022e) && oy0.f.a(Integer.valueOf(this.f403023f), Integer.valueOf(kb5Var.f403023f));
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
            String str = this.f403021d;
            if (str != null) {
                aVar.j(2, str);
            }
            ji4 ji4Var = this.f403022e;
            if (ji4Var != null) {
                aVar.i(3, ji4Var.computeSize());
                this.f403022e.writeFields(aVar);
            }
            aVar.e(4, this.f403023f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str2 = this.f403021d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            ji4 ji4Var2 = this.f403022e;
            if (ji4Var2 != null) {
                i17 += gl5.a.i(3, ji4Var2.computeSize());
            }
            return i17 + gl5.a.e(4, this.f403023f);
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
        kb5 kb5Var = (kb5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                kb5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            kb5Var.f403021d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            kb5Var.f403023f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            ji4 ji4Var3 = new ji4();
            if (bArr2 != null && bArr2.length > 0) {
                ji4Var3.parseFrom(bArr2);
            }
            kb5Var.f403022e = ji4Var3;
        }
        return 0;
    }
}
