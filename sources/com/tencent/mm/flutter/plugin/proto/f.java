package com.tencent.mm.flutter.plugin.proto;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public p0 f63978d;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof f) && oy0.f.a(this.f63978d, ((f) fVar).f63978d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            p0 p0Var = this.f63978d;
            if (p0Var != null) {
                aVar.i(1, p0Var.computeSize());
                this.f63978d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            p0 p0Var2 = this.f63978d;
            if (p0Var2 != null) {
                return 0 + gl5.a.i(1, p0Var2.computeSize());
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
        f fVar = (f) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            p0 p0Var3 = new p0();
            if (bArr != null && bArr.length > 0) {
                p0Var3.parseFrom(bArr);
            }
            fVar.f63978d = p0Var3;
        }
        return 0;
    }
}
