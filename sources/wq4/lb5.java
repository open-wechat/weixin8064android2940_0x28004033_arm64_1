package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class lb5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f403931d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f403932e;

    /* renamed from: f, reason: collision with root package name */
    public int f403933f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lb5)) {
            return false;
        }
        lb5 lb5Var = (lb5) fVar;
        return oy0.f.a(this.BaseRequest, lb5Var.BaseRequest) && oy0.f.a(this.f403931d, lb5Var.f403931d) && oy0.f.a(this.f403932e, lb5Var.f403932e) && oy0.f.a(Integer.valueOf(this.f403933f), Integer.valueOf(lb5Var.f403933f));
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
            nh5 nh5Var = this.f403931d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f403931d.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f403932e;
            if (nh5Var2 != null) {
                aVar.i(3, nh5Var2.computeSize());
                this.f403932e.writeFields(aVar);
            }
            aVar.e(4, this.f403933f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            nh5 nh5Var3 = this.f403931d;
            if (nh5Var3 != null) {
                i17 += gl5.a.i(2, nh5Var3.computeSize());
            }
            nh5 nh5Var4 = this.f403932e;
            if (nh5Var4 != null) {
                i17 += gl5.a.i(3, nh5Var4.computeSize());
            }
            return i17 + gl5.a.e(4, this.f403933f);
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
        lb5 lb5Var = (lb5) objArr[1];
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
                lb5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                nh5 nh5Var5 = new nh5();
                if (bArr2 != null && bArr2.length > 0) {
                    nh5Var5.b(bArr2);
                }
                lb5Var.f403931d = nh5Var5;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            lb5Var.f403933f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            nh5 nh5Var6 = new nh5();
            if (bArr3 != null && bArr3.length > 0) {
                nh5Var6.b(bArr3);
            }
            lb5Var.f403932e = nh5Var6;
        }
        return 0;
    }
}
