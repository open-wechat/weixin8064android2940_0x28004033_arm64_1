package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class b40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public t95 f395296d;

    /* renamed from: e */
    public final LinkedList f395297e = new LinkedList();

    /* renamed from: f */
    public boolean f395298f;

    /* renamed from: g */
    public t95 f395299g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b40)) {
            return false;
        }
        b40 b40Var = (b40) fVar;
        return oy0.f.a(this.f395296d, b40Var.f395296d) && oy0.f.a(this.f395297e, b40Var.f395297e) && oy0.f.a(Boolean.valueOf(this.f395298f), Boolean.valueOf(b40Var.f395298f)) && oy0.f.a(this.f395299g, b40Var.f395299g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395297e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            t95 t95Var = this.f395296d;
            if (t95Var != null) {
                aVar.i(1, t95Var.computeSize());
                this.f395296d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.a(3, this.f395298f);
            t95 t95Var2 = this.f395299g;
            if (t95Var2 != null) {
                aVar.i(4, t95Var2.computeSize());
                this.f395299g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            t95 t95Var3 = this.f395296d;
            int i17 = (t95Var3 != null ? 0 + gl5.a.i(1, t95Var3.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.a(3, this.f395298f);
            t95 t95Var4 = this.f395299g;
            return t95Var4 != null ? i17 + gl5.a.i(4, t95Var4.computeSize()) : i17;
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
        b40 b40Var = (b40) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                t95 t95Var5 = new t95();
                if (bArr2 != null && bArr2.length > 0) {
                    t95Var5.parseFrom(bArr2);
                }
                b40Var.f395296d = t95Var5;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                fd fdVar = new fd();
                if (bArr3 != null && bArr3.length > 0) {
                    fdVar.parseFrom(bArr3);
                }
                b40Var.f395297e.add(fdVar);
            }
            return 0;
        }
        if (iIntValue == 3) {
            b40Var.f395298f = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            t95 t95Var6 = new t95();
            if (bArr4 != null && bArr4.length > 0) {
                t95Var6.parseFrom(bArr4);
            }
            b40Var.f395299g = t95Var6;
        }
        return 0;
    }
}
