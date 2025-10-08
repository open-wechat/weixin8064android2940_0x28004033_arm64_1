package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class il extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public zk f401685d;

    /* renamed from: e, reason: collision with root package name */
    public int f401686e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof il)) {
            return false;
        }
        il ilVar = (il) fVar;
        return oy0.f.a(this.f401685d, ilVar.f401685d) && oy0.f.a(Integer.valueOf(this.f401686e), Integer.valueOf(ilVar.f401686e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            zk zkVar = this.f401685d;
            if (zkVar != null) {
                aVar.i(1, zkVar.computeSize());
                this.f401685d.writeFields(aVar);
            }
            aVar.e(2, this.f401686e);
            return 0;
        }
        if (i16 == 1) {
            zk zkVar2 = this.f401685d;
            return (zkVar2 != null ? 0 + gl5.a.i(1, zkVar2.computeSize()) : 0) + gl5.a.e(2, this.f401686e);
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
        il ilVar = (il) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            ilVar.f401686e = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            zk zkVar3 = new zk();
            if (bArr != null && bArr.length > 0) {
                zkVar3.parseFrom(bArr);
            }
            ilVar.f401685d = zkVar3;
        }
        return 0;
    }
}
