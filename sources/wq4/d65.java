package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d65 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public oh5 f397190d;

    /* renamed from: e, reason: collision with root package name */
    public oh5 f397191e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d65)) {
            return false;
        }
        d65 d65Var = (d65) fVar;
        return oy0.f.a(this.f397190d, d65Var.f397190d) && oy0.f.a(this.f397191e, d65Var.f397191e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oh5 oh5Var = this.f397190d;
            if (oh5Var != null) {
                aVar.i(1, oh5Var.computeSize());
                this.f397190d.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f397191e;
            if (oh5Var2 != null) {
                aVar.i(2, oh5Var2.computeSize());
                this.f397191e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            oh5 oh5Var3 = this.f397190d;
            int i17 = oh5Var3 != null ? 0 + gl5.a.i(1, oh5Var3.computeSize()) : 0;
            oh5 oh5Var4 = this.f397191e;
            return oh5Var4 != null ? i17 + gl5.a.i(2, oh5Var4.computeSize()) : i17;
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
        d65 d65Var = (d65) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                oh5 oh5Var5 = new oh5();
                if (bArr != null && bArr.length > 0) {
                    oh5Var5.b(bArr);
                }
                d65Var.f397190d = oh5Var5;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            oh5 oh5Var6 = new oh5();
            if (bArr2 != null && bArr2.length > 0) {
                oh5Var6.b(bArr2);
            }
            d65Var.f397191e = oh5Var6;
        }
        return 0;
    }
}
