package com.tencent.mm.plugin.luckymoney.model;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes2.dex */
public class f0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f136603d;

    /* renamed from: e, reason: collision with root package name */
    public int f136604e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) fVar;
        return oy0.f.a(this.BaseRequest, f0Var.BaseRequest) && oy0.f.a(this.f136603d, f0Var.f136603d) && oy0.f.a(Integer.valueOf(this.f136604e), Integer.valueOf(f0Var.f136604e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f136603d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f136604e);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f136603d;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            return i17 + gl5.a.e(3, this.f136604e);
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
        f0 f0Var = (f0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                f0Var.f136603d = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            f0Var.f136604e = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            jd jdVar3 = new jd();
            if (bArr != null && bArr.length > 0) {
                jdVar3.parseFrom(bArr);
            }
            f0Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
