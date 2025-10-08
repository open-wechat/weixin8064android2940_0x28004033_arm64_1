package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class zs6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public bt6 f416363d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof zs6) && oy0.f.a(this.f416363d, ((zs6) fVar).f416363d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            bt6 bt6Var = this.f416363d;
            if (bt6Var != null) {
                aVar.i(1, bt6Var.computeSize());
                this.f416363d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            bt6 bt6Var2 = this.f416363d;
            if (bt6Var2 != null) {
                return 0 + gl5.a.i(1, bt6Var2.computeSize());
            }
            return 0;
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
        zs6 zs6Var = (zs6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            bt6 bt6Var3 = new bt6();
            if (bArr != null && bArr.length > 0) {
                bt6Var3.parseFrom(bArr);
            }
            zs6Var.f416363d = bt6Var3;
        }
        return 0;
    }
}
