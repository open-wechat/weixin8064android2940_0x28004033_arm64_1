package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class ky2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f403596d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public boolean f403597e;

    /* renamed from: f, reason: collision with root package name */
    public my2 f403598f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ky2)) {
            return false;
        }
        ky2 ky2Var = (ky2) fVar;
        return oy0.f.a(this.f403596d, ky2Var.f403596d) && oy0.f.a(Boolean.valueOf(this.f403597e), Boolean.valueOf(ky2Var.f403597e)) && oy0.f.a(this.f403598f, ky2Var.f403598f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, this.f403596d);
            aVar.a(2, this.f403597e);
            my2 my2Var = this.f403598f;
            if (my2Var != null) {
                aVar.i(3, my2Var.computeSize());
                this.f403598f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.f403596d) + 0 + gl5.a.a(2, this.f403597e);
            my2 my2Var2 = this.f403598f;
            return my2Var2 != null ? iG + gl5.a.i(3, my2Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f403596d.clear();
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
        ky2 ky2Var = (ky2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                my2 my2Var3 = new my2();
                if (bArr2 != null && bArr2.length > 0) {
                    my2Var3.parseFrom(bArr2);
                }
                ky2Var.f403596d.add(my2Var3);
            }
            return 0;
        }
        if (iIntValue == 2) {
            ky2Var.f403597e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            my2 my2Var4 = new my2();
            if (bArr3 != null && bArr3.length > 0) {
                my2Var4.parseFrom(bArr3);
            }
            ky2Var.f403598f = my2Var4;
        }
        return 0;
    }
}
