package com.tencent.wechat.aff.affroam;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class n extends com.tencent.mm.protobuf.f {

    /* renamed from: f, reason: collision with root package name */
    public static final n f202505f = new n();

    /* renamed from: d, reason: collision with root package name */
    public long f202506d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f202507e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n)) {
            return false;
        }
        n nVar = (n) fVar;
        return oy0.f.a(Long.valueOf(this.f202506d), Long.valueOf(nVar.f202506d)) && oy0.f.a(this.f202507e, nVar.f202507e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f202507e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f202506d);
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f202506d) + 0 + gl5.a.g(2, 8, linkedList);
        }
        if (i16 == 2) {
            linkedList.clear();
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
            this.f202506d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            f0 f0Var = new f0();
            if (bArr != null && bArr.length > 0) {
                f0Var.parseFrom(bArr);
            }
            linkedList.add(f0Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (n) super.parseFrom(bArr);
    }
}
