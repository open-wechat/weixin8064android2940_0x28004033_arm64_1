package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class m53 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f404678d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f404679e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m53)) {
            return false;
        }
        m53 m53Var = (m53) fVar;
        return oy0.f.a(this.BaseRequest, m53Var.BaseRequest) && oy0.f.a(this.f404678d, m53Var.f404678d) && oy0.f.a(Integer.valueOf(this.f404679e), Integer.valueOf(m53Var.f404679e));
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
            aVar.g(2, 1, this.f404678d);
            aVar.e(3, this.f404679e);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.g(2, 1, this.f404678d) + gl5.a.e(3, this.f404679e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f404678d.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        m53 m53Var = (m53) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                m53Var.f404678d.add(aVar3.k(iIntValue));
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            m53Var.f404679e = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            jd jdVar3 = new jd();
            if (bArr2 != null && bArr2.length > 0) {
                jdVar3.parseFrom(bArr2);
            }
            m53Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
