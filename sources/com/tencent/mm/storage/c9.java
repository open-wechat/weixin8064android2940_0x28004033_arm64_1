package com.tencent.mm.storage;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class c9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f183303d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public long f183304e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c9)) {
            return false;
        }
        c9 c9Var = (c9) fVar;
        return oy0.f.a(this.f183303d, c9Var.f183303d) && oy0.f.a(Long.valueOf(this.f183304e), Long.valueOf(c9Var.f183304e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f183303d);
            aVar.h(2, this.f183304e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.f183303d) + 0 + gl5.a.h(2, this.f183304e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f183303d.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        c9 c9Var = (c9) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            c9Var.f183304e = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            b9 b9Var = new b9();
            if (bArr2 != null && bArr2.length > 0) {
                b9Var.parseFrom(bArr2);
            }
            c9Var.f183303d.add(b9Var);
        }
        return 0;
    }
}
