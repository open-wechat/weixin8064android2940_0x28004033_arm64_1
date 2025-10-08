package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class vr6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public xq6 f412776d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f412777e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f412778f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vr6)) {
            return false;
        }
        vr6 vr6Var = (vr6) fVar;
        return oy0.f.a(this.f412776d, vr6Var.f412776d) && oy0.f.a(this.f412777e, vr6Var.f412777e) && oy0.f.a(Integer.valueOf(this.f412778f), Integer.valueOf(vr6Var.f412778f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412777e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            xq6 xq6Var = this.f412776d;
            if (xq6Var != null) {
                aVar.i(1, xq6Var.computeSize());
                this.f412776d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f412778f);
            return 0;
        }
        if (i16 == 1) {
            xq6 xq6Var2 = this.f412776d;
            return (xq6Var2 != null ? 0 + gl5.a.i(1, xq6Var2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f412778f);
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
        vr6 vr6Var = (vr6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                xq6 xq6Var3 = new xq6();
                if (bArr2 != null && bArr2.length > 0) {
                    xq6Var3.parseFrom(bArr2);
                }
                vr6Var.f412776d = xq6Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            vr6Var.f412778f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            ir6 ir6Var = new ir6();
            if (bArr3 != null && bArr3.length > 0) {
                ir6Var.parseFrom(bArr3);
            }
            vr6Var.f412777e.add(ir6Var);
        }
        return 0;
    }
}
