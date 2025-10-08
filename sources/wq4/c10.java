package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class c10 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public lz6 f396063d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f396064e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f396065f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c10)) {
            return false;
        }
        c10 c10Var = (c10) fVar;
        return oy0.f.a(this.BaseResponse, c10Var.BaseResponse) && oy0.f.a(this.f396063d, c10Var.f396063d) && oy0.f.a(this.f396064e, c10Var.f396064e) && oy0.f.a(this.f396065f, c10Var.f396065f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396065f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            lz6 lz6Var = this.f396063d;
            if (lz6Var != null) {
                aVar.i(2, lz6Var.computeSize());
                this.f396063d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f396064e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            lz6 lz6Var2 = this.f396063d;
            if (lz6Var2 != null) {
                i17 += gl5.a.i(2, lz6Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f396064e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            return i17 + gl5.a.g(4, 8, linkedList);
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
        c10 c10Var = (c10) objArr[1];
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
                c10Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                lz6 lz6Var3 = new lz6();
                if (bArr3 != null && bArr3.length > 0) {
                    lz6Var3.parseFrom(bArr3);
                }
                c10Var.f396063d = lz6Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            c10Var.f396064e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            g66 g66Var = new g66();
            if (bArr4 != null && bArr4.length > 0) {
                g66Var.parseFrom(bArr4);
            }
            c10Var.f396065f.add(g66Var);
        }
        return 0;
    }
}
