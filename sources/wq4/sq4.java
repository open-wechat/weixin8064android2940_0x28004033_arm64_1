package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sq4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f410107d;

    /* renamed from: e, reason: collision with root package name */
    public vm5 f410108e;

    /* renamed from: f, reason: collision with root package name */
    public h85 f410109f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sq4)) {
            return false;
        }
        sq4 sq4Var = (sq4) fVar;
        return oy0.f.a(Integer.valueOf(this.f410107d), Integer.valueOf(sq4Var.f410107d)) && oy0.f.a(this.f410108e, sq4Var.f410108e) && oy0.f.a(this.f410109f, sq4Var.f410109f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410107d);
            vm5 vm5Var = this.f410108e;
            if (vm5Var != null) {
                aVar.i(2, vm5Var.computeSize());
                this.f410108e.writeFields(aVar);
            }
            h85 h85Var = this.f410109f;
            if (h85Var != null) {
                aVar.i(3, h85Var.computeSize());
                this.f410109f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f410107d) + 0;
            vm5 vm5Var2 = this.f410108e;
            if (vm5Var2 != null) {
                iE += gl5.a.i(2, vm5Var2.computeSize());
            }
            h85 h85Var2 = this.f410109f;
            return h85Var2 != null ? iE + gl5.a.i(3, h85Var2.computeSize()) : iE;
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
        sq4 sq4Var = (sq4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            sq4Var.f410107d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                vm5 vm5Var3 = new vm5();
                if (bArr != null && bArr.length > 0) {
                    vm5Var3.parseFrom(bArr);
                }
                sq4Var.f410108e = vm5Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            h85 h85Var3 = new h85();
            if (bArr2 != null && bArr2.length > 0) {
                h85Var3.parseFrom(bArr2);
            }
            sq4Var.f410109f = h85Var3;
        }
        return 0;
    }
}
