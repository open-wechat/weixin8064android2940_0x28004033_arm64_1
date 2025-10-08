package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class jw0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f402718d;

    /* renamed from: e, reason: collision with root package name */
    public f61 f402719e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jw0)) {
            return false;
        }
        jw0 jw0Var = (jw0) fVar;
        return oy0.f.a(this.f402718d, jw0Var.f402718d) && oy0.f.a(this.f402719e, jw0Var.f402719e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f402718d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            f61 f61Var = this.f402719e;
            if (f61Var != null) {
                aVar.i(2, f61Var.computeSize());
                this.f402719e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar2 = this.f402718d;
            int iB = gVar2 != null ? 0 + gl5.a.b(1, gVar2) : 0;
            f61 f61Var2 = this.f402719e;
            return f61Var2 != null ? iB + gl5.a.i(2, f61Var2.computeSize()) : iB;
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
        jw0 jw0Var = (jw0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            jw0Var.f402718d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            f61 f61Var3 = new f61();
            if (bArr != null && bArr.length > 0) {
                f61Var3.parseFrom(bArr);
            }
            jw0Var.f402719e = f61Var3;
        }
        return 0;
    }
}
