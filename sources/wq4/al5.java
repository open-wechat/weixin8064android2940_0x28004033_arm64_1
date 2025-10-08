package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class al5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f394882d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f394883e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f394884f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof al5)) {
            return false;
        }
        al5 al5Var = (al5) fVar;
        return oy0.f.a(this.BaseRequest, al5Var.BaseRequest) && oy0.f.a(this.f394882d, al5Var.f394882d) && oy0.f.a(this.f394883e, al5Var.f394883e) && oy0.f.a(Boolean.valueOf(this.f394884f), Boolean.valueOf(al5Var.f394884f));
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
            String str = this.f394882d;
            if (str != null) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f394883e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.a(4, this.f394884f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f394882d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f394883e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            return i17 + gl5.a.a(4, this.f394884f);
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
        al5 al5Var = (al5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                al5Var.f394882d = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                al5Var.f394883e = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            al5Var.f394884f = aVar3.c(iIntValue);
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
            al5Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
