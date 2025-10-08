package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class b3 extends com.tencent.mm.protobuf.f {

    /* renamed from: g, reason: collision with root package name */
    public static final b3 f203077g = new b3();

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.wechat.iam.biz.f f203078d = new com.tencent.wechat.iam.biz.f();

    /* renamed from: e, reason: collision with root package name */
    public int f203079e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f203080f = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b3)) {
            return false;
        }
        b3 b3Var = (b3) fVar;
        return oy0.f.a(this.f203078d, b3Var.f203078d) && oy0.f.a(Integer.valueOf(this.f203079e), Integer.valueOf(b3Var.f203079e)) && oy0.f.a(Integer.valueOf(this.f203080f), Integer.valueOf(b3Var.f203080f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.wechat.iam.biz.f fVar = this.f203078d;
            if (fVar != null) {
                aVar.i(1, fVar.computeSize());
                this.f203078d.writeFields(aVar);
            }
            aVar.e(2, this.f203079e);
            aVar.e(3, this.f203080f);
            return 0;
        }
        if (i16 == 1) {
            com.tencent.wechat.iam.biz.f fVar2 = this.f203078d;
            return (fVar2 != null ? 0 + gl5.a.i(1, fVar2.computeSize()) : 0) + gl5.a.e(2, this.f203079e) + gl5.a.e(3, this.f203080f);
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
            if (iIntValue == 2) {
                this.f203079e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            this.f203080f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            com.tencent.wechat.iam.biz.f fVar3 = new com.tencent.wechat.iam.biz.f();
            if (bArr != null && bArr.length > 0) {
                fVar3.parseFrom(bArr);
            }
            this.f203078d = fVar3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (b3) super.parseFrom(bArr);
    }
}
