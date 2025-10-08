package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class j74 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f402150d;

    /* renamed from: e, reason: collision with root package name */
    public String f402151e;

    /* renamed from: f, reason: collision with root package name */
    public String f402152f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j74)) {
            return false;
        }
        j74 j74Var = (j74) fVar;
        return oy0.f.a(this.BaseRequest, j74Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f402150d), Integer.valueOf(j74Var.f402150d)) && oy0.f.a(this.f402151e, j74Var.f402151e) && oy0.f.a(this.f402152f, j74Var.f402152f);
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
            aVar.e(2, this.f402150d);
            String str = this.f402151e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f402152f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f402150d);
            String str3 = this.f402151e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f402152f;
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
        j74 j74Var = (j74) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                j74Var.f402150d = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                j74Var.f402151e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            j74Var.f402152f = aVar3.k(iIntValue);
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
            j74Var.BaseRequest = jdVar3;
        }
        return 0;
    }
}
