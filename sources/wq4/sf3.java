package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class sf3 extends df5 {

    /* renamed from: d */
    public int f409849d;

    /* renamed from: e */
    public LinkedList f409850e = new LinkedList();

    /* renamed from: f */
    public String f409851f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sf3)) {
            return false;
        }
        sf3 sf3Var = (sf3) fVar;
        return oy0.f.a(this.BaseRequest, sf3Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f409849d), Integer.valueOf(sf3Var.f409849d)) && oy0.f.a(this.f409850e, sf3Var.f409850e) && oy0.f.a(this.f409851f, sf3Var.f409851f);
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
            aVar.e(2, this.f409849d);
            aVar.g(3, 8, this.f409850e);
            String str = this.f409851f;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f409849d) + gl5.a.g(3, 8, this.f409850e);
            String str2 = this.f409851f;
            return str2 != null ? i17 + gl5.a.j(4, str2) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f409850e.clear();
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
        sf3 sf3Var = (sf3) objArr[1];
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
                sf3Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            sf3Var.f409849d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            sf3Var.f409851f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            rc6 rc6Var = new rc6();
            if (bArr3 != null && bArr3.length > 0) {
                rc6Var.parseFrom(bArr3);
            }
            sf3Var.f409850e.add(rc6Var);
        }
        return 0;
    }
}
