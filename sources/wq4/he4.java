package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class he4 extends df5 {

    /* renamed from: d */
    public int f400748d;

    /* renamed from: e */
    public LinkedList f400749e = new LinkedList();

    public com.tencent.mm.modelbase.i b() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 638;
        lVar.f66576c = "/cgi-bin/micromsg-bin/modifycontactlabellist";
        lVar.f66574a = this;
        lVar.f66575b = new ie4();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        return iVar;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof he4)) {
            return false;
        }
        he4 he4Var = (he4) fVar;
        return oy0.f.a(this.BaseRequest, he4Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f400748d), Integer.valueOf(he4Var.f400748d)) && oy0.f.a(this.f400749e, he4Var.f400749e);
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
            aVar.e(2, this.f400748d);
            aVar.g(3, 8, this.f400749e);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f400748d) + gl5.a.g(3, 8, this.f400749e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f400749e.clear();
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
        he4 he4Var = (he4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                he4Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            he4Var.f400748d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            fj6 fj6Var = new fj6();
            if (bArr3 != null && bArr3.length > 0) {
                fj6Var.parseFrom(bArr3);
            }
            he4Var.f400749e.add(fj6Var);
        }
        return 0;
    }
}
