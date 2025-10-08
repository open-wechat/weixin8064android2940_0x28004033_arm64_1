package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ve5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public g44 f412455d;

    /* renamed from: e, reason: collision with root package name */
    public String f412456e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ve5)) {
            return false;
        }
        ve5 ve5Var = (ve5) fVar;
        return oy0.f.a(this.BaseRequest, ve5Var.BaseRequest) && oy0.f.a(this.f412455d, ve5Var.f412455d) && oy0.f.a(this.f412456e, ve5Var.f412456e);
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
            g44 g44Var = this.f412455d;
            if (g44Var != null) {
                aVar.i(2, g44Var.computeSize());
                this.f412455d.writeFields(aVar);
            }
            String str = this.f412456e;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            g44 g44Var2 = this.f412455d;
            if (g44Var2 != null) {
                i17 += gl5.a.i(2, g44Var2.computeSize());
            }
            String str2 = this.f412456e;
            return str2 != null ? i17 + gl5.a.j(3, str2) : i17;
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
        ve5 ve5Var = (ve5) objArr[1];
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
                ve5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            ve5Var.f412456e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            g44 g44Var3 = new g44();
            if (bArr2 != null && bArr2.length > 0) {
                g44Var3.parseFrom(bArr2);
            }
            ve5Var.f412455d = g44Var3;
        }
        return 0;
    }
}
