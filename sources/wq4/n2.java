package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class n2 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f405320d;

    /* renamed from: e, reason: collision with root package name */
    public m2 f405321e;

    /* renamed from: f, reason: collision with root package name */
    public String f405322f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n2)) {
            return false;
        }
        n2 n2Var = (n2) fVar;
        return oy0.f.a(this.BaseRequest, n2Var.BaseRequest) && oy0.f.a(this.f405320d, n2Var.f405320d) && oy0.f.a(this.f405321e, n2Var.f405321e) && oy0.f.a(this.f405322f, n2Var.f405322f);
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
            String str = this.f405320d;
            if (str != null) {
                aVar.j(2, str);
            }
            m2 m2Var = this.f405321e;
            if (m2Var != null) {
                aVar.i(3, m2Var.computeSize());
                this.f405321e.writeFields(aVar);
            }
            String str2 = this.f405322f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f405320d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            m2 m2Var2 = this.f405321e;
            if (m2Var2 != null) {
                i17 += gl5.a.i(3, m2Var2.computeSize());
            }
            String str4 = this.f405322f;
            return str4 != null ? i17 + gl5.a.j(4, str4) : i17;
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
        n2 n2Var = (n2) objArr[1];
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
                n2Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            n2Var.f405320d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            n2Var.f405322f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            m2 m2Var3 = new m2();
            if (bArr2 != null && bArr2.length > 0) {
                m2Var3.parseFrom(bArr2);
            }
            n2Var.f405321e = m2Var3;
        }
        return 0;
    }
}
