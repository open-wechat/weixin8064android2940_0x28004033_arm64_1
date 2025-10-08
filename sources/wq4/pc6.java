package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class pc6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f407287d;

    /* renamed from: e, reason: collision with root package name */
    public String f407288e;

    /* renamed from: f, reason: collision with root package name */
    public String f407289f;

    public com.tencent.mm.modelbase.i b() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4956;
        lVar.f66576c = "/cgi-bin/micromsg-bin/translatemsgbadcase";
        lVar.f66574a = this;
        lVar.f66575b = new qc6();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        return iVar;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pc6)) {
            return false;
        }
        pc6 pc6Var = (pc6) fVar;
        return oy0.f.a(this.BaseRequest, pc6Var.BaseRequest) && oy0.f.a(this.f407287d, pc6Var.f407287d) && oy0.f.a(this.f407288e, pc6Var.f407288e) && oy0.f.a(this.f407289f, pc6Var.f407289f);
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
            String str = this.f407287d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f407288e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f407289f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f407287d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f407288e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f407289f;
            return str6 != null ? i17 + gl5.a.j(4, str6) : i17;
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
        pc6 pc6Var = (pc6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                pc6Var.f407287d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                pc6Var.f407288e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            pc6Var.f407289f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            jd jdVar3 = new jd();
            if (bArr != null && bArr.length > 0) {
                jdVar3.parseFrom(bArr);
            }
            pc6Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
