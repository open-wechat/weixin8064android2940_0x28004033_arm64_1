package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class cn extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f396578d;

    /* renamed from: e, reason: collision with root package name */
    public String f396579e;

    /* renamed from: f, reason: collision with root package name */
    public an f396580f;

    /* renamed from: g, reason: collision with root package name */
    public kj0 f396581g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cn)) {
            return false;
        }
        cn cnVar = (cn) fVar;
        return oy0.f.a(this.BaseResponse, cnVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f396578d), Integer.valueOf(cnVar.f396578d)) && oy0.f.a(this.f396579e, cnVar.f396579e) && oy0.f.a(this.f396580f, cnVar.f396580f) && oy0.f.a(this.f396581g, cnVar.f396581g);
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
            aVar.e(2, this.f396578d);
            String str = this.f396579e;
            if (str != null) {
                aVar.j(3, str);
            }
            an anVar = this.f396580f;
            if (anVar != null) {
                aVar.i(4, anVar.computeSize());
                this.f396580f.writeFields(aVar);
            }
            kj0 kj0Var = this.f396581g;
            if (kj0Var != null) {
                aVar.i(5, kj0Var.computeSize());
                this.f396581g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f396578d);
            String str2 = this.f396579e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            an anVar2 = this.f396580f;
            if (anVar2 != null) {
                i17 += gl5.a.i(4, anVar2.computeSize());
            }
            kj0 kj0Var2 = this.f396581g;
            return kj0Var2 != null ? i17 + gl5.a.i(5, kj0Var2.computeSize()) : i17;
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
        cn cnVar = (cn) objArr[1];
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
                cnVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            cnVar.f396578d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            cnVar.f396579e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                an anVar3 = new an();
                if (bArr2 != null && bArr2.length > 0) {
                    anVar3.parseFrom(bArr2);
                }
                cnVar.f396580f = anVar3;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            kj0 kj0Var3 = new kj0();
            if (bArr3 != null && bArr3.length > 0) {
                kj0Var3.parseFrom(bArr3);
            }
            cnVar.f396581g = kj0Var3;
        }
        return 0;
    }
}
