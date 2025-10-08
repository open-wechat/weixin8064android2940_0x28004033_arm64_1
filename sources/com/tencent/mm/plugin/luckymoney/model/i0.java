package com.tencent.mm.plugin.luckymoney.model;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes2.dex */
public class i0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f136688d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f136689e;

    /* renamed from: f, reason: collision with root package name */
    public long f136690f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) fVar;
        return oy0.f.a(this.BaseResponse, i0Var.BaseResponse) && oy0.f.a(this.f136688d, i0Var.f136688d) && oy0.f.a(Integer.valueOf(this.f136689e), Integer.valueOf(i0Var.f136689e)) && oy0.f.a(Long.valueOf(this.f136690f), Long.valueOf(i0Var.f136690f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f136688d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f136689e);
            aVar.h(4, this.f136690f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f136689e) + gl5.a.h(4, this.f136690f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        i0 i0Var = (i0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                i0Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                i0Var.f136689e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            i0Var.f136690f = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            c6 c6Var = new c6();
            if (bArr3 != null && bArr3.length > 0) {
                c6Var.parseFrom(bArr3);
            }
            i0Var.f136688d.add(c6Var);
        }
        return 0;
    }
}
