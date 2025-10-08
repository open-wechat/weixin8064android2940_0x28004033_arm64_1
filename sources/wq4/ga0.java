package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ga0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public zv4 f399737d;

    /* renamed from: e */
    public long f399738e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ga0)) {
            return false;
        }
        ga0 ga0Var = (ga0) fVar;
        return oy0.f.a(this.f399737d, ga0Var.f399737d) && oy0.f.a(Long.valueOf(this.f399738e), Long.valueOf(ga0Var.f399738e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            zv4 zv4Var = this.f399737d;
            if (zv4Var != null) {
                aVar.i(1, zv4Var.computeSize());
                this.f399737d.writeFields(aVar);
            }
            aVar.h(2, this.f399738e);
            return 0;
        }
        if (i16 == 1) {
            zv4 zv4Var2 = this.f399737d;
            return (zv4Var2 != null ? 0 + gl5.a.i(1, zv4Var2.computeSize()) : 0) + gl5.a.h(2, this.f399738e);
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
        ga0 ga0Var = (ga0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            ga0Var.f399738e = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            zv4 zv4Var3 = new zv4();
            if (bArr != null && bArr.length > 0) {
                zv4Var3.parseFrom(bArr);
            }
            ga0Var.f399737d = zv4Var3;
        }
        return 0;
    }
}
