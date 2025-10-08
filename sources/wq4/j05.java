package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class j05 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f402010d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f402011e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f402012f;

    /* renamed from: g, reason: collision with root package name */
    public String f402013g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j05)) {
            return false;
        }
        j05 j05Var = (j05) fVar;
        return oy0.f.a(this.f402010d, j05Var.f402010d) && oy0.f.a(this.f402011e, j05Var.f402011e) && oy0.f.a(this.f402012f, j05Var.f402012f) && oy0.f.a(this.f402013g, j05Var.f402013g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f402011e;
        LinkedList linkedList2 = this.f402010d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList2);
            aVar.g(2, 8, linkedList);
            String str = this.f402012f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f402013g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList2) + 0 + gl5.a.g(2, 8, linkedList);
            String str3 = this.f402012f;
            if (str3 != null) {
                iG += gl5.a.j(3, str3);
            }
            String str4 = this.f402013g;
            return str4 != null ? iG + gl5.a.j(4, str4) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        j05 j05Var = (j05) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                i05 i05Var = new i05();
                if (bArr2 != null && bArr2.length > 0) {
                    i05Var.parseFrom(bArr2);
                }
                j05Var.f402010d.add(i05Var);
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                j05Var.f402012f = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            j05Var.f402013g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            zl5 zl5Var = new zl5();
            if (bArr3 != null && bArr3.length > 0) {
                zl5Var.parseFrom(bArr3);
            }
            j05Var.f402011e.add(zl5Var);
        }
        return 0;
    }
}
