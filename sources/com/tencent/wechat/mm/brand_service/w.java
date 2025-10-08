package com.tencent.wechat.mm.brand_service;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class w extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public v f204076d;

    static {
        new w();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof w) && oy0.f.a(this.f204076d, ((w) fVar).f204076d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new w();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            v vVar = this.f204076d;
            if (vVar != null) {
                aVar.i(1, vVar.computeSize());
                this.f204076d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            v vVar2 = this.f204076d;
            if (vVar2 != null) {
                return 0 + gl5.a.i(1, vVar2.computeSize());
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            v vVar3 = new v();
            if (bArr != null && bArr.length > 0) {
                vVar3.parseFrom(bArr);
            }
            this.f204076d = vVar3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (w) super.parseFrom(bArr);
    }
}
