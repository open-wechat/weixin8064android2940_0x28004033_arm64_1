package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class r2 extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public static final r2 f203466e = new r2();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f203467d = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r2 parseFrom(byte[] bArr) {
        return (r2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof r2) && oy0.f.a(this.f203467d, ((r2) fVar).f203467d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new r2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203467d;
        if (i16 == 0) {
            ((ll5.a) objArr[0]).g(1, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, linkedList) + 0;
        }
        if (i16 == 2) {
            linkedList.clear();
            hl5.a aVar = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar)) {
                if (!super.populateBuilderWithField(aVar, this, nextFieldNumber)) {
                    aVar.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar2 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar2.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            s2 s2Var = new s2();
            if (bArr != null && bArr.length > 0) {
                s2Var.parseFrom(bArr);
            }
            linkedList.add(s2Var);
        }
        return 0;
    }
}
