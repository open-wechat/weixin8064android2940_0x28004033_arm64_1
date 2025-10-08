package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class zw4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f416440d;

    /* renamed from: e */
    public final LinkedList f416441e = new LinkedList();

    /* renamed from: f */
    public final LinkedList f416442f = new LinkedList();

    /* renamed from: g */
    public final LinkedList f416443g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zw4)) {
            return false;
        }
        zw4 zw4Var = (zw4) fVar;
        return oy0.f.a(this.f416440d, zw4Var.f416440d) && oy0.f.a(this.f416441e, zw4Var.f416441e) && oy0.f.a(this.f416442f, zw4Var.f416442f) && oy0.f.a(this.f416443g, zw4Var.f416443g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f416443g;
        LinkedList linkedList2 = this.f416442f;
        LinkedList linkedList3 = this.f416441e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f416440d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList3);
            aVar.g(3, 8, linkedList2);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f416440d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 8, linkedList3) + gl5.a.g(3, 8, linkedList2) + gl5.a.g(4, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
            linkedList2.clear();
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
        zw4 zw4Var = (zw4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            zw4Var.f416440d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                ax4 ax4Var = new ax4();
                if (bArr2 != null && bArr2.length > 0) {
                    ax4Var.parseFrom(bArr2);
                }
                zw4Var.f416441e.add(ax4Var);
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                gx4 gx4Var = new gx4();
                if (bArr3 != null && bArr3.length > 0) {
                    gx4Var.parseFrom(bArr3);
                }
                zw4Var.f416442f.add(gx4Var);
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
            gx4 gx4Var2 = new gx4();
            if (bArr4 != null && bArr4.length > 0) {
                gx4Var2.parseFrom(bArr4);
            }
            zw4Var.f416443g.add(gx4Var2);
        }
        return 0;
    }
}
