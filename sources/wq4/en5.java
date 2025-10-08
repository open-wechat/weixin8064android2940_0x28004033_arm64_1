package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class en5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f398331d;

    /* renamed from: e, reason: collision with root package name */
    public int f398332e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f398333f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof en5)) {
            return false;
        }
        en5 en5Var = (en5) fVar;
        return oy0.f.a(this.BaseRequest, en5Var.BaseRequest) && oy0.f.a(this.f398331d, en5Var.f398331d) && oy0.f.a(Integer.valueOf(this.f398332e), Integer.valueOf(en5Var.f398332e)) && oy0.f.a(this.f398333f, en5Var.f398333f);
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
            String str = this.f398331d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f398332e);
            aVar.g(4, 8, this.f398333f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f398331d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.e(3, this.f398332e) + gl5.a.g(4, 8, this.f398333f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f398333f.clear();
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
        en5 en5Var = (en5) objArr[1];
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
                en5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            en5Var.f398331d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            en5Var.f398332e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            oh5 oh5Var = new oh5();
            if (bArr3 != null && bArr3.length > 0) {
                oh5Var.b(bArr3);
            }
            en5Var.f398333f.add(oh5Var);
        }
        return 0;
    }
}
