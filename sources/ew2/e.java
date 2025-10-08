package ew2;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class e extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public a f224373d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f224374e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(this.BaseResponse, eVar.BaseResponse) && oy0.f.a(this.f224373d, eVar.f224373d) && oy0.f.a(Boolean.valueOf(this.f224374e), Boolean.valueOf(eVar.f224374e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            a aVar2 = this.f224373d;
            if (aVar2 != null) {
                aVar.i(2, aVar2.computeSize());
                this.f224373d.writeFields(aVar);
            }
            aVar.a(3, this.f224374e);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            a aVar3 = this.f224373d;
            if (aVar3 != null) {
                i17 += gl5.a.i(2, aVar3.computeSize());
            }
            return i17 + gl5.a.a(3, this.f224374e);
        }
        if (i16 == 2) {
            hl5.a aVar4 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4)) {
                if (!super.populateBuilderWithField(aVar4, this, nextFieldNumber)) {
                    aVar4.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar5 = (hl5.a) objArr[0];
        e eVar = (e) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar5.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                eVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            eVar.f224374e = aVar5.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar5.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            a aVar6 = new a();
            if (bArr2 != null && bArr2.length > 0) {
                aVar6.parseFrom(bArr2);
            }
            eVar.f224373d = aVar6;
        }
        return 0;
    }
}
