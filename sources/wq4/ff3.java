package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ff3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f399019d;

    /* renamed from: e, reason: collision with root package name */
    public String f399020e;

    /* renamed from: f, reason: collision with root package name */
    public String f399021f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ff3)) {
            return false;
        }
        ff3 ff3Var = (ff3) fVar;
        return oy0.f.a(this.BaseResponse, ff3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f399019d), Integer.valueOf(ff3Var.f399019d)) && oy0.f.a(this.f399020e, ff3Var.f399020e) && oy0.f.a(this.f399021f, ff3Var.f399021f);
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
            aVar.e(2, this.f399019d);
            String str = this.f399020e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f399021f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f399019d);
            String str3 = this.f399020e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f399021f;
            return str4 != null ? i17 + gl5.a.j(4, str4) : i17;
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
        ff3 ff3Var = (ff3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                ff3Var.f399019d = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                ff3Var.f399020e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            ff3Var.f399021f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            kd kdVar3 = new kd();
            if (bArr != null && bArr.length > 0) {
                kdVar3.parseFrom(bArr);
            }
            ff3Var.BaseResponse = kdVar3;
        }
        return 0;
    }
}
