package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class lk3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public g86 f404154d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f404155e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f404156f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lk3)) {
            return false;
        }
        lk3 lk3Var = (lk3) fVar;
        return oy0.f.a(this.f404154d, lk3Var.f404154d) && oy0.f.a(this.f404155e, lk3Var.f404155e) && oy0.f.a(this.f404156f, lk3Var.f404156f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404155e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            g86 g86Var = this.f404154d;
            if (g86Var != null) {
                aVar.i(1, g86Var.computeSize());
                this.f404154d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            String str = this.f404156f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            g86 g86Var2 = this.f404154d;
            int i17 = (g86Var2 != null ? 0 + gl5.a.i(1, g86Var2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            String str2 = this.f404156f;
            return str2 != null ? i17 + gl5.a.j(3, str2) : i17;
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
        lk3 lk3Var = (lk3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                g86 g86Var3 = new g86();
                if (bArr2 != null && bArr2.length > 0) {
                    g86Var3.parseFrom(bArr2);
                }
                lk3Var.f404154d = g86Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            lk3Var.f404156f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            zt5 zt5Var = new zt5();
            if (bArr3 != null && bArr3.length > 0) {
                zt5Var.parseFrom(bArr3);
            }
            lk3Var.f404155e.add(zt5Var);
        }
        return 0;
    }
}
