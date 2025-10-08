package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class q9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public xd f243631d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f243632e = new boolean[2];

    static {
        new q9();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q9 parseFrom(byte[] bArr) {
        return (q9) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof q9) && oy0.f.a(this.f243631d, ((q9) fVar).f243631d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q9();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243632e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            xd xdVar = this.f243631d;
            if (xdVar != null && zArr[1]) {
                aVar.i(1, xdVar.computeSize());
                this.f243631d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            xd xdVar2 = this.f243631d;
            if (xdVar2 == null || !zArr[1]) {
                return 0;
            }
            return 0 + gl5.a.i(1, xdVar2.computeSize());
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
            xd xdVar3 = new xd();
            if (bArr != null && bArr.length > 0) {
                xdVar3.parseFrom(bArr);
            }
            this.f243631d = xdVar3;
        }
        zArr[1] = true;
        return 0;
    }
}
