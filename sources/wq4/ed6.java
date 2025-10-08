package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ed6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f398113d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f398114e;

    /* renamed from: f, reason: collision with root package name */
    public int f398115f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ed6)) {
            return false;
        }
        ed6 ed6Var = (ed6) fVar;
        return oy0.f.a(this.f398113d, ed6Var.f398113d) && oy0.f.a(Integer.valueOf(this.f398114e), Integer.valueOf(ed6Var.f398114e)) && oy0.f.a(Integer.valueOf(this.f398115f), Integer.valueOf(ed6Var.f398115f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398113d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            aVar.e(2, this.f398114e);
            aVar.e(3, this.f398115f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, linkedList) + 0 + gl5.a.e(2, this.f398114e) + gl5.a.e(3, this.f398115f);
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
        ed6 ed6Var = (ed6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                ed6Var.f398114e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            ed6Var.f398115f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            ld6 ld6Var = new ld6();
            if (bArr2 != null && bArr2.length > 0) {
                ld6Var.parseFrom(bArr2);
            }
            ed6Var.f398113d.add(ld6Var);
        }
        return 0;
    }
}
