package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class ox2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406867d;

    /* renamed from: e, reason: collision with root package name */
    public jy2 f406868e;

    /* renamed from: f, reason: collision with root package name */
    public ky2 f406869f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ox2)) {
            return false;
        }
        ox2 ox2Var = (ox2) fVar;
        return oy0.f.a(Integer.valueOf(this.f406867d), Integer.valueOf(ox2Var.f406867d)) && oy0.f.a(this.f406868e, ox2Var.f406868e) && oy0.f.a(this.f406869f, ox2Var.f406869f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406867d);
            jy2 jy2Var = this.f406868e;
            if (jy2Var != null) {
                aVar.i(2, jy2Var.computeSize());
                this.f406868e.writeFields(aVar);
            }
            ky2 ky2Var = this.f406869f;
            if (ky2Var != null) {
                aVar.i(4, ky2Var.computeSize());
                this.f406869f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f406867d) + 0;
            jy2 jy2Var2 = this.f406868e;
            if (jy2Var2 != null) {
                iE += gl5.a.i(2, jy2Var2.computeSize());
            }
            ky2 ky2Var2 = this.f406869f;
            return ky2Var2 != null ? iE + gl5.a.i(4, ky2Var2.computeSize()) : iE;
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
        ox2 ox2Var = (ox2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ox2Var.f406867d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                jy2 jy2Var3 = new jy2();
                if (bArr != null && bArr.length > 0) {
                    jy2Var3.parseFrom(bArr);
                }
                ox2Var.f406868e = jy2Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            ky2 ky2Var3 = new ky2();
            if (bArr2 != null && bArr2.length > 0) {
                ky2Var3.parseFrom(bArr2);
            }
            ox2Var.f406869f = ky2Var3;
        }
        return 0;
    }
}
