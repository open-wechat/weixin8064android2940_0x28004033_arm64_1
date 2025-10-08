package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f2 extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public static final f2 f203157e = new f2();

    /* renamed from: d, reason: collision with root package name */
    public u1 f203158d = u1.f203529e;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f2 parseFrom(byte[] bArr) {
        return (f2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof f2) && oy0.f.a(this.f203158d, ((f2) fVar).f203158d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            u1 u1Var = this.f203158d;
            if (u1Var != null) {
                aVar.i(1, u1Var.computeSize());
                this.f203158d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            u1 u1Var2 = this.f203158d;
            if (u1Var2 != null) {
                return 0 + gl5.a.i(1, u1Var2.computeSize());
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
            u1 u1Var3 = new u1();
            if (bArr != null && bArr.length > 0) {
                u1Var3.parseFrom(bArr);
            }
            this.f203158d = u1Var3;
        }
        return 0;
    }
}
