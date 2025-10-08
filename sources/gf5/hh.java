package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class hh extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ih f240731d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f240732e = new boolean[2];

    static {
        new hh();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public hh parseFrom(byte[] bArr) {
        return (hh) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof hh) && oy0.f.a(this.f240731d, ((hh) fVar).f240731d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new hh();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240732e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ih ihVar = this.f240731d;
            if (ihVar != null && zArr[1]) {
                aVar.i(1, ihVar.computeSize());
                this.f240731d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            ih ihVar2 = this.f240731d;
            if (ihVar2 == null || !zArr[1]) {
                return 0;
            }
            return 0 + gl5.a.i(1, ihVar2.computeSize());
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
            ih ihVar3 = new ih();
            if (bArr != null && bArr.length > 0) {
                ihVar3.parseFrom(bArr);
            }
            this.f240731d = ihVar3;
        }
        zArr[1] = true;
        return 0;
    }
}
