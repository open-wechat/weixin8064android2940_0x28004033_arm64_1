package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class y73 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public ko3 f414976d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f414977e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y73)) {
            return false;
        }
        y73 y73Var = (y73) fVar;
        return oy0.f.a(this.BaseRequest, y73Var.BaseRequest) && oy0.f.a(this.f414976d, y73Var.f414976d) && oy0.f.a(this.f414977e, y73Var.f414977e);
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
            ko3 ko3Var = this.f414976d;
            if (ko3Var != null) {
                aVar.i(2, ko3Var.computeSize());
                this.f414976d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f414977e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            ko3 ko3Var2 = this.f414976d;
            if (ko3Var2 != null) {
                i17 += gl5.a.i(2, ko3Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f414977e;
            return gVar2 != null ? i17 + gl5.a.b(3, gVar2) : i17;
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
        y73 y73Var = (y73) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                y73Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            y73Var.f414977e = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            ko3 ko3Var3 = new ko3();
            if (bArr2 != null && bArr2.length > 0) {
                ko3Var3.parseFrom(bArr2);
            }
            y73Var.f414976d = ko3Var3;
        }
        return 0;
    }
}
