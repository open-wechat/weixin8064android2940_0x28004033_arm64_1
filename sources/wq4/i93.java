package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class i93 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f401420d;

    /* renamed from: e, reason: collision with root package name */
    public String f401421e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i93)) {
            return false;
        }
        i93 i93Var = (i93) fVar;
        return oy0.f.a(this.BaseRequest, i93Var.BaseRequest) && oy0.f.a(this.f401420d, i93Var.f401420d) && oy0.f.a(this.f401421e, i93Var.f401421e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f401420d;
            if (str != null) {
                aVar.j(101, str);
            }
            String str2 = this.f401421e;
            if (str2 != null) {
                aVar.j(103, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f401420d;
            if (str3 != null) {
                i17 += gl5.a.j(101, str3);
            }
            String str4 = this.f401421e;
            return str4 != null ? i17 + gl5.a.j(103, str4) : i17;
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
        i93 i93Var = (i93) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 101) {
                i93Var.f401420d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 103) {
                return -1;
            }
            i93Var.f401421e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            jd jdVar3 = new jd();
            if (bArr != null && bArr.length > 0) {
                jdVar3.parseFrom(bArr);
            }
            i93Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
