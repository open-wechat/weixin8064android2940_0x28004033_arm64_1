package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class zi3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f416037d;

    /* renamed from: e, reason: collision with root package name */
    public String f416038e;

    /* renamed from: f, reason: collision with root package name */
    public e17 f416039f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zi3)) {
            return false;
        }
        zi3 zi3Var = (zi3) fVar;
        return oy0.f.a(this.BaseRequest, zi3Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f416037d), Integer.valueOf(zi3Var.f416037d)) && oy0.f.a(this.f416038e, zi3Var.f416038e) && oy0.f.a(this.f416039f, zi3Var.f416039f);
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
            aVar.e(2, this.f416037d);
            String str = this.f416038e;
            if (str != null) {
                aVar.j(3, str);
            }
            e17 e17Var = this.f416039f;
            if (e17Var != null) {
                aVar.i(4, e17Var.computeSize());
                this.f416039f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f416037d);
            String str2 = this.f416038e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            e17 e17Var2 = this.f416039f;
            return e17Var2 != null ? i17 + gl5.a.i(4, e17Var2.computeSize()) : i17;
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
        zi3 zi3Var = (zi3) objArr[1];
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
                zi3Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            zi3Var.f416037d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            zi3Var.f416038e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            e17 e17Var3 = new e17();
            if (bArr2 != null && bArr2.length > 0) {
                e17Var3.parseFrom(bArr2);
            }
            zi3Var.f416039f = e17Var3;
        }
        return 0;
    }
}
