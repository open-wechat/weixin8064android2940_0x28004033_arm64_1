package com.tencent.wechat.mm.brand_service;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class i1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f203838d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f203839e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f203840f = new LinkedList();

    static {
        new i1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i1 parseFrom(byte[] bArr) {
        return (i1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) fVar;
        return oy0.f.a(Long.valueOf(this.f203838d), Long.valueOf(i1Var.f203838d)) && oy0.f.a(Long.valueOf(this.f203839e), Long.valueOf(i1Var.f203839e)) && oy0.f.a(this.f203840f, i1Var.f203840f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203840f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f203838d);
            aVar.h(2, this.f203839e);
            aVar.g(3, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f203838d) + 0 + gl5.a.h(2, this.f203839e) + gl5.a.g(3, 1, linkedList);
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
            this.f203838d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203839e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        linkedList.add(aVar3.k(iIntValue));
        return 0;
    }
}
