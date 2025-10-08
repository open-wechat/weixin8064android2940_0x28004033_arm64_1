package com.tencent.wechat.aff.iam_scan;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class o extends com.tencent.mm.protobuf.f {

    /* renamed from: f, reason: collision with root package name */
    public static final o f202895f = new o();

    /* renamed from: d, reason: collision with root package name */
    public boolean f202896d = false;

    /* renamed from: e, reason: collision with root package name */
    public e f202897e = new e();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o)) {
            return false;
        }
        o oVar = (o) fVar;
        return oy0.f.a(Boolean.valueOf(this.f202896d), Boolean.valueOf(oVar.f202896d)) && oy0.f.a(this.f202897e, oVar.f202897e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new o();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f202896d);
            e eVar = this.f202897e;
            if (eVar != null) {
                aVar.i(2, eVar.computeSize());
                this.f202897e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f202896d) + 0;
            e eVar2 = this.f202897e;
            return eVar2 != null ? iA + gl5.a.i(2, eVar2.computeSize()) : iA;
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
            this.f202896d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            e eVar3 = new e();
            if (bArr != null && bArr.length > 0) {
                eVar3.parseFrom(bArr);
            }
            this.f202897e = eVar3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (o) super.parseFrom(bArr);
    }
}
