package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class yy6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public yx4 f415654d;

    /* renamed from: e, reason: collision with root package name */
    public yx4 f415655e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yy6)) {
            return false;
        }
        yy6 yy6Var = (yy6) fVar;
        return oy0.f.a(this.f415654d, yy6Var.f415654d) && oy0.f.a(this.f415655e, yy6Var.f415655e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            yx4 yx4Var = this.f415654d;
            if (yx4Var != null) {
                aVar.i(1, yx4Var.computeSize());
                this.f415654d.writeFields(aVar);
            }
            yx4 yx4Var2 = this.f415655e;
            if (yx4Var2 != null) {
                aVar.i(2, yx4Var2.computeSize());
                this.f415655e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            yx4 yx4Var3 = this.f415654d;
            int i17 = yx4Var3 != null ? 0 + gl5.a.i(1, yx4Var3.computeSize()) : 0;
            yx4 yx4Var4 = this.f415655e;
            return yx4Var4 != null ? i17 + gl5.a.i(2, yx4Var4.computeSize()) : i17;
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
        yy6 yy6Var = (yy6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                yx4 yx4Var5 = new yx4();
                if (bArr != null && bArr.length > 0) {
                    yx4Var5.parseFrom(bArr);
                }
                yy6Var.f415654d = yx4Var5;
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
            yx4 yx4Var6 = new yx4();
            if (bArr2 != null && bArr2.length > 0) {
                yx4Var6.parseFrom(bArr2);
            }
            yy6Var.f415655e = yx4Var6;
        }
        return 0;
    }
}
