package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class hw4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401108d;

    /* renamed from: e, reason: collision with root package name */
    public qy6 f401109e;

    /* renamed from: f, reason: collision with root package name */
    public ty6 f401110f;

    /* renamed from: g, reason: collision with root package name */
    public my6 f401111g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hw4)) {
            return false;
        }
        hw4 hw4Var = (hw4) fVar;
        return oy0.f.a(this.f401108d, hw4Var.f401108d) && oy0.f.a(this.f401109e, hw4Var.f401109e) && oy0.f.a(this.f401110f, hw4Var.f401110f) && oy0.f.a(this.f401111g, hw4Var.f401111g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401108d;
            if (str != null) {
                aVar.j(1, str);
            }
            qy6 qy6Var = this.f401109e;
            if (qy6Var != null) {
                aVar.i(2, qy6Var.computeSize());
                this.f401109e.writeFields(aVar);
            }
            ty6 ty6Var = this.f401110f;
            if (ty6Var != null) {
                aVar.i(3, ty6Var.computeSize());
                this.f401110f.writeFields(aVar);
            }
            my6 my6Var = this.f401111g;
            if (my6Var != null) {
                aVar.i(4, my6Var.computeSize());
                this.f401111g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f401108d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            qy6 qy6Var2 = this.f401109e;
            if (qy6Var2 != null) {
                iJ += gl5.a.i(2, qy6Var2.computeSize());
            }
            ty6 ty6Var2 = this.f401110f;
            if (ty6Var2 != null) {
                iJ += gl5.a.i(3, ty6Var2.computeSize());
            }
            my6 my6Var2 = this.f401111g;
            return my6Var2 != null ? iJ + gl5.a.i(4, my6Var2.computeSize()) : iJ;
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
        hw4 hw4Var = (hw4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            hw4Var.f401108d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                qy6 qy6Var3 = new qy6();
                if (bArr != null && bArr.length > 0) {
                    qy6Var3.parseFrom(bArr);
                }
                hw4Var.f401109e = qy6Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                ty6 ty6Var3 = new ty6();
                if (bArr2 != null && bArr2.length > 0) {
                    ty6Var3.parseFrom(bArr2);
                }
                hw4Var.f401110f = ty6Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
            my6 my6Var3 = new my6();
            if (bArr3 != null && bArr3.length > 0) {
                my6Var3.parseFrom(bArr3);
            }
            hw4Var.f401111g = my6Var3;
        }
        return 0;
    }
}
