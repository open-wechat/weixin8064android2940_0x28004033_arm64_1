package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class fv extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f399411d;

    /* renamed from: e, reason: collision with root package name */
    public String f399412e;

    /* renamed from: f, reason: collision with root package name */
    public String f399413f;

    /* renamed from: g, reason: collision with root package name */
    public et5 f399414g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fv)) {
            return false;
        }
        fv fvVar = (fv) fVar;
        return oy0.f.a(this.BaseResponse, fvVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f399411d), Integer.valueOf(fvVar.f399411d)) && oy0.f.a(this.f399412e, fvVar.f399412e) && oy0.f.a(this.f399413f, fvVar.f399413f) && oy0.f.a(this.f399414g, fvVar.f399414g);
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
            aVar.e(2, this.f399411d);
            String str = this.f399412e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f399413f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            et5 et5Var = this.f399414g;
            if (et5Var != null) {
                aVar.i(5, et5Var.computeSize());
                this.f399414g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f399411d);
            String str3 = this.f399412e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f399413f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            et5 et5Var2 = this.f399414g;
            return et5Var2 != null ? i17 + gl5.a.i(5, et5Var2.computeSize()) : i17;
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
        fv fvVar = (fv) objArr[1];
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
                fvVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            fvVar.f399411d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            fvVar.f399412e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            fvVar.f399413f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            et5 et5Var3 = new et5();
            if (bArr2 != null && bArr2.length > 0) {
                et5Var3.parseFrom(bArr2);
            }
            fvVar.f399414g = et5Var3;
        }
        return 0;
    }
}
