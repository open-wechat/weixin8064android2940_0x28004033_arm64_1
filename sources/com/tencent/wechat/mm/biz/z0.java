package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes12.dex */
public class z0 extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public static final z0 f203671e = new z0();

    /* renamed from: d, reason: collision with root package name */
    public i2 f203672d = i2.f203245g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof z0) && oy0.f.a(this.f203672d, ((z0) fVar).f203672d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            i2 i2Var = this.f203672d;
            if (i2Var != null) {
                aVar.i(1, i2Var.computeSize());
                this.f203672d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            i2 i2Var2 = this.f203672d;
            if (i2Var2 != null) {
                return 0 + gl5.a.i(1, i2Var2.computeSize());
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
            i2 i2Var3 = new i2();
            if (bArr != null && bArr.length > 0) {
                i2Var3.parseFrom(bArr);
            }
            this.f203672d = i2Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (z0) super.parseFrom(bArr);
    }
}
