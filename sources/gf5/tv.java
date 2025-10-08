package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class tv extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f244788d;

    /* renamed from: e, reason: collision with root package name */
    public vf f244789e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f244790f = new boolean[3];

    static {
        new tv();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public tv parseFrom(byte[] bArr) {
        return (tv) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tv)) {
            return false;
        }
        tv tvVar = (tv) fVar;
        return oy0.f.a(Long.valueOf(this.f244788d), Long.valueOf(tvVar.f244788d)) && oy0.f.a(this.f244789e, tvVar.f244789e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new tv();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244790f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f244788d);
            }
            vf vfVar = this.f244789e;
            if (vfVar != null && zArr[2]) {
                aVar.i(2, vfVar.computeSize());
                this.f244789e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f244788d) : 0;
            vf vfVar2 = this.f244789e;
            return (vfVar2 == null || !zArr[2]) ? iH : iH + gl5.a.i(2, vfVar2.computeSize());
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
        if (iIntValue == 1) {
            this.f244788d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            vf vfVar3 = new vf();
            if (bArr != null && bArr.length > 0) {
                vfVar3.parseFrom(bArr);
            }
            this.f244789e = vfVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
