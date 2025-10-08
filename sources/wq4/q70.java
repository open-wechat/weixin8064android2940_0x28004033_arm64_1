package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class q70 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public nk5 f408079d;

    /* renamed from: e, reason: collision with root package name */
    public String f408080e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q70)) {
            return false;
        }
        q70 q70Var = (q70) fVar;
        return oy0.f.a(this.f408079d, q70Var.f408079d) && oy0.f.a(this.f408080e, q70Var.f408080e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            nk5 nk5Var = this.f408079d;
            if (nk5Var != null) {
                aVar.i(1, nk5Var.computeSize());
                this.f408079d.writeFields(aVar);
            }
            String str = this.f408080e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            nk5 nk5Var2 = this.f408079d;
            int i17 = nk5Var2 != null ? 0 + gl5.a.i(1, nk5Var2.computeSize()) : 0;
            String str2 = this.f408080e;
            return str2 != null ? i17 + gl5.a.j(2, str2) : i17;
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
        q70 q70Var = (q70) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            q70Var.f408080e = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            nk5 nk5Var3 = new nk5();
            if (bArr != null && bArr.length > 0) {
                nk5Var3.parseFrom(bArr);
            }
            q70Var.f408079d = nk5Var3;
        }
        return 0;
    }
}
