package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class x3 extends com.tencent.mm.protobuf.f {

    /* renamed from: g, reason: collision with root package name */
    public static final x3 f203642g = new x3();

    /* renamed from: d, reason: collision with root package name */
    public long f203643d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f203644e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f203645f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x3 parseFrom(byte[] bArr) {
        return (x3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x3)) {
            return false;
        }
        x3 x3Var = (x3) fVar;
        return oy0.f.a(Long.valueOf(this.f203643d), Long.valueOf(x3Var.f203643d)) && oy0.f.a(Long.valueOf(this.f203644e), Long.valueOf(x3Var.f203644e)) && oy0.f.a(this.f203645f, x3Var.f203645f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203645f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f203643d);
            aVar.h(2, this.f203644e);
            aVar.g(3, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f203643d) + 0 + gl5.a.h(2, this.f203644e) + gl5.a.g(3, 1, linkedList);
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
            this.f203643d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f203644e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        linkedList.add(aVar3.k(iIntValue));
        return 0;
    }
}
