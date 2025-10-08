package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class zi6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public bj6 f416045d;

    /* renamed from: e, reason: collision with root package name */
    public yi6 f416046e;

    /* renamed from: f, reason: collision with root package name */
    public aj6 f416047f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zi6)) {
            return false;
        }
        zi6 zi6Var = (zi6) fVar;
        return oy0.f.a(this.f416045d, zi6Var.f416045d) && oy0.f.a(this.f416046e, zi6Var.f416046e) && oy0.f.a(this.f416047f, zi6Var.f416047f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            bj6 bj6Var = this.f416045d;
            if (bj6Var != null) {
                aVar.i(1, bj6Var.computeSize());
                this.f416045d.writeFields(aVar);
            }
            yi6 yi6Var = this.f416046e;
            if (yi6Var != null) {
                aVar.i(2, yi6Var.computeSize());
                this.f416046e.writeFields(aVar);
            }
            aj6 aj6Var = this.f416047f;
            if (aj6Var != null) {
                aVar.i(3, aj6Var.computeSize());
                this.f416047f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            bj6 bj6Var2 = this.f416045d;
            int i17 = bj6Var2 != null ? 0 + gl5.a.i(1, bj6Var2.computeSize()) : 0;
            yi6 yi6Var2 = this.f416046e;
            if (yi6Var2 != null) {
                i17 += gl5.a.i(2, yi6Var2.computeSize());
            }
            aj6 aj6Var2 = this.f416047f;
            return aj6Var2 != null ? i17 + gl5.a.i(3, aj6Var2.computeSize()) : i17;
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
        zi6 zi6Var = (zi6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                bj6 bj6Var3 = new bj6();
                if (bArr != null && bArr.length > 0) {
                    bj6Var3.parseFrom(bArr);
                }
                zi6Var.f416045d = bj6Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                yi6 yi6Var3 = new yi6();
                if (bArr2 != null && bArr2.length > 0) {
                    yi6Var3.parseFrom(bArr2);
                }
                zi6Var.f416046e = yi6Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            aj6 aj6Var3 = new aj6();
            if (bArr3 != null && bArr3.length > 0) {
                aj6Var3.parseFrom(bArr3);
            }
            zi6Var.f416047f = aj6Var3;
        }
        return 0;
    }
}
