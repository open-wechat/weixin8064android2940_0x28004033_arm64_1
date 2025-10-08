package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class pc1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public sq1 f407278d;

    /* renamed from: e, reason: collision with root package name */
    public int f407279e;

    /* renamed from: f, reason: collision with root package name */
    public sq1 f407280f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pc1)) {
            return false;
        }
        pc1 pc1Var = (pc1) fVar;
        return oy0.f.a(this.f407278d, pc1Var.f407278d) && oy0.f.a(Integer.valueOf(this.f407279e), Integer.valueOf(pc1Var.f407279e)) && oy0.f.a(this.f407280f, pc1Var.f407280f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            sq1 sq1Var = this.f407278d;
            if (sq1Var != null) {
                aVar.i(1, sq1Var.computeSize());
                this.f407278d.writeFields(aVar);
            }
            aVar.e(2, this.f407279e);
            sq1 sq1Var2 = this.f407280f;
            if (sq1Var2 != null) {
                aVar.i(3, sq1Var2.computeSize());
                this.f407280f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            sq1 sq1Var3 = this.f407278d;
            int i17 = (sq1Var3 != null ? 0 + gl5.a.i(1, sq1Var3.computeSize()) : 0) + gl5.a.e(2, this.f407279e);
            sq1 sq1Var4 = this.f407280f;
            return sq1Var4 != null ? i17 + gl5.a.i(3, sq1Var4.computeSize()) : i17;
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
        pc1 pc1Var = (pc1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                sq1 sq1Var5 = new sq1();
                if (bArr != null && bArr.length > 0) {
                    sq1Var5.parseFrom(bArr);
                }
                pc1Var.f407278d = sq1Var5;
            }
            return 0;
        }
        if (iIntValue == 2) {
            pc1Var.f407279e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            sq1 sq1Var6 = new sq1();
            if (bArr2 != null && bArr2.length > 0) {
                sq1Var6.parseFrom(bArr2);
            }
            pc1Var.f407280f = sq1Var6;
        }
        return 0;
    }
}
