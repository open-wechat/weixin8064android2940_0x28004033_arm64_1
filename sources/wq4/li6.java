package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class li6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f404089d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f404090e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof li6)) {
            return false;
        }
        li6 li6Var = (li6) fVar;
        return oy0.f.a(this.BaseRequest, li6Var.BaseRequest) && oy0.f.a(this.f404089d, li6Var.f404089d) && oy0.f.a(this.f404090e, li6Var.f404090e);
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
            String str = this.f404089d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, this.f404090e);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f404089d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.g(3, 1, this.f404090e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f404090e.clear();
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
        li6 li6Var = (li6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                li6Var.f404089d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            li6Var.f404090e.add(aVar3.k(iIntValue));
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i18);
            jd jdVar3 = new jd();
            if (bArr2 != null && bArr2.length > 0) {
                jdVar3.parseFrom(bArr2);
            }
            li6Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
