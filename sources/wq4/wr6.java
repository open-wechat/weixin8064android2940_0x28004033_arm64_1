package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class wr6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public yq6 f413663d;

    /* renamed from: e, reason: collision with root package name */
    public int f413664e;

    /* renamed from: f, reason: collision with root package name */
    public int f413665f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wr6)) {
            return false;
        }
        wr6 wr6Var = (wr6) fVar;
        return oy0.f.a(this.f413663d, wr6Var.f413663d) && oy0.f.a(Integer.valueOf(this.f413664e), Integer.valueOf(wr6Var.f413664e)) && oy0.f.a(Integer.valueOf(this.f413665f), Integer.valueOf(wr6Var.f413665f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            yq6 yq6Var = this.f413663d;
            if (yq6Var != null) {
                aVar.i(1, yq6Var.computeSize());
                this.f413663d.writeFields(aVar);
            }
            aVar.e(2, this.f413664e);
            aVar.e(3, this.f413665f);
            return 0;
        }
        if (i16 == 1) {
            yq6 yq6Var2 = this.f413663d;
            return (yq6Var2 != null ? 0 + gl5.a.i(1, yq6Var2.computeSize()) : 0) + gl5.a.e(2, this.f413664e) + gl5.a.e(3, this.f413665f);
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
        wr6 wr6Var = (wr6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                wr6Var.f413664e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            wr6Var.f413665f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            yq6 yq6Var3 = new yq6();
            if (bArr != null && bArr.length > 0) {
                yq6Var3.parseFrom(bArr);
            }
            wr6Var.f413663d = yq6Var3;
        }
        return 0;
    }
}
