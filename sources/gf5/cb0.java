package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class cb0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public jx f238915d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f238916e = new boolean[2];

    static {
        new cb0();
    }

    public jx b() {
        return this.f238916e[1] ? this.f238915d : new jx();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public cb0 parseFrom(byte[] bArr) {
        return (cb0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof cb0) && oy0.f.a(this.f238915d, ((cb0) fVar).f238915d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cb0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238916e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jx jxVar = this.f238915d;
            if (jxVar != null && zArr[1]) {
                aVar.i(1, jxVar.computeSize());
                this.f238915d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jx jxVar2 = this.f238915d;
            if (jxVar2 == null || !zArr[1]) {
                return 0;
            }
            return 0 + gl5.a.i(1, jxVar2.computeSize());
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
            jx jxVar3 = new jx();
            if (bArr != null && bArr.length > 0) {
                jxVar3.parseFrom(bArr);
            }
            this.f238915d = jxVar3;
        }
        zArr[1] = true;
        return 0;
    }
}
