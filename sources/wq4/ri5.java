package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ri5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f409080d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f409081e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f409082f;

    /* renamed from: g, reason: collision with root package name */
    public String f409083g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ri5)) {
            return false;
        }
        ri5 ri5Var = (ri5) fVar;
        return oy0.f.a(this.BaseResponse, ri5Var.BaseResponse) && oy0.f.a(this.f409080d, ri5Var.f409080d) && oy0.f.a(Integer.valueOf(this.f409081e), Integer.valueOf(ri5Var.f409081e)) && oy0.f.a(Boolean.valueOf(this.f409082f), Boolean.valueOf(ri5Var.f409082f)) && oy0.f.a(this.f409083g, ri5Var.f409083g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409080d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f409081e);
            aVar.a(4, this.f409082f);
            String str = this.f409083g;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f409081e) + gl5.a.a(4, this.f409082f);
            String str2 = this.f409083g;
            return str2 != null ? i17 + gl5.a.j(5, str2) : i17;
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
        ri5 ri5Var = (ri5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                ri5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                ri5Var.f409081e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                ri5Var.f409082f = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            ri5Var.f409083g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            jh jhVar = new jh();
            if (bArr3 != null && bArr3.length > 0) {
                jhVar.parseFrom(bArr3);
            }
            ri5Var.f409080d.add(jhVar);
        }
        return 0;
    }
}
