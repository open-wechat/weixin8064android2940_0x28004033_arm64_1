package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class b95 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public oh5 f395376d;

    /* renamed from: e, reason: collision with root package name */
    public int f395377e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f395378f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b95)) {
            return false;
        }
        b95 b95Var = (b95) fVar;
        return oy0.f.a(this.f395376d, b95Var.f395376d) && oy0.f.a(Integer.valueOf(this.f395377e), Integer.valueOf(b95Var.f395377e)) && oy0.f.a(this.f395378f, b95Var.f395378f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395378f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            oh5 oh5Var = this.f395376d;
            if (oh5Var != null) {
                aVar.i(1, oh5Var.computeSize());
                this.f395376d.writeFields(aVar);
            }
            aVar.e(2, this.f395377e);
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            oh5 oh5Var2 = this.f395376d;
            return (oh5Var2 != null ? 0 + gl5.a.i(1, oh5Var2.computeSize()) : 0) + gl5.a.e(2, this.f395377e) + gl5.a.g(3, 8, linkedList);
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
        b95 b95Var = (b95) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                oh5 oh5Var3 = new oh5();
                if (bArr2 != null && bArr2.length > 0) {
                    oh5Var3.b(bArr2);
                }
                b95Var.f395376d = oh5Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            b95Var.f395377e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            rk5 rk5Var = new rk5();
            if (bArr3 != null && bArr3.length > 0) {
                rk5Var.parseFrom(bArr3);
            }
            b95Var.f395378f.add(rk5Var);
        }
        return 0;
    }
}
