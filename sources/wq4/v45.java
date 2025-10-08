package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class v45 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f412240d;

    /* renamed from: e, reason: collision with root package name */
    public String f412241e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v45)) {
            return false;
        }
        v45 v45Var = (v45) fVar;
        return oy0.f.a(this.BaseRequest, v45Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f412240d), Integer.valueOf(v45Var.f412240d)) && oy0.f.a(this.f412241e, v45Var.f412241e);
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
            aVar.e(2, this.f412240d);
            String str = this.f412241e;
            if (str != null) {
                aVar.j(100, str);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f412240d);
            String str2 = this.f412241e;
            return str2 != null ? i17 + gl5.a.j(100, str2) : i17;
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
        v45 v45Var = (v45) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                v45Var.f412240d = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 100) {
                return -1;
            }
            v45Var.f412241e = aVar3.k(iIntValue);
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
            v45Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
