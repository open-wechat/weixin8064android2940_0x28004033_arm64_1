package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class j65 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public u85 f402122d;

    /* renamed from: e, reason: collision with root package name */
    public r85 f402123e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j65)) {
            return false;
        }
        j65 j65Var = (j65) fVar;
        return oy0.f.a(this.BaseRequest, j65Var.BaseRequest) && oy0.f.a(this.f402122d, j65Var.f402122d) && oy0.f.a(this.f402123e, j65Var.f402123e);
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
            u85 u85Var = this.f402122d;
            if (u85Var != null) {
                aVar.i(2, u85Var.computeSize());
                this.f402122d.writeFields(aVar);
            }
            r85 r85Var = this.f402123e;
            if (r85Var != null) {
                aVar.i(3, r85Var.computeSize());
                this.f402123e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            u85 u85Var2 = this.f402122d;
            if (u85Var2 != null) {
                i17 += gl5.a.i(2, u85Var2.computeSize());
            }
            r85 r85Var2 = this.f402123e;
            return r85Var2 != null ? i17 + gl5.a.i(3, r85Var2.computeSize()) : i17;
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
        j65 j65Var = (j65) objArr[1];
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
                j65Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                u85 u85Var3 = new u85();
                if (bArr2 != null && bArr2.length > 0) {
                    u85Var3.parseFrom(bArr2);
                }
                j65Var.f402122d = u85Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            r85 r85Var3 = new r85();
            if (bArr3 != null && bArr3.length > 0) {
                r85Var3.parseFrom(bArr3);
            }
            j65Var.f402123e = r85Var3;
        }
        return 0;
    }
}
