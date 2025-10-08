package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ln6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f404279d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f404280e;

    /* renamed from: f, reason: collision with root package name */
    public nn6 f404281f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ln6)) {
            return false;
        }
        ln6 ln6Var = (ln6) fVar;
        return oy0.f.a(this.BaseRequest, ln6Var.BaseRequest) && oy0.f.a(this.f404279d, ln6Var.f404279d) && oy0.f.a(this.f404280e, ln6Var.f404280e) && oy0.f.a(this.f404281f, ln6Var.f404281f);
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
            String str = this.f404279d;
            if (str != null) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f404280e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            nn6 nn6Var = this.f404281f;
            if (nn6Var != null) {
                aVar.i(4, nn6Var.computeSize());
                this.f404281f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f404279d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f404280e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            nn6 nn6Var2 = this.f404281f;
            return nn6Var2 != null ? i17 + gl5.a.i(4, nn6Var2.computeSize()) : i17;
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
        ln6 ln6Var = (ln6) objArr[1];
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
                ln6Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ln6Var.f404279d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ln6Var.f404280e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            nn6 nn6Var3 = new nn6();
            if (bArr2 != null && bArr2.length > 0) {
                nn6Var3.parseFrom(bArr2);
            }
            ln6Var.f404281f = nn6Var3;
        }
        return 0;
    }
}
