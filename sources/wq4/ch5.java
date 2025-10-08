package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ch5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f396416d;

    /* renamed from: e, reason: collision with root package name */
    public zg5 f396417e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ch5)) {
            return false;
        }
        ch5 ch5Var = (ch5) fVar;
        return oy0.f.a(this.BaseRequest, ch5Var.BaseRequest) && oy0.f.a(this.f396416d, ch5Var.f396416d) && oy0.f.a(this.f396417e, ch5Var.f396417e);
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
            String str = this.f396416d;
            if (str != null) {
                aVar.j(2, str);
            }
            zg5 zg5Var = this.f396417e;
            if (zg5Var != null) {
                aVar.i(3, zg5Var.computeSize());
                this.f396417e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f396416d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            zg5 zg5Var2 = this.f396417e;
            return zg5Var2 != null ? i17 + gl5.a.i(3, zg5Var2.computeSize()) : i17;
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
        ch5 ch5Var = (ch5) objArr[1];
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
                ch5Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ch5Var.f396416d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            zg5 zg5Var3 = new zg5();
            if (bArr2 != null && bArr2.length > 0) {
                zg5Var3.parseFrom(bArr2);
            }
            ch5Var.f396417e = zg5Var3;
        }
        return 0;
    }
}
