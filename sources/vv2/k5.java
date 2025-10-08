package vv2;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class k5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f386563d;

    /* renamed from: e, reason: collision with root package name */
    public String f386564e;

    /* renamed from: f, reason: collision with root package name */
    public String f386565f;

    /* renamed from: g, reason: collision with root package name */
    public s f386566g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k5)) {
            return false;
        }
        k5 k5Var = (k5) fVar;
        return oy0.f.a(this.BaseResponse, k5Var.BaseResponse) && oy0.f.a(Boolean.valueOf(this.f386563d), Boolean.valueOf(k5Var.f386563d)) && oy0.f.a(this.f386564e, k5Var.f386564e) && oy0.f.a(this.f386565f, k5Var.f386565f) && oy0.f.a(this.f386566g, k5Var.f386566g);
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
            aVar.a(2, this.f386563d);
            String str = this.f386564e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f386565f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            s sVar = this.f386566g;
            if (sVar != null) {
                aVar.i(5, sVar.computeSize());
                this.f386566g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.a(2, this.f386563d);
            String str3 = this.f386564e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f386565f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            s sVar2 = this.f386566g;
            return sVar2 != null ? i17 + gl5.a.i(5, sVar2.computeSize()) : i17;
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
        k5 k5Var = (k5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                k5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            k5Var.f386563d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            k5Var.f386564e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            k5Var.f386565f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            s sVar3 = new s();
            if (bArr2 != null && bArr2.length > 0) {
                sVar3.parseFrom(bArr2);
            }
            k5Var.f386566g = sVar3;
        }
        return 0;
    }
}
