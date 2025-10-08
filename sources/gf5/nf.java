package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class nf extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public mf f242772d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f242773e = new boolean[2];

    static {
        new nf();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public nf parseFrom(byte[] bArr) {
        return (nf) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof nf) && oy0.f.a(this.f242772d, ((nf) fVar).f242772d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new nf();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242773e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            mf mfVar = this.f242772d;
            if (mfVar != null && zArr[1]) {
                aVar.i(1, mfVar.computeSize());
                this.f242772d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            mf mfVar2 = this.f242772d;
            if (mfVar2 == null || !zArr[1]) {
                return 0;
            }
            return 0 + gl5.a.i(1, mfVar2.computeSize());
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
            mf mfVar3 = new mf();
            if (bArr != null && bArr.length > 0) {
                mfVar3.parseFrom(bArr);
            }
            this.f242772d = mfVar3;
        }
        zArr[1] = true;
        return 0;
    }
}
