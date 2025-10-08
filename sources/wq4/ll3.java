package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class ll3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public com.tencent.mm.protobuf.g f404201d;

    /* renamed from: e */
    public int f404202e;

    /* renamed from: f */
    public LinkedList f404203f = new LinkedList();

    /* renamed from: g */
    public LinkedList f404204g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ll3)) {
            return false;
        }
        ll3 ll3Var = (ll3) fVar;
        return oy0.f.a(this.f404201d, ll3Var.f404201d) && oy0.f.a(Integer.valueOf(this.f404202e), Integer.valueOf(ll3Var.f404202e)) && oy0.f.a(this.f404203f, ll3Var.f404203f) && oy0.f.a(this.f404204g, ll3Var.f404204g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f404201d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            aVar.e(2, this.f404202e);
            aVar.g(3, 8, this.f404203f);
            aVar.g(4, 2, this.f404204g);
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar2 = this.f404201d;
            return (gVar2 != null ? 0 + gl5.a.b(1, gVar2) : 0) + gl5.a.e(2, this.f404202e) + gl5.a.g(3, 8, this.f404203f) + gl5.a.g(4, 2, this.f404204g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f404203f.clear();
            this.f404204g.clear();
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
        ll3 ll3Var = (ll3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ll3Var.f404201d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ll3Var.f404202e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            ll3Var.f404204g.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            nl3 nl3Var = new nl3();
            if (bArr2 != null && bArr2.length > 0) {
                nl3Var.parseFrom(bArr2);
            }
            ll3Var.f404203f.add(nl3Var);
        }
        return 0;
    }
}
