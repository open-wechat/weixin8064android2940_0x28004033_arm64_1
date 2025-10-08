package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f412146d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public g86 f412147e;

    /* renamed from: f, reason: collision with root package name */
    public int f412148f;

    /* renamed from: g, reason: collision with root package name */
    public g86 f412149g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v1)) {
            return false;
        }
        v1 v1Var = (v1) fVar;
        return oy0.f.a(this.f412146d, v1Var.f412146d) && oy0.f.a(this.f412147e, v1Var.f412147e) && oy0.f.a(Integer.valueOf(this.f412148f), Integer.valueOf(v1Var.f412148f)) && oy0.f.a(this.f412149g, v1Var.f412149g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412146d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            g86 g86Var = this.f412147e;
            if (g86Var != null) {
                aVar.i(2, g86Var.computeSize());
                this.f412147e.writeFields(aVar);
            }
            aVar.e(3, this.f412148f);
            g86 g86Var2 = this.f412149g;
            if (g86Var2 != null) {
                aVar.i(4, g86Var2.computeSize());
                this.f412149g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            g86 g86Var3 = this.f412147e;
            if (g86Var3 != null) {
                iG += gl5.a.i(2, g86Var3.computeSize());
            }
            int iE = iG + gl5.a.e(3, this.f412148f);
            g86 g86Var4 = this.f412149g;
            return g86Var4 != null ? iE + gl5.a.i(4, g86Var4.computeSize()) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        v1 v1Var = (v1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                u1 u1Var = new u1();
                if (bArr2 != null && bArr2.length > 0) {
                    u1Var.parseFrom(bArr2);
                }
                v1Var.f412146d.add(u1Var);
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                g86 g86Var5 = new g86();
                if (bArr3 != null && bArr3.length > 0) {
                    g86Var5.parseFrom(bArr3);
                }
                v1Var.f412147e = g86Var5;
            }
            return 0;
        }
        if (iIntValue == 3) {
            v1Var.f412148f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
            g86 g86Var6 = new g86();
            if (bArr4 != null && bArr4.length > 0) {
                g86Var6.parseFrom(bArr4);
            }
            v1Var.f412149g = g86Var6;
        }
        return 0;
    }
}
