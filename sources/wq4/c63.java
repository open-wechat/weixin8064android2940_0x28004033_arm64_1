package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class c63 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f396192d;

    /* renamed from: e, reason: collision with root package name */
    public int f396193e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f396194f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c63)) {
            return false;
        }
        c63 c63Var = (c63) fVar;
        return oy0.f.a(this.BaseRequest, c63Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f396192d), Integer.valueOf(c63Var.f396192d)) && oy0.f.a(Integer.valueOf(this.f396193e), Integer.valueOf(c63Var.f396193e)) && oy0.f.a(this.f396194f, c63Var.f396194f);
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
            aVar.e(2, this.f396192d);
            aVar.e(3, this.f396193e);
            aVar.g(4, 8, this.f396194f);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f396192d) + gl5.a.e(3, this.f396193e) + gl5.a.g(4, 8, this.f396194f);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f396194f.clear();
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
        c63 c63Var = (c63) objArr[1];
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
                c63Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            c63Var.f396192d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            c63Var.f396193e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            li0 li0Var = new li0();
            if (bArr3 != null && bArr3.length > 0) {
                li0Var.parseFrom(bArr3);
            }
            c63Var.f396194f.add(li0Var);
        }
        return 0;
    }
}
