package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class y80 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public z80 f246337d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f246338e = new boolean[2];

    static {
        new y80();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof y80) && oy0.f.a(this.f246337d, ((y80) fVar).f246337d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246338e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            z80 z80Var = this.f246337d;
            if (z80Var != null && zArr[1]) {
                aVar.i(1, z80Var.computeSize());
                this.f246337d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            z80 z80Var2 = this.f246337d;
            if (z80Var2 == null || !zArr[1]) {
                return 0;
            }
            return 0 + gl5.a.i(1, z80Var2.computeSize());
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            z80 z80Var3 = new z80();
            if (bArr != null && bArr.length > 0) {
                z80Var3.parseFrom(bArr);
            }
            this.f246337d = z80Var3;
        }
        zArr[1] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (y80) super.parseFrom(bArr);
    }
}
