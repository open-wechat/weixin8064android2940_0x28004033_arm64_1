package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class yw5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415591d;

    /* renamed from: e, reason: collision with root package name */
    public bz5 f415592e;

    /* renamed from: f, reason: collision with root package name */
    public a65 f415593f;

    /* renamed from: g, reason: collision with root package name */
    public k90 f415594g;

    /* renamed from: h, reason: collision with root package name */
    public qz4 f415595h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yw5)) {
            return false;
        }
        yw5 yw5Var = (yw5) fVar;
        return oy0.f.a(Integer.valueOf(this.f415591d), Integer.valueOf(yw5Var.f415591d)) && oy0.f.a(this.f415592e, yw5Var.f415592e) && oy0.f.a(this.f415593f, yw5Var.f415593f) && oy0.f.a(this.f415594g, yw5Var.f415594g) && oy0.f.a(this.f415595h, yw5Var.f415595h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415591d);
            bz5 bz5Var = this.f415592e;
            if (bz5Var != null) {
                aVar.i(2, bz5Var.computeSize());
                this.f415592e.writeFields(aVar);
            }
            a65 a65Var = this.f415593f;
            if (a65Var != null) {
                aVar.i(3, a65Var.computeSize());
                this.f415593f.writeFields(aVar);
            }
            k90 k90Var = this.f415594g;
            if (k90Var != null) {
                aVar.i(4, k90Var.computeSize());
                this.f415594g.writeFields(aVar);
            }
            qz4 qz4Var = this.f415595h;
            if (qz4Var != null) {
                aVar.i(5, qz4Var.computeSize());
                this.f415595h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415591d) + 0;
            bz5 bz5Var2 = this.f415592e;
            if (bz5Var2 != null) {
                iE += gl5.a.i(2, bz5Var2.computeSize());
            }
            a65 a65Var2 = this.f415593f;
            if (a65Var2 != null) {
                iE += gl5.a.i(3, a65Var2.computeSize());
            }
            k90 k90Var2 = this.f415594g;
            if (k90Var2 != null) {
                iE += gl5.a.i(4, k90Var2.computeSize());
            }
            qz4 qz4Var2 = this.f415595h;
            return qz4Var2 != null ? iE + gl5.a.i(5, qz4Var2.computeSize()) : iE;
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
        yw5 yw5Var = (yw5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yw5Var.f415591d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                bz5 bz5Var3 = new bz5();
                if (bArr != null && bArr.length > 0) {
                    bz5Var3.parseFrom(bArr);
                }
                yw5Var.f415592e = bz5Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                a65 a65Var3 = new a65();
                if (bArr2 != null && bArr2.length > 0) {
                    a65Var3.parseFrom(bArr2);
                }
                yw5Var.f415593f = a65Var3;
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i19 = 0; i19 < size3; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                k90 k90Var3 = new k90();
                if (bArr3 != null && bArr3.length > 0) {
                    k90Var3.parseFrom(bArr3);
                }
                yw5Var.f415594g = k90Var3;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i26 = 0; i26 < size4; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
            qz4 qz4Var3 = new qz4();
            if (bArr4 != null && bArr4.length > 0) {
                qz4Var3.parseFrom(bArr4);
            }
            yw5Var.f415595h = qz4Var3;
        }
        return 0;
    }
}
