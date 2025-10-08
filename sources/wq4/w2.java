package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class w2 extends df5 {

    /* renamed from: d */
    public String f413081d;

    /* renamed from: e */
    public String f413082e;

    /* renamed from: f */
    public LinkedList f413083f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w2)) {
            return false;
        }
        w2 w2Var = (w2) fVar;
        return oy0.f.a(this.BaseRequest, w2Var.BaseRequest) && oy0.f.a(this.f413081d, w2Var.f413081d) && oy0.f.a(this.f413082e, w2Var.f413082e) && oy0.f.a(this.f413083f, w2Var.f413083f);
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
            String str = this.f413081d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f413082e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.g(4, 8, this.f413083f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f413081d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f413082e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            return i17 + gl5.a.g(4, 8, this.f413083f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f413083f.clear();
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
        w2 w2Var = (w2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                w2Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            w2Var.f413081d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            w2Var.f413082e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            v2 v2Var = new v2();
            if (bArr3 != null && bArr3.length > 0) {
                v2Var.parseFrom(bArr3);
            }
            w2Var.f413083f.add(v2Var);
        }
        return 0;
    }
}
